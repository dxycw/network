
> [!CAUTION]
>
> **注意：本库是本作者个人私库（不公开分享本库，不建议他人使用），如果想使用本库可以在项目中使用依赖库或克隆分支（可以自己新建一个分支修改本库，不可提交到本库），请不要上传提交，请勿私自外传本项目。**


<div align="center">

<h1>
  Compose Multiplatform Network
</h1>

**一款强大的Kotlin多平台“Network”网络包，可以使用网络和json内容，适用于 Compose Multiplatform 的 Kotlin 多平台项目。**

[![Maven Central](https://img.shields.io/maven-central/v/io.github.dxycw/network?label=Maven%20Central&color=orange)](https://central.sonatype.com/artifact/io.github.dxycw/network)
[![Kotlin](https://img.shields.io/badge/kotlin-v2.4.21-blue.svg?logo=kotlin)](http://kotlinlang.org)
[![Compose Multiplatform](https://img.shields.io/badge/Compose%20Multiplatform-v1.12.2-blue)](https://github.com/JetBrains/compose-multiplatform)

![badge-android](http://img.shields.io/badge/platform-android-6EDB8D.svg?style=flat)
![badge-ios](http://img.shields.io/badge/platform-ios-CDCDCD.svg?style=flat)
![badge-desktop](http://img.shields.io/badge/platform-desktop-DB413D.svg?style=flat)
![badge-web](https://img.shields.io/badge/platform-web-59B6EC.svg?style=flat)

</div>

## 使用

1. 在项目中添加依赖项的方法：

```kotlin
// 在项目的 build.gradle.kts 文件中添加依赖项
kotlin {
    sourceSets {
        // 多平台，
        commonMain.dependencies {
            // 如果使用多平台 Jetpack Compose Multiplatform 项目，请添加以下依赖项
            implementation("io.github.dxycw:network:1.0.0")
        }
    }
}
```

2. 使用ktor-serialization-kotlinx-json需要添加`plugin.serialization`插件，否则报错（注意在哪个模块或平台使用就在哪个模块或平台添加）；

```kotlin
plugins {
    kotlin("plugin.serialization") version "${和项目的 kotlin 版本相同}"
}
```

3. 支持平台

| 平台                              | 是否支持 |
|-----------------------------------|----------|
| Android                           | 已支持   |
| Desktop (Windows, MacOS, Linux)   | 已支持   |
| IOS (iosArm64, iosSimulatorArm64) | 已支持   |
| Web (WasmJS, JS)                  | 已支持   |

## 更新日志

### 1.0.0

* 优化 项目文档，完善使用方法、平台支持、依赖库等信息；
* 发布到 Maven Central 仓库；
* 添加 Multiplatform平台的 io.ktor:ktor-client-core 依赖库版本为 3.6.2；
* 添加 Multiplatform平台的 io.ktor:ktor-client-cio 依赖库版本为 3.6.2；
* 添加 Multiplatform平台的 io.ktor:ktor-client-engine-defaults 依赖库版本为 3.6.2；
* 添加 Multiplatform平台的 io.ktor:ktor-client-content-negotiation 依赖库版本为 3.6.2；
* 添加 Multiplatform平台的 io.ktor:ktor-serialization-kotlinx-json 依赖库版本为 3.6.2；
* 添加 Android平台的 io.ktor:ktor-client-android 依赖库版本为 3.6.2；
* 添加 Desktop平台的 io.ktor:ktor-client-java 依赖库版本为 3.6.2；
* 添加 iOS平台的 io.ktor:ktor-client-ios 依赖库版本为 3.6.2；