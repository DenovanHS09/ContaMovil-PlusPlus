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
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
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
    fun rejectsBodiesLargerThan64KiB() = testApplication {
        application { module(OperationStore()) }

        val body = """{"payload":"x"}""" + " ".repeat(64 * 1024)

        val response = client.post("/v1/operations") {
            header("Idempotency-Key", "large-body-key")
            contentType(ContentType.Application.Json)
            setBody(body)
        }

        assertEquals(HttpStatusCode.PayloadTooLarge, response.status)
        assertContains(response.bodyAsText(), "request_too_large")
    }

    @Test
    fun acceptsBodyAtExactly64KiB() = testApplication {
        application { module(OperationStore()) }

        val prefix = """{"payload":"x"}"""
        val body = prefix + " ".repeat(64 * 1024 - prefix.toByteArray(Charsets.UTF_8).size)

        val response = client.post("/v1/operations") {
            header("Idempotency-Key", "boundary-body-key")
            contentType(ContentType.Application.Json)
            setBody(body)
        }

        assertEquals(HttpStatusCode.Created, response.status)
    }

    @Test
    fun concurrentHttpRetriesCreateOnlyOneOperation() = testApplication {
        val store = OperationStore()
        application { module(store) }

        val responses = coroutineScope {
            (1..32).map {
                async {
                    client.post("/v1/operations") {
                        header("Idempotency-Key", "concurrent-http-key")
                        contentType(ContentType.Application.Json)
                        setBody("""{"payload":"same-payload"}""")
                    }
                }
            }.awaitAll()
        }

        assertEquals(1, responses.count { it.status == HttpStatusCode.Created })
        assertEquals(31, responses.count { it.status == HttpStatusCode.OK })
        val ids = responses.map {
            Regex("\"operationId\":\"([^\"]+)\"").find(it.bodyAsText())!!.groupValues[1]
        }.distinct()
        assertEquals(1, ids.size)
    }

    @Test
    fun concurrentRetriesCreateOnlyOneOperationInStore() {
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
