plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.mts.smartmissionalarm"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.mts.smartmissionalarm"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1"
    }
}
