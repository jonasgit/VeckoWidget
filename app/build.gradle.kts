plugins {
    id("com.android.application")
}

android {
    namespace = "com.mozoft.hellowidget"
    compileSdk = 37
    // The app is pure Java, so skip the Kotlin compiler and standard library.
    enableKotlin = false

    defaultConfig {
        applicationId = "com.mozoft.hellowidget"
        minSdk = 24
        targetSdk = 37
        versionCode = 3
        versionName = "1.02"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
