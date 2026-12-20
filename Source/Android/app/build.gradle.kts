// DuoFold: Dolphin (Wii / GameCube) built as a library inside the DuoFold app.
// The original application build script is kept next to this file as build.gradle.kts.dolphin-app.
plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlin.serialization)
}

@Suppress("UnstableApiUsage")
android {
    namespace = "org.dolphinemu.dolphinemu"
    compileSdk = 37
    ndkVersion = "30.0.15729638"

    buildFeatures {
        compose = true
        viewBinding = true
        buildConfig = true
        resValues = true
    }

    compileOptions {
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    lint {
        abortOnError = false
    }

    defaultConfig {
        minSdk = 24

        // Values an application module would provide (the library has no version of its own)
        buildConfigField("String", "VERSION_NAME", "\"2609b\"")
        buildConfigField("String", "APPLICATION_ID", "\"dev.danhabib.duofold.wii\"")
        buildConfigField("String", "GIT_HASH", "\"2609b\"")
        buildConfigField("String", "BRANCH", "\"duofold\"")
        resValue("string", "app_name_suffixed", "DuoFold Wii")

        consumerProguardFiles("consumer-rules.pro")

        ndk {
            abiFilters += listOf("arm64-v8a", "x86_64")
        }

        externalNativeBuild {
            cmake {
                arguments(
                    "-DANDROID_STL=c++_static",
                    "-DANDROID_SUPPORT_FLEXIBLE_PAGE_SIZES=ON",
                    "-DCMAKE_BUILD_TYPE=Release",
                    "-DCMAKE_JOB_POOLS=compile=6;link=2",
                    "-DCMAKE_JOB_POOL_COMPILE=compile",
                    "-DCMAKE_JOB_POOL_LINK=link"
                )
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    externalNativeBuild {
        cmake {
            path = file("../../../CMakeLists.txt")
            version = "3.31.6"
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}

dependencies {
    coreLibraryDesugaring(dolphinLibs.desugar.jdk.libs)

    implementation(dolphinLibs.androidx.core.ktx)
    implementation(dolphinLibs.androidx.appcompat)
    implementation(dolphinLibs.androidx.cardview)
    implementation(dolphinLibs.androidx.recyclerview)
    implementation(dolphinLibs.androidx.constraintlayout)
    implementation(dolphinLibs.androidx.fragment.ktx)
    implementation(dolphinLibs.androidx.slidingpanelayout)
    implementation(dolphinLibs.material)
    implementation(dolphinLibs.androidx.core.splashscreen)
    implementation(dolphinLibs.androidx.preference.ktx)
    implementation(dolphinLibs.androidx.profileinstaller)

    // Kotlin extensions for lifecycle components
    implementation(dolphinLibs.androidx.lifecycle.livedata.ktx)
    implementation(dolphinLibs.androidx.lifecycle.viewmodel.ktx)
    implementation(dolphinLibs.androidx.lifecycle.runtime.ktx)

    // Android TV UI libraries.
    implementation(dolphinLibs.androidx.leanback)
    implementation(dolphinLibs.androidx.tvprovider)
    implementation(dolphinLibs.androidx.swiperefreshlayout)

    // For loading game covers from disk and GameTDB
    implementation(dolphinLibs.coil)
    implementation(dolphinLibs.coil.compose)

    // For loading custom GPU drivers
    implementation(dolphinLibs.kotlinx.serialization.json)

    implementation(dolphinLibs.kotlinx.coroutines.android)

    implementation(dolphinLibs.filepicker)

    // Jetpack Compose
    implementation(platform(dolphinLibs.androidx.compose.bom))
    implementation(dolphinLibs.androidx.activity.compose)
    implementation(dolphinLibs.androidx.compose.material.icons)
    implementation(dolphinLibs.androidx.compose.material3)
    implementation(dolphinLibs.androidx.compose.material3.adaptive)
    implementation(dolphinLibs.androidx.compose.runtime.livedata)
    implementation(dolphinLibs.androidx.compose.ui)
    implementation(dolphinLibs.androidx.compose.ui.tooling)
    implementation(dolphinLibs.androidx.compose.ui.tooling.preview)

    implementation(dolphinLibs.accompanist)
}
