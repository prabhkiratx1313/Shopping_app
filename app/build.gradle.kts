//plugins {
//    alias(libs.plugins.android.application)
//    alias(libs.plugins.kotlin.android)
//    alias(libs.plugins.kotlin.kapt)
//    alias(libs.plugins.kotlin.serialization)
//    alias(libs.plugins.hilt)
//    alias(libs.plugins.google.gms.google.services)
//
//
//}
//
//android {
//    namespace = "com.example.shoppingapp"
//    compileSdk = 34
//
//    defaultConfig {
//        applicationId = "com.example.shoppingapp"
//        minSdk = 24
//        targetSdk = 34
//        versionCode = 1
//        versionName = "1.0"
//
//        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
//        vectorDrawables {
//            useSupportLibrary = true
//        }
//    }
//
//    buildTypes {
//        release {
//            isMinifyEnabled = false
//            proguardFiles(
//                getDefaultProguardFile("proguard-android-optimize.txt"),
//                "proguard-rules.pro"
//            )
//        }
//    }
//    compileOptions {
//        sourceCompatibility = JavaVersion.VERSION_1_8
//        targetCompatibility = JavaVersion.VERSION_1_8
//    }
//    kotlinOptions {
//        jvmTarget = "1.8"
//    }
//    buildFeatures {
//        compose = true
//    }
//    composeOptions {
//        kotlinCompilerExtensionVersion = "1.5.1"
//    }
//    packaging {
//        resources {
//            excludes += "/META-INF/{AL2.0,LGPL2.1}"
//        }
//    }
//}
//
//dependencies {
//
//
//
//
//
//
//        implementation(libs.androidx.core.ktx)
//        implementation(libs.androidx.lifecycle.runtime.ktx)
//        implementation(libs.androidx.activity.compose)
//
//        implementation(platform(libs.androidx.compose.bom))
//        implementation(libs.androidx.ui)
//        implementation(libs.androidx.ui.graphics)
//        implementation(libs.androidx.ui.tooling.preview)
//        implementation(libs.androidx.material3)
//    implementation(libs.firebase.auth)
//    implementation(libs.androidx.credentials)
//    implementation(libs.androidx.credentials.play.services.auth)
//    implementation(libs.googleid)
//    implementation(libs.androidx.navigation.compose.jvmstubs)
//    implementation(libs.androidx.navigation.compose.android)
//
//    testImplementation(libs.junit)
//
//        androidTestImplementation(libs.androidx.junit)
//        androidTestImplementation(libs.androidx.espresso.core)
//        androidTestImplementation(platform(libs.androidx.compose.bom))
//        androidTestImplementation(libs.androidx.ui.test.junit4)
//
//        debugImplementation(libs.androidx.ui.tooling)
//        debugImplementation(libs.androidx.ui.test.manifest)
//
//        // ✅ Hilt
//        // ✅ Hilt core
//        implementation("com.google.dagger:hilt-android:2.51.1")
//        kapt("com.google.dagger:hilt-compiler:2.51.1")
//
//        // ✅ Hilt navigation (optional but recommended)
//        implementation("androidx.hilt:hilt-navigation-fragment:1.2.0")
//
//        // ✅ Navigation
//        implementation("androidx.navigation:navigation-fragment-ktx:2.8.3")
//        implementation("androidx.navigation:navigation-ui-ktx:2.8.3")
//
//        // ✅ Coil
//        implementation("io.coil-kt:coil:2.7.0")
//        implementation("io.coil-kt:coil-compose:2.7.0")
//
//        // ✅ Kotlin Serialization
//        implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")
//
//        // ✅ ViewPager2
//        implementation("androidx.viewpager2:viewpager2:1.1.0")
//
//        // ✅ Razorpay
//        implementation("com.razorpay:checkout:1.6.38")
//
//    // Supabase (STABLE)
//    // In dependencies block, replace your 3 supabase lines with:
//
//    implementation(platform("io.github.jan-tennert.supabase:bom:3.0.3"))
//    implementation("io.github.jan-tennert.supabase:auth-kt")
//    implementation("io.github.jan-tennert.supabase:storage-kt")
//    implementation("io.github.jan-tennert.supabase:postgrest-kt")
//    // Required HTTP client
//    implementation("io.ktor:ktor-client-okhttp:2.3.7")
//
//    // Coil (image loading)
//    implementation("io.coil-kt:coil-compose:2.7.0")
//    implementation("androidx.hilt:hilt-navigation-compose:1.2.0")
//
//
//
//
//}

