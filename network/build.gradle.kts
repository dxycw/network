import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.androidLint)

    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)

    kotlin("plugin.serialization") version "2.4.21"

    id("com.vanniktech.maven.publish") version "0.37.0" // 使用最新稳定版
}

kotlin {

    android {
        namespace = "com.network"
        compileSdk {
            version = release(37)
        }
        minSdk = libs.versions.android.minSdk.get().toInt()

        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
        androidResources {
            enable = true
        }

        withHostTestBuilder {}

        withDeviceTestBuilder { sourceSetTreeName = "test" }.configure {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
    }

    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "networkKit"
            isStatic = true
        }
    }

    jvm("desktop") {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    js {
        browser()
        binaries.executable()
    }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        binaries.executable()
    }

    sourceSets {
        commonMain {
            dependencies {
                implementation(libs.kotlin.stdlib)
                // Add KMP dependencies here
                implementation(libs.compose.runtime)

                // 必需。提供 HTTP 客户端的全部核心功能（发请求、收响应、插件系统等
                api("io.ktor:ktor-client-core:3.6.1")
                // 是 Ktor HTTP 客户端的一个引擎（Engine）实现
                api("io.ktor:ktor-client-cio:3.6.1")
                // 是自动为每个目标平台选择并配置一个经过官方推荐的、开箱即用的 HTTP 客户端引擎
                api("io.ktor:ktor-client-engine-defaults:3.6.1")
                // JSON 序列化（必须配合 content-negotiation）
                api("io.ktor:ktor-client-content-negotiation:3.6.1")
                // JSON 序列化转换器。它本身不自动生效，需要配合 ktor-client-content-negotiation 插件一起使用，才能在请求/响应中自动进行 JSON 编解码。
                api("io.ktor:ktor-serialization-kotlinx-json:3.6.1")

            }
        }

        commonTest {
            dependencies {
                implementation(libs.kotlin.test)
            }
        }

        androidMain {
            dependencies {
                api("io.ktor:ktor-client-android:3.6.1")
            }
        }

        getByName("androidDeviceTest") {
            dependencies {
                implementation(libs.androidx.core)
                implementation(libs.androidx.testExt.junit)
                implementation(libs.androidx.testRunner)
            }
        }

        getByName("desktopMain") {
            dependencies {
                api("io.ktor:ktor-client-java:3.6.1")
            }
        }

        iosMain {
            dependencies {
                api("io.ktor:ktor-client-ios:3.6.1")
            }
        }

        jsMain {
            dependencies {

            }
        }

        wasmJsMain {
            dependencies {

            }
        }

    }

}

dependencies {
    androidRuntimeClasspath(libs.compose.uiTooling)
}