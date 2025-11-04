// Top-level Gradle build file for the entire project

plugins {
    // ✅ Core Android + Kotlin setup
    id("com.android.application") version "8.5.2" apply false
    id("org.jetbrains.kotlin.android") version "2.0.0" apply false

    // ✅ Compose Compiler for Kotlin 2.0+
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.0" apply false

    // ✅ Firebase & Google Services
    id("com.google.gms.google-services") version "4.4.2" apply false
}
