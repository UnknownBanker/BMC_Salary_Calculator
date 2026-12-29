# BMC Salary Calculator (Android)

Native Android application built with Kotlin, Jetpack Compose and Material 3.

## Build toolchain

- JDK 25 (Gradle runtime)
- Gradle 9.9.4
- Android Gradle Plugin 9.4.1
- Kotlin Gradle Plugin 2.5.0
- Jetpack Compose BOM 2026.12.00
- Android SDK Platform 37 (preview channel; required by current stable AndroidX dependencies)
- Minimum Android API: 24
- Target Android API: 36 (stable production target)
- Java/Kotlin bytecode target: 17 for broad Android runtime compatibility

AGP 9 provides built-in Kotlin support. The project pins Kotlin Gradle Plugin 2.5.0 and uses the matching Compose compiler plugin.

## Build

Use JDK 25 and Android SDK Platform 36 with Build Tools 36.0.0 installed.

```bash
gradle --no-daemon clean testDebugUnitTest assembleDebug
```

The debug APK is generated at:

`app/build/outputs/apk/debug/app-debug.apk`

## SHA-256 verification

```bash
cd app/build/outputs/apk/debug
sha256sum app-debug.apk | tee app-debug.apk.sha256
sha256sum --check app-debug.apk.sha256
```

GitHub Actions performs the same build and checksum verification, then uploads the APK and its `.sha256` file as a workflow artifact.

## Project status

The shared Material 3 foundation and calculator directory are in place. Individual calculator screens and verified calculation engines are being implemented in subsequent stages.
