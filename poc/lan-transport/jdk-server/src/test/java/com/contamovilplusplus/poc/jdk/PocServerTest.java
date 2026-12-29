package com.contamovilplusplus.poc.jdk;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PocServerTest {
    private PocServer server;

    @BeforeEach
    void startServer() throws Exception {
        server = new PocServer("127.0.0.1", 0);
        server.start();
    }

    @AfterEach
    void stopServer() {
        if (server != null) {
            server.close();
        }
    }

    @Test
    void healthEndpointReturnsOk() throws Exception {
        Response response = request("GET", "/health", null, null);

        assertEquals(200, response.status);
        assertTrue(response.body.contains("jdk-httpserver"));
    }

    @Test
    void idempotencyReplaysAndRejectsDifferentPayload() throws Exception {
        Response first = request("POST", "/v1/operations", "same-key", "{\"payload\":\"synthetic-value\"}");
        Response replay = request("POST", "/v1/operations", "same-key", "{\"payload\":\"synthetic-value\"}");
        Response conflict = request("POST", "/v1/operations", "same-key", "{\"payload\":\"different-value\"}");

        assertEquals(201, first.status);
        assertEquals(200, replay.status);
        assertTrue(replay.body.contains("\"replayed\":true"));
        assertEquals(409, conflict.status);
    }

    @Test
    void operationCanBeReadAfterCreation() throws Exception {
        request("POST", "/v1/operations", "read-key", "{\"payload\":\"read-me\"}");

        Response response = request("GET", "/v1/operations/read-key", null, null);

        assertEquals(200, response.status);
        assertTrue(response.body.contains("accepted"));
    }

    private Response request(String method, String path, String idempotencyKey, String body)
            throws Exception {
        URL url = new URL("http://127.0.0.1:" + server.port() + path);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod(method);
        connection.setConnectTimeout(3000);
        connection.setReadTimeout(3000);

        if (idempotencyKey != null) {
            connection.setRequestProperty("Idempotency-Key", idempotencyKey);
        }

        if (body != null) {
            connection.setDoOutput(true);
            connection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
            try (OutputStream output = connection.getOutputStream()) {
                output.write(bytes);
            }
        }

        int status = connection.getResponseCode();
        InputStream stream = status >= 400 ? connection.getErrorStream() : connection.getInputStream();
        String responseBody = stream == null ? "" : readAll(stream);
        connection.disconnect();
        return new Response(status, responseBody);
    }

    private String readAll(InputStream input) throws Exception {
        try (InputStream stream = input; ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[2048];
            int count;
            while ((count = stream.read(buffer)) != -1) {
                output.write(buffer, 0, count);
            }
            return new String(output.toByteArray(), StandardCharsets.UTF_8);
        }
    }

    private static final class Response {
        private final int status;
        private final String body;

        private Response(int status, String body) {
            this.status = status;
            this.body = body;
        }
    }
}
