plugins {
    id("org.jetbrains.kotlin.jvm")
    id("org.jetbrains.kotlin.plugin.serialization")
    application
}

group = "com.contamovilplusplus.poc"
version = "0.1.0"

kotlin {
    jvmToolchain(17)
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_1_8)
    }
}

application {
    mainClass.set("com.contamovilplusplus.poc.ktor.ServerMainKt")
}

tasks.withType<JavaCompile>().configureEach {
    sourceCompatibility = "1.8"
    targetCompatibility = "1.8"
    options.release.set(8)
}

dependencies {
    implementation("io.ktor:ktor-server-core-jvm:3.6.3")
    implementation("io.ktor:ktor-server-netty-jvm:3.6.3")
    implementation("io.ktor:ktor-server-content-negotiation-jvm:3.6.3")
    implementation("io.ktor:ktor-serialization-kotlinx-json-jvm:3.6.3")

    testImplementation("io.ktor:ktor-server-test-host-jvm:3.6.3")
    testImplementation(kotlin("test-junit5"))
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.11.4")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.11.4")
}

tasks.test {
    useJUnitPlatform()
}
