plugins {
    id("com.android.library")

    alias(libs.plugins.org.jetbrains.kotlin.android)
}

android {
    namespace = "com.deltax72.domain"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        minSdk = 26

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    kotlinOptions {
        freeCompilerArgs += "-Xskip-metadata-version-check"
    }
}
dependencies {
    implementation(libs.kotlinx.coroutines.core)
}