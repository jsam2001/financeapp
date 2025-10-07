plugins {
    id ("com.android.application")
    id ("org.jetbrains.kotlin.android")
    id ("kotlin-kapt")
    id("androidx.navigation.safeargs.kotlin")
}

android {
    namespace = "com.example.financeapp"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.financeapp"
        minSdk = 23
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        viewBinding = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}


dependencies {
    implementation (libs.kotlin.stdlib)

    // AndroidX / Material
    implementation ("androidx.core:core-ktx:1.12.0")
    implementation (libs.androidx.appcompat)
    implementation (libs.material)
    implementation (libs.androidx.constraintlayout)
    implementation ("androidx.recyclerview:recyclerview:1.3.2")

    // Lifecycle & ViewModel
    implementation (libs.androidx.lifecycle.viewmodel.ktx)
    implementation (libs.androidx.lifecycle.livedata.ktx)

    // Navigation Component
    implementation (libs.androidx.navigation.fragment.ktx)
    implementation (libs.androidx.navigation.ui.ktx)

    // Room (DB local)
    implementation (libs.androidx.room.runtime)
    implementation (libs.androidx.room.ktx)

    // Coroutines
    implementation (libs.kotlinx.coroutines.android)

    // Optional: material icons
    implementation (libs.androidx.activity.ktx)
    implementation(libs.androidx.ui.graphics.android)
}