//new 1
//plugins {
//    alias(libs.plugins.android.application)
//    alias(libs.plugins.kotlin.android)
//    alias(libs.plugins.kotlin.kapt)
//    alias(libs.plugins.kotlin.serialization)
//    alias(libs.plugins.hilt)
//    alias(libs.plugins.google.gms.google.services)
//}
//
//android {
//    namespace = "com.example.shoppingapp"
//    compileSdk = 35                          // ✅ was 34
//
//    defaultConfig {
//        applicationId = "com.example.shoppingapp"
//        minSdk = 24
//        targetSdk = 35                       // ✅ was 34
//        versionCode = 1
//        versionName = "1.0"
//        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
//        vectorDrawables {
//            useSupportLibrary = true
//        }
//    }
//
//    buildTypes {
//        release {
//            isMinifyEnabled = false
//            proguardFiles(
//                getDefaultProguardFile("proguard-android-optimize.txt"),
//                "proguard-rules.pro"
//            )
//        }
//    }
//    compileOptions {
//        sourceCompatibility = JavaVersion.VERSION_1_8
//        targetCompatibility = JavaVersion.VERSION_1_8
//    }
//    kotlinOptions {
//        jvmTarget = "1.8"
//    }
//    buildFeatures {
//        compose = true
//    }
//    composeOptions {
//        kotlinCompilerExtensionVersion = "1.5.8"
//    }
//    packaging {
//        resources {
//            excludes += "/META-INF/{AL2.0,LGPL2.1}"
//        }
//    }
//}
//
//dependencies {
//    implementation(libs.androidx.core.ktx)
//    implementation(libs.androidx.lifecycle.runtime.ktx)
//    implementation(libs.androidx.activity.compose)
//    implementation(platform(libs.androidx.compose.bom))
//    implementation(libs.androidx.ui)
//    implementation(libs.androidx.ui.graphics)
//    implementation(libs.androidx.ui.tooling.preview)
//    implementation(libs.androidx.material3)
//
//    // Firebase
//    implementation(libs.firebase.auth)
//    implementation(libs.androidx.credentials)
//    implementation(libs.androidx.credentials.play.services.auth)
//    implementation(libs.googleid)
//
//    // ✅ Navigation — jvmstubs REMOVED, keep only android
//   // implementation(libs.androidx.navigation.compose.android)
//    implementation("androidx.navigation:navigation-compose:2.8.4")
//
//    // Testing
//    testImplementation(libs.junit)
//    androidTestImplementation(libs.androidx.junit)
//    androidTestImplementation(libs.androidx.espresso.core)
//    androidTestImplementation(platform(libs.androidx.compose.bom))
//    androidTestImplementation(libs.androidx.ui.test.junit4)
//    debugImplementation(libs.androidx.ui.tooling)
//    debugImplementation(libs.androidx.ui.test.manifest)
//
//    // Hilt
//    implementation("com.google.dagger:hilt-android:2.51.1")
//    kapt("com.google.dagger:hilt-compiler:2.51.1")
//    implementation("androidx.hilt:hilt-navigation-fragment:1.2.0")
//    implementation("androidx.hilt:hilt-navigation-compose:1.2.0")
//
//    // Navigation (fragment/ui ktx)
//    implementation("androidx.navigation:navigation-fragment-ktx:2.8.3")
//    implementation("androidx.navigation:navigation-ui-ktx:2.8.3")
//
//    // Coil
//    implementation("io.coil-kt:coil:2.7.0")
//    implementation("io.coil-kt:coil-compose:2.7.0")
//
//    // Kotlin Serialization
//    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")
//
//    // ViewPager2
//    implementation("androidx.viewpager2:viewpager2:1.1.0")
//
//    // Razorpay
//    implementation("com.razorpay:checkout:1.6.38")
//
//    // Supabase
//    implementation(platform("io.github.jan-tennert.supabase:bom:3.0.3"))
//    implementation("io.github.jan-tennert.supabase:auth-kt")
//    implementation("io.github.jan-tennert.supabase:storage-kt")
//    implementation("io.github.jan-tennert.supabase:postgrest-kt")
//
//    // ✅ Ktor — updated to 3.x to match Supabase BOM 3.x
//    implementation("io.ktor:ktor-client-android:3.0.3")
//}
// ─── app/build.gradle.kts ────────────────────────────────────────────────────
// Kotlin 2.1.0 uses the NEW Compose Compiler Gradle plugin.
// Remove: composeOptions { kotlinCompilerExtensionVersion = "..." }
// Add:    alias(libs.plugins.compose.compiler)




