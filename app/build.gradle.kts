plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "ru.market.shortcut"
    compileSdk = 35

    defaultConfig {
        applicationId = "ru.market.shortcut"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
