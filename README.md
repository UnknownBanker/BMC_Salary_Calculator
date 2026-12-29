# BMC Salary Calculator (Android)

Native Android application built with Kotlin, Jetpack Compose and Material 3.

## Build toolchain

- JDK 25 (Gradle runtime)
- Gradle 9.9.4
- Android Gradle Plugin 9.4.1
- Kotlin Gradle Plugin 2.5.0
- Jetpack Compose BOM 2026.12.00
- Android SDK Platform 37.2 and Build Tools 37.0.0
- Minimum Android API: 24
- Target Android API: 36
- Java/Kotlin bytecode target: 17

## Implemented application features

- Directory of all 22 calculators with search and category filters.
- Dedicated input form for each calculator.
- Calculation result panels with copy and Android share actions.
- Local calculation history (last 30 entries).
- Material 3 light/dark theme support.
- Basic calculation-engine unit tests.
- CI build, APK generation and SHA-256 verification.

## Build

Use JDK 25 and install Android SDK Platform 37.2 with Build Tools 37.0.0.

```bash
gradle --no-daemon clean testDebugUnitTest assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`

## SHA-256

```bash
cd app/build/outputs/apk/debug
sha256sum app-debug.apk | tee app-debug.apk.sha256
sha256sum --check app-debug.apk.sha256
```

GitHub Actions performs these steps and uploads the APK and checksum artifact.

## Calculation accuracy

The provided offline ZIP contains the calculator home page and links, but not the individual calculator pages or their source formulas. Therefore, calculations that depend on BMC circulars, service rules, grade/pay matrix, retirement eligibility, or specific claim limits are currently estimates and must be validated against the applicable official rules before production use. Income-tax slab estimates are based on the general individual slabs for tax year 2026-27; special-rate income, surcharge, individual exemptions and all eligibility conditions are not fully modelled.

## Development branch

Work is maintained on `android-material3-foundation`. The `main` branch is not modified.
