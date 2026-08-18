/*
 * Optimized for NANO APK size.
 * Pure Java implementation with zero external dependencies.
 * Developed by Anton Wise, Android Developer. 2026
 */

plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.myapplication"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.anton.nativefiles.pro"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        
        // Keep only required languages to strip unused translations from libraries
        resourceConfigurations += listOf("en", "tr")
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
}

dependencies {
    // Zero dependencies! Using only pure Android framework APIs.
    // This removes the need for Kotlin stdlib and AndroidX core, 
    // leading to the smallest possible APK size.
}
