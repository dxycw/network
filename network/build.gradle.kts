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
                api("io.ktor:ktor-client-core:3.6.2")
                // 是 Ktor HTTP 客户端的一个引擎（Engine）实现
                api("io.ktor:ktor-client-cio:3.6.2")
                // 是自动为每个目标平台选择并配置一个经过官方推荐的、开箱即用的 HTTP 客户端引擎
                api("io.ktor:ktor-client-engine-defaults:3.6.2")

                api("io.ktor:ktor-client-serialization:3.6.2")

                // JSON 序列化（必须配合 content-negotiation）
                api("io.ktor:ktor-client-content-negotiation:3.6.2")
                // JSON 序列化转换器。它本身不自动生效，需要配合 ktor-client-content-negotiation 插件一起使用，才能在请求/响应中自动进行 JSON 编解码。
                api("io.ktor:ktor-serialization-kotlinx-json:3.6.2")

            }
        }

        commonTest {
            dependencies {
                implementation(libs.kotlin.test)
            }
        }

        androidMain {
            dependencies {
                api("io.ktor:ktor-client-android:3.6.2")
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
                api("io.ktor:ktor-client-java:3.6.2")
            }
        }

        iosMain {
            dependencies {
                api("io.ktor:ktor-client-ios:3.6.2")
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

mavenPublishing {
    // 指向 Central Portal（不是旧的 OSSRH）
    publishToMavenCentral()

    // 自动签名所有 publication
    signAllPublications()

    coordinates(
        groupId = "io.github.dxycw",
        artifactId = "network",
        version = "1.0.0" // 从 gradle.properties 或版本目录读取更佳
    )

    pom {
        name.set("network")
        description.set("用于Kotlin多平台项目（Android、iOS、Desktop (Windows, MacOS 和 Linux)和 Web）的“Network”网络包，使用Jetpack Compose Multiplatform开发。 注意：本库是本作者个人私库（不公开分享本库，不建议他人使用），如果想使用本库可以在项目中使用依赖库或克隆分支（可以自己新建一个分支修改本库，不可提交到本库），请不要上传提交，请勿私自外传本项目。")
        url.set("https://github.com/dxycw/network")

        licenses {
            license {
                name.set("Apache-2.0")
                url.set("https://www.apache.org/licenses/LICENSE-2.0")
            }
        }
        developers {
            developer {
                id.set("dxycw")
                name.set("network")
                email.set("3293666408@qq.com")
            }
        }
        scm {
            connection.set("scm:git:git://github.com/dxycw/network.git")
            developerConnection.set("scm:git:ssh://github.com/dxycw/network.git")
            url.set("https://github.com/dxycw/network")
        }
    }
}