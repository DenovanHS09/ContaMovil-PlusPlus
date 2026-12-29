package com.contamovilplusplus.poc.jdk;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReference;

/** In-memory store used only by this disposable prototype. */
public final class OperationStore {
    public enum Kind {
        CREATED,
        REPLAYED,
        CONFLICT
    }

    public static final class StoredOperation {
        private final String operationId;
        private final String payload;
        private final long createdAtEpochMillis;

        StoredOperation(String operationId, String payload, long createdAtEpochMillis) {
            this.operationId = operationId;
            this.payload = payload;
            this.createdAtEpochMillis = createdAtEpochMillis;
        }

        public String getOperationId() {
            return operationId;
        }

        public String getPayload() {
            return payload;
        }

        public long getCreatedAtEpochMillis() {
            return createdAtEpochMillis;
        }
    }

    public static final class Submission {
        private final StoredOperation operation;
        private final Kind kind;

        Submission(StoredOperation operation, Kind kind) {
            this.operation = operation;
            this.kind = kind;
        }

        public StoredOperation getOperation() {
            return operation;
        }

        public Kind getKind() {
            return kind;
        }
    }

    private final ConcurrentMap<String, StoredOperation> operations =
            new ConcurrentHashMap<String, StoredOperation>();

    public Submission submit(final String key, final String payload) {
        final AtomicReference<Kind> kind = new AtomicReference<Kind>();

        StoredOperation operation = operations.compute(key, (ignored, current) -> {
            if (current == null) {
                StoredOperation created = new StoredOperation(
                        UUID.randomUUID().toString(),
                        payload,
                        System.currentTimeMillis()
                );
                kind.set(Kind.CREATED);
                return created;
            }

            if (current.getPayload().equals(payload)) {
                kind.set(Kind.REPLAYED);
            } else {
                kind.set(Kind.CONFLICT);
            }
            return current;
        });

        return new Submission(operation, kind.get());
    }

    public StoredOperation find(String key) {
        return operations.get(key);
    }
}
