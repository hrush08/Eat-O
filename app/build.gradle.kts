plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.eato.foodcomparator"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.eato.foodcomparator"
        minSdk = 24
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
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.material.icons.extended)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging.interceptor)
    implementation(libs.coil.compose)
    implementation(libs.gson)
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}

tasks.register("cleanupDuplicateIcons") {
    doLast {
        val mipmapDirs = listOf(
            "src/main/res/mipmap-hdpi",
            "src/main/res/mipmap-mdpi",
            "src/main/res/mipmap-xhdpi",
            "src/main/res/mipmap-xxhdpi",
            "src/main/res/mipmap-xxxhdpi"
        )
        mipmapDirs.forEach { dirPath ->
            val dir = file(dirPath)
            if (dir.exists()) {
                dir.listFiles()?.forEach { file ->
                    if (file.name.endsWith(".webp") && 
                        (file.name.startsWith("ic_launcher") || file.name.startsWith("ic_launcher_round"))) {
                        if (file.delete()) {
                            println("Deleted: ${file.path}")
                        }
                    }
                }
            }
        }
        val weirdDir = file("src/main/res/{drawable,values,mipmap-hdpi,mipmap-mdpi,mipmap-xhdpi,mipmap-xxhdpi,mipmap-xxxhdpi}")
        if (weirdDir.exists()) {
            if (weirdDir.deleteRecursively()) {
                println("Deleted weird directory: ${weirdDir.path}")
            } else {
                println("Failed to delete weird directory: ${weirdDir.path}")
            }
        }
    }
}