//new2
//plugins {
//    alias(libs.plugins.android.application)
//    alias(libs.plugins.jetbrains.kotlin.android)
//    alias(libs.plugins.compose.compiler)          // NEW — Kotlin 2.1.0 compose compiler
//    alias(libs.plugins.kotlin.serialization)      // kotlinx.serialization
//    alias(libs.plugins.hilt)
//    alias(libs.plugins.google.services)
//    kotlin("kapt")
//}
//
//android {
//    namespace = "com.example.shoppingapp"
//    compileSdk = 35
//
//    defaultConfig {
//        applicationId = "com.example.shoppingapp"
//        minSdk = 24
//        targetSdk = 35
//        versionCode = 1
//        versionName = "1.0"
//        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
//        vectorDrawables { useSupportLibrary = true }
//    }
//
//    buildTypes {
//        release {
//            isMinifyEnabled = false
//            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
//        }
//    }
//
//    compileOptions {
//        sourceCompatibility = JavaVersion.VERSION_11
//        targetCompatibility = JavaVersion.VERSION_11
//    }
//
//    kotlinOptions {
//        jvmTarget = "11"
//    }
//
//    buildFeatures {
//        compose = true
//    }
//
//    // ✅ DO NOT add composeOptions block — the compose.compiler plugin handles this automatically
//    // ❌ REMOVE this if you had it:
//    //    composeOptions { kotlinCompilerExtensionVersion = "1.5.8" }
//
//    packaging {
//        resources { excludes += "/META-INF/{AL2.0,LGPL2.1}" }
//    }
//}
//
//dependencies {
//    // ── Compose BOM ───────────────────────────────────────────────────────────
//    implementation(platform(libs.androidx.compose.bom))
//    implementation(libs.androidx.ui)
//    implementation(libs.androidx.ui.graphics)
//    implementation(libs.androidx.ui.tooling.preview)
//    implementation(libs.androidx.material3)
//    debugImplementation(libs.androidx.ui.tooling)
//    debugImplementation(libs.androidx.ui.test.manifest)
//    androidTestImplementation(libs.androidx.ui.test.junit4)
//
//    // ── AndroidX Core ─────────────────────────────────────────────────────────
//    implementation(libs.androidx.core.ktx)
//    implementation(libs.androidx.lifecycle.runtime.ktx)
//    implementation(libs.androidx.lifecycle.viewmodel.compose)
//    implementation(libs.androidx.lifecycle.runtime.compose)
//    implementation(libs.androidx.activity.compose)
//    implementation(libs.androidx.navigation.compose)
//
//    // ── Hilt ──────────────────────────────────────────────────────────────────
//    implementation(libs.hilt.android)
//    kapt(libs.hilt.compiler)
//    implementation(libs.hilt.navigation.compose)
//
//    // ── Supabase BOM ──────────────────────────────────────────────────────────
//    implementation(platform(libs.supabase.bom))
//    implementation(libs.supabase.postgrest)
//    implementation(libs.supabase.storage)
//    implementation(libs.supabase.auth)
//
//    // ── Ktor (Supabase engine) ────────────────────────────────────────────────
//    implementation(libs.ktor.client.android)
//    implementation(libs.ktor.client.core)
//    implementation(libs.ktor.utils)
//
//    // ── Kotlinx Serialization ─────────────────────────────────────────────────
//    implementation(libs.kotlinx.serialization.json)
//
//    // ── Coroutines ────────────────────────────────────────────────────────────
//    implementation(libs.kotlinx.coroutines.android)
//    implementation(libs.kotlinx.coroutines.core)
//
//    // ── Firebase ──────────────────────────────────────────────────────────────
//    implementation(platform(libs.firebase.bom))
//    implementation(libs.firebase.auth)
//    implementation(libs.firebase.firestore)
//
//    // ── Coil ──────────────────────────────────────────────────────────────────
//    implementation(libs.coil.compose)
//
//    // ── DataStore ────────────────────────────────────────────────────────────
//    implementation(libs.datastore.preferences)
//
//    // ── Test ──────────────────────────────────────────────────────────────────
//    testImplementation(libs.junit)
//    androidTestImplementation(libs.androidx.junit)
//    androidTestImplementation(libs.androidx.espresso.core)
//    androidTestImplementation(platform(libs.androidx.compose.bom))
//}
//
//// Allow references to generated code
//kapt {
//    correctErrorTypes = true
//}

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.hilt)
    alias(libs.plugins.google.services)
    alias(libs.plugins.ksp)                               // REPLACED kotlin("kapt")
}

android {
    namespace = "com.example.shoppingapp"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.shoppingapp"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables { useSupportLibrary = true }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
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

    packaging {
        resources { excludes += "/META-INF/{AL2.0,LGPL2.1}" }
    }
}

dependencies {
    // ── Compose BOM ───────────────────────────────────────────────────────────
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
    androidTestImplementation(libs.androidx.ui.test.junit4)

    // ── AndroidX Core ─────────────────────────────────────────────────────────
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation.compose)

    // ── Hilt ──────────────────────────────────────────────────────────────────
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)                               // REPLACED kapt -> ksp
    implementation(libs.hilt.navigation.compose)

    // ── Supabase BOM ──────────────────────────────────────────────────────────
    implementation(platform(libs.supabase.bom))
    implementation(libs.supabase.postgrest)
    implementation(libs.supabase.storage)
    implementation(libs.supabase.auth)

    // ── Ktor (Supabase engine) ────────────────────────────────────────────────
    implementation(libs.ktor.client.android)
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.utils)

    // ── Kotlinx Serialization ─────────────────────────────────────────────────
    implementation(libs.kotlinx.serialization.json)

    // ── Coroutines ────────────────────────────────────────────────────────────
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.coroutines.core)

    // ── Firebase ──────────────────────────────────────────────────────────────
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.auth)
    implementation(libs.firebase.firestore)

    // ── Coil ──────────────────────────────────────────────────────────────────
    implementation(libs.coil.compose)

    // ── DataStore ────────────────────────────────────────────────────────────
    implementation(libs.datastore.preferences)

    // ── Test ──────────────────────────────────────────────────────────────────
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
}
// NOTE: kapt block removed entirely — not needed with ksp
