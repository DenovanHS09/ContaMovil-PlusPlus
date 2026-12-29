package com.contamovilplusplus.poc.ktor

import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.call
import io.ktor.server.application.install
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.request.receiveChannel
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.routing
import io.ktor.utils.io.core.readBytes
import io.ktor.utils.io.readRemaining
import kotlinx.serialization.Serializable
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

private const val MAX_BODY_BYTES = 64 * 1024

@Serializable
data class OperationRequest(val payload: String)

@Serializable
data class OperationResponse(
    val operationId: String,
    val status: String,
    val replayed: Boolean,
    val createdAtEpochMillis: Long
)

@Serializable
data class ErrorResponse(val code: String, val message: String)

@Serializable
data class HealthResponse(val status: String, val implementation: String)

fun Application.module(store: OperationStore = OperationStore()) {
    install(ContentNegotiation) {
        json(Json {
            encodeDefaults = true
            ignoreUnknownKeys = false
        })
    }

    routing {
        get("/health") {
            call.respond(HealthResponse(status = "ok", implementation = "ktor-netty"))
        }

        post("/v1/operations") {
            val key = call.request.headers["Idempotency-Key"]
            if (key.isNullOrBlank() || key.length > 128) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    ErrorResponse("invalid_idempotency_key", "Idempotency-Key is required and must be at most 128 characters.")
                )
                return@post
            }

            val body = try {
                call.receiveChannel()
                    .readRemaining(limit = MAX_BODY_BYTES.toLong() + 1L)
                    .readBytes()
            } catch (_: Exception) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    ErrorResponse("invalid_request", "A valid JSON body with a payload field is required.")
                )
                return@post
            }

            if (body.size > MAX_BODY_BYTES) {
                call.respond(
                    HttpStatusCode.PayloadTooLarge,
                    ErrorResponse("request_too_large", "Request body exceeds the 64 KiB prototype limit.")
                )
                return@post
            }

            val request = try {
                Json.decodeFromString<OperationRequest>(body.toString(Charsets.UTF_8))
            } catch (_: Exception) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    ErrorResponse("invalid_request", "A valid JSON body with a payload field is required.")
                )
                return@post
            }

            if (request.payload.isBlank() || request.payload.length > 1024) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    ErrorResponse("invalid_payload", "Payload must contain 1 to 1024 characters.")
                )
                return@post
            }

            val submission = store.submit(key, request.payload)
            val operation = submission.operation

            when (submission.kind) {
                SubmissionKind.CREATED -> call.respond(
                    HttpStatusCode.Created,
                    OperationResponse(operation.operationId, "accepted", false, operation.createdAtEpochMillis)
                )

                SubmissionKind.REPLAYED -> call.respond(
                    HttpStatusCode.OK,
                    OperationResponse(operation.operationId, "accepted", true, operation.createdAtEpochMillis)
                )

                SubmissionKind.CONFLICT -> call.respond(
                    HttpStatusCode.Conflict,
                    ErrorResponse("idempotency_conflict", "The same Idempotency-Key was already used with a different payload.")
                )
            }
        }

        get("/v1/operations/{key}") {
            val key = call.parameters["key"]
            if (key.isNullOrBlank()) {
                call.respond(HttpStatusCode.BadRequest, ErrorResponse("invalid_key", "Operation key is required."))
                return@get
            }

            val operation = store.find(key)
            if (operation == null) {
                call.respond(HttpStatusCode.NotFound, ErrorResponse("not_found", "Operation was not found."))
            } else {
                call.respond(
                    OperationResponse(operation.operationId, "accepted", false, operation.createdAtEpochMillis)
                )
            }
        }
    }
}
