plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

val appVersionName = project.findProperty("versionName")?.toString() ?: "1.0.0"
val appVersionCode = Regex("""^(\d{4})\.(\d{2})\.(\d{2})(?:\.(\d+))?$""")
    .matchEntire(appVersionName)
    ?.let { match ->
        val (year, month, day, daily) = match.destructured
        (year + month + day).toInt() * 100 + (daily.toIntOrNull() ?: 0)
    } ?: 1

android {
    namespace = "com.example.wikipediaaisummarizer"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.wikipediaaisummarizer"
        minSdk = 26
        targetSdk = 34
        versionCode = appVersionCode
        versionName = appVersionName

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        create("release") {
            storeFile = file("my-release-key.jks")
            storePassword = System.getenv("KEYSTORE_PASSWORD")
            keyAlias = System.getenv("KEY_ALIAS")
            keyPassword = System.getenv("KEY_PASSWORD")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation (libs.retrofit) // For network requests
    implementation (libs.converter.gson) // JSON conversion
    implementation (libs.okhttp)
    implementation (libs.logging.interceptor) // Logging
    implementation (libs.androidx.lifecycle.runtime.ktx.v261) // Lifecycle components
    implementation (libs.androidx.activity.compose.v172)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}