package com.contamovilplusplus.poc.jdk;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class PocServer implements AutoCloseable {
    private static final int MAX_BODY_BYTES = 64 * 1024;
    private static final int MAX_PAYLOAD_LENGTH = 1024;
    private static final int MAX_KEY_LENGTH = 128;

    private final HttpServer server;
    private final ExecutorService executor;
    private final OperationStore store;
    private final Gson gson = new Gson();

    public PocServer(String host, int port) throws IOException {
        this(host, port, new OperationStore());
    }

    PocServer(String host, int port, OperationStore store) throws IOException {
        this.store = store;
        this.server = HttpServer.create(new InetSocketAddress(host, port), 16);
        this.executor = Executors.newFixedThreadPool(4);
        this.server.setExecutor(executor);
        this.server.createContext("/health", this::handleHealth);
        this.server.createContext("/v1/operations", this::handleOperations);
    }

    public void start() {
        server.start();
    }

    public int port() {
        return server.getAddress().getPort();
    }

    private void handleHealth(HttpExchange exchange) throws IOException {
        if (!"GET".equals(exchange.getRequestMethod())) {
            sendError(exchange, 405, "method_not_allowed", "Only GET is supported.");
            return;
        }

        JsonObject response = new JsonObject();
        response.addProperty("status", "ok");
        response.addProperty("implementation", "jdk-httpserver");
        sendJson(exchange, 200, response);
    }

    private void handleOperations(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();
        String method = exchange.getRequestMethod();

        if ("/v1/operations".equals(path)) {
            if (!"POST".equals(method)) {
                sendError(exchange, 405, "method_not_allowed", "Only POST is supported on this path.");
                return;
            }
            handlePost(exchange);
            return;
        }

        String prefix = "/v1/operations/";
        if (path.startsWith(prefix) && path.length() > prefix.length()) {
            if (!"GET".equals(method)) {
                sendError(exchange, 405, "method_not_allowed", "Only GET is supported for an operation.");
                return;
            }
            handleGet(exchange, path.substring(prefix.length()));
            return;
        }

        sendError(exchange, 404, "not_found", "Endpoint was not found.");
    }

    private void handlePost(HttpExchange exchange) throws IOException {
        String key = exchange.getRequestHeaders().getFirst("Idempotency-Key");
        if (key == null || key.trim().isEmpty() || key.length() > MAX_KEY_LENGTH) {
            sendError(exchange, 400, "invalid_idempotency_key",
                    "Idempotency-Key is required and must be at most 128 characters.");
            return;
        }

        final String body;
        try {
            body = readBody(exchange.getRequestBody());
        } catch (IOException exception) {
            sendError(exchange, 413, "request_too_large", "Request body exceeds the 64 KiB prototype limit.");
            return;
        }

        final JsonObject request;
        try {
            JsonElement parsed = JsonParser.parseString(body);
            if (!parsed.isJsonObject()) {
                sendError(exchange, 400, "invalid_request", "A JSON object is required.");
                return;
            }
            request = parsed.getAsJsonObject();
            if (request.size() != 1 || !request.has("payload")) {
                sendError(exchange, 400, "invalid_request",
                        "Only the payload field is supported.");
                return;
            }
        } catch (RuntimeException exception) {
            sendError(exchange, 400, "invalid_request", "A valid JSON body is required.");
            return;
        }

        JsonElement payloadElement = request.get("payload");
        if (payloadElement == null || !payloadElement.isJsonPrimitive()
                || !payloadElement.getAsJsonPrimitive().isString()) {
            sendError(exchange, 400, "invalid_payload", "A string payload field is required.");
            return;
        }

        String payload = payloadElement.getAsString();
        if (payload.trim().isEmpty() || payload.length() > MAX_PAYLOAD_LENGTH) {
            sendError(exchange, 400, "invalid_payload", "Payload must contain 1 to 1024 characters.");
            return;
        }

        OperationStore.Submission submission = store.submit(key, payload);
        OperationStore.StoredOperation operation = submission.getOperation();

        if (submission.getKind() == OperationStore.Kind.CONFLICT) {
            sendError(exchange, 409, "idempotency_conflict",
                    "The same Idempotency-Key was already used with a different payload.");
            return;
        }

        boolean replayed = submission.getKind() == OperationStore.Kind.REPLAYED;
        JsonObject response = operationResponse(operation, replayed);
        sendJson(exchange, replayed ? 200 : 201, response);
    }

    private void handleGet(HttpExchange exchange, String encodedKey) throws IOException {
        String key;
        try {
            key = URLDecoder.decode(encodedKey, "UTF-8");
        } catch (Exception exception) {
            sendError(exchange, 400, "invalid_key", "Operation key is invalid.");
            return;
        }

        OperationStore.StoredOperation operation = store.find(key);
        if (operation == null) {
            sendError(exchange, 404, "not_found", "Operation was not found.");
            return;
        }

        sendJson(exchange, 200, operationResponse(operation, false));
    }

    private JsonObject operationResponse(OperationStore.StoredOperation operation, boolean replayed) {
        JsonObject response = new JsonObject();
        response.addProperty("operationId", operation.getOperationId());
        response.addProperty("status", "accepted");
        response.addProperty("replayed", replayed);
        response.addProperty("createdAtEpochMillis", operation.getCreatedAtEpochMillis());
        return response;
    }

    private String readBody(InputStream input) throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096];
        int total = 0;
        int count;

        while ((count = input.read(buffer)) != -1) {
            total += count;
            if (total > MAX_BODY_BYTES) {
                throw new IOException("Request body is too large.");
            }
            output.write(buffer, 0, count);
        }

        return new String(output.toByteArray(), StandardCharsets.UTF_8);
    }

    private void sendError(HttpExchange exchange, int status, String code, String message)
            throws IOException {
        JsonObject response = new JsonObject();
        response.addProperty("code", code);
        response.addProperty("message", message);
        sendJson(exchange, status, response);
    }

    private void sendJson(HttpExchange exchange, int status, JsonObject response)
            throws IOException {
        byte[] body = gson.toJson(response).getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        exchange.getResponseHeaders().set("Cache-Control", "no-store");
        exchange.sendResponseHeaders(status, body.length);
        try (OutputStream output = exchange.getResponseBody()) {
            output.write(body);
        } finally {
            exchange.close();
        }
    }

    @Override
    public void close() {
        server.stop(0);
        executor.shutdownNow();
    }
}
