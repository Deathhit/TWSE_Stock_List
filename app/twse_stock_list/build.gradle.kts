plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.parcelize)
}

val jvmTargetValue = libs.versions.gradle.jvmTarget.get()

android {
    namespace = "com.deathhit.app.twse_stock_list"
    compileSdk {
        version = release(libs.versions.gradle.android.compileSdk.get().toInt()) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.deathhit.app.twse_stock_list"
        minSdk = libs.versions.gradle.android.minSdk.get().toInt()
        targetSdk = libs.versions.gradle.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        viewBinding = true
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }

    compileOptions {
        val javaVersion = JavaVersion.toVersion(jvmTargetValue.toInt())

        sourceCompatibility = javaVersion
        targetCompatibility = javaVersion
    }
}

dependencies {
    implementation(project(":core:singleton"))
    implementation(project(":core:twse_api"))
    implementation(project(":core:twse_database"))
    implementation(project(":core:twse_datastore"))
    implementation(project(":core:twse_ui"))
    implementation(project(":data:twse:stock"))
    implementation(project(":domain:twse"))
    implementation(project(":feature:twse:stock_detail"))
    implementation(project(":feature:twse:stock_list"))

    //Navigation
    implementation(libs.androidx.navigation.fragment)
    implementation(libs.androidx.navigation.ui)

    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}