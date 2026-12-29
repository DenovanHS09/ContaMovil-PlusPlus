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
