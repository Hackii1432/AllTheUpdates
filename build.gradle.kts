plugins {
    kotlin("jvm") version "2.2.20"
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.0-Beta2"
    id("org.jetbrains.compose") version "1.6.10"
}

group = "com.mosaikdev"
version = "1.0.0-SNAPSHOT"


/**
 * Repositories that we are loading from
 */
repositories {
    google()
    mavenCentral()
}

dependencies {
    implementation(compose.desktop.currentOs)
    testImplementation(kotlin("test"))
}

// additional compose configuration for desktop class
compose.desktop {
    application {
        mainClass = "MainKt"
    }
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(19)
}
