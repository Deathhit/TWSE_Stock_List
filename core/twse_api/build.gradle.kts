import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.android.library)
}

val jvmTargetValue = libs.versions.gradle.jvmTarget.get()

android {
    namespace = "com.deathhit.core.twse_api"
    compileSdk = libs.versions.gradle.android.compileSdk.get().toInt()

    defaultConfig {
        minSdk = libs.versions.gradle.android.minSdk.get().toInt()

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    compileOptions {
        val javaVersion = JavaVersion.toVersion(jvmTargetValue.toInt())

        sourceCompatibility = javaVersion
        targetCompatibility = javaVersion
    }

    testOptions {
        // For Mockwebserver
        unitTests.isReturnDefaultValues = true
    }
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.fromTarget(jvmTargetValue)
    }
}

dependencies {
    //Coroutine
    implementation(libs.coroutines.core)

    //Retrofit
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)

    testImplementation(libs.junit)
    testImplementation(libs.coroutines.test)
    testImplementation(libs.okhttp.mockwebserver)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

}