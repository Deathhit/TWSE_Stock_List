import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("java-library")
    alias(libs.plugins.jetbrains.kotlin.jvm)
}

val jvmTargetValue = libs.versions.gradle.jvmTarget.get()

java {
    val javaVersion = JavaVersion.toVersion(jvmTargetValue.toInt())

    sourceCompatibility = javaVersion
    targetCompatibility = javaVersion
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.fromTarget(jvmTargetValue)
    }
}

dependencies {
    //Coroutine
    api(libs.coroutines.core)
}
