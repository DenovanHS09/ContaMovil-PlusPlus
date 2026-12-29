package com.contamovilplusplus.poc.ktor

import java.util.UUID
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicReference

enum class SubmissionKind {
    CREATED,
    REPLAYED,
    CONFLICT
}

data class StoredOperation(
    val operationId: String,
    val payload: String,
    val createdAtEpochMillis: Long
)

data class Submission(
    val operation: StoredOperation,
    val kind: SubmissionKind
)

/**
 * In-memory store used only by this disposable prototype.
 * ConcurrentHashMap.compute makes the idempotency decision atomic.
 */
class OperationStore {
    private val operations = ConcurrentHashMap<String, StoredOperation>()

    fun submit(key: String, payload: String): Submission {
        val kind = AtomicReference<SubmissionKind>()
        val operation = operations.compute(key) { _, current ->
            when {
                current == null -> StoredOperation(
                    operationId = UUID.randomUUID().toString(),
                    payload = payload,
                    createdAtEpochMillis = System.currentTimeMillis()
                ).also { kind.set(SubmissionKind.CREATED) }

                current.payload == payload -> current.also {
                    kind.set(SubmissionKind.REPLAYED)
                }

                else -> current.also {
                    kind.set(SubmissionKind.CONFLICT)
                }
            }
        } ?: error("Operation store returned no result")

        return Submission(operation, kind.get() ?: error("Missing submission result"))
    }

    fun find(key: String): StoredOperation? = operations[key]
}
