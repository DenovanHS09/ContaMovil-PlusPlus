package com.contamovilplusplus.poc.ktor

import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.server.testing.testApplication
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals
import java.util.concurrent.Callable
import java.util.concurrent.Executors

class ServerTest {
    @Test
    fun healthEndpointReturnsOk() = testApplication {
        application { module() }

        val response = client.get("/health")

        assertEquals(HttpStatusCode.OK, response.status)
        assertContains(response.bodyAsText(), "ktor-netty")
    }

    @Test
    fun idempotencyReplaysAndRejectsDifferentPayload() = testApplication {
        application { module(OperationStore()) }

        val first = client.post("/v1/operations") {
            header("Idempotency-Key", "test-key-1")
            contentType(ContentType.Application.Json)
            setBody("""{"payload":"synthetic-value"}""")
        }
        val replay = client.post("/v1/operations") {
            header("Idempotency-Key", "test-key-1")
            contentType(ContentType.Application.Json)
            setBody("""{"payload":"synthetic-value"}""")
        }
        val conflict = client.post("/v1/operations") {
            header("Idempotency-Key", "test-key-1")
            contentType(ContentType.Application.Json)
            setBody("""{"payload":"different-value"}""")
        }

        assertEquals(HttpStatusCode.Created, first.status)
        assertEquals(HttpStatusCode.OK, replay.status)
        assertContains(replay.bodyAsText(), "\"replayed\":true")
        assertEquals(HttpStatusCode.Conflict, conflict.status)
    }

    @Test
    fun rejectsUnknownJsonFields() = testApplication {
        application { module(OperationStore()) }

        val response = client.post("/v1/operations") {
            header("Idempotency-Key", "unknown-field-key")
            contentType(ContentType.Application.Json)
            setBody("""{"payload":"synthetic","unexpected":true}""")
        }

        assertEquals(HttpStatusCode.BadRequest, response.status)
        assertContains(response.bodyAsText(), "invalid_request")
    }

    @Test
    fun concurrentRetriesCreateOnlyOneOperation() {
        val store = OperationStore()
        val executor = Executors.newFixedThreadPool(8)
        try {
            val tasks = (1..32).map {
                Callable { store.submit("concurrent-key", "same-payload") }
            }
            val results = executor.invokeAll(tasks).map { it.get() }

            assertEquals(1, results.count { it.kind == SubmissionKind.CREATED })
            assertEquals(1, results.map { it.operation.operationId }.distinct().size)
        } finally {
            executor.shutdownNow()
        }
    }

    @Test
    fun operationCanBeReadAfterCreation() = testApplication {
        application { module(OperationStore()) }

        client.post("/v1/operations") {
            header("Idempotency-Key", "read-key")
            contentType(ContentType.Application.Json)
            setBody("""{"payload":"read-me"}""")
        }

        val response = client.get("/v1/operations/read-key")

        assertEquals(HttpStatusCode.OK, response.status)
        assertContains(response.bodyAsText(), "accepted")
    }
}
