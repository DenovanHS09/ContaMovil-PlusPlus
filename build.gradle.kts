buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        // AGP 9 integra Kotlin; se fija la versión del compilador para
        // mantenerla alineada con el plugin Compose del proyecto.
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:2.4.21")
        classpath("com.google.devtools.ksp:symbol-processing-gradle-plugin:2.3.16")
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.compose.compiler) apply false
    alias(libs.plugins.ksp) apply false
}
