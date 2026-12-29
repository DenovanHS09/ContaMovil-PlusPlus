package com.contamovilplusplus.poc.ktor

import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty

fun main() {
    val host = System.getenv("POC_HOST") ?: "127.0.0.1"
    val port = System.getenv("POC_PORT")?.toIntOrNull() ?: 8081

    embeddedServer(
        Netty,
        host = host,
        port = port,
        module = { module() }
    ).start(wait = true)
}
