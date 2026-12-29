package com.contamovilplusplus.poc.jdk;

public final class ServerMain {
    private ServerMain() {
    }

    public static void main(String[] args) throws Exception {
        String host = System.getenv("POC_HOST");
        if (host == null || host.trim().isEmpty()) {
            host = "127.0.0.1";
        }

        String portValue = System.getenv("POC_PORT");
        int port = portValue == null ? 8081 : Integer.parseInt(portValue);

        final PocServer server = new PocServer(host, port);
        Runtime.getRuntime().addShutdownHook(new Thread(server::close));
        server.start();

        System.out.println("JDK HttpServer listening on " + host + ":" + server.port());
        Thread.currentThread().join();
    }
}
