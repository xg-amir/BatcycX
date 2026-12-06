plugins {
    id("com.android.application")
}

android {
    namespace = "com.amir.cyclecount"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.amir.cyclecount"
        minSdk = 34
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
}
