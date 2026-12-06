plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.newyear2027.special"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.newyear2027.special"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("com.google.android.gms:play-services-ads:25.5.0")
}
