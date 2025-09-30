plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.app_trip"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.app_trip"
        minSdk = 34
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // ✅ 위치 추적 기능을 위한 의존성
    implementation("com.google.android.gms:play-services-location:21.0.1")

    // ✅ 포그라운드 서비스 및 백그라운드 작업 지원
    implementation("androidx.core:core-ktx:1.12.0")

    // ✅ 테스트 관련
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
