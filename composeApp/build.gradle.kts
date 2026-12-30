import java.util.Base64
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.multiplatform")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.compose")
}
kotlin {
    applyDefaultHierarchyTemplate()
    androidTarget { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }
    iosArm64(); iosSimulatorArm64()
    jvm("desktop")
    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime); implementation(compose.foundation)
            implementation(compose.material3); implementation(compose.ui)
            implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.9.0")
            implementation("io.ktor:ktor-client-core:3.0.2")
            implementation("org.jetbrains.androidx.lifecycle:lifecycle-runtime-compose:2.8.4")
            implementation("org.jetbrains.androidx.lifecycle:lifecycle-viewmodel-compose:2.8.4")
        }
        val androidMain by getting
        androidMain.dependencies {
            implementation("androidx.activity:activity-compose:1.9.3")
            implementation("io.ktor:ktor-client-okhttp:3.0.2")
            implementation("org.mozilla:rhino:1.7.15") // 插件 JS 沙箱（安卓）
        }
        val iosMain by getting
        iosMain.dependencies { implementation("io.ktor:ktor-client-darwin:3.0.2") }
        val desktopMain by getting
        desktopMain.dependencies {
            implementation(compose.desktop.currentOs)
            implementation("io.ktor:ktor-client-okhttp:3.0.2")
            implementation("org.mozilla:rhino:1.7.15")
        }
    }
}
android {
    namespace = "app.tinglan"; compileSdk = 36
    signingConfigs {
        named("debug") {
            val b64 = file("debug.keystore.b64")
            if (b64.exists()) {
                val ks = file("debug.keystore")
                ks.writeBytes(Base64.getDecoder().decode(b64.readText().trim()))
                storeFile = ks; storePassword = "tinglan"; keyAlias = "tinglan"; keyPassword = "tinglan"
            }
        }
    }
    defaultConfig { applicationId = "app.tinglan"; minSdk = 26; targetSdk = 36; versionCode = 1; versionName = "0.1.0" }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
}
compose.desktop { application { mainClass = "app.tinglan.MainKt" } }
configurations.all { resolutionStrategy { force("org.jetbrains.kotlin:kotlin-stdlib:2.0.21") } }
