plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

val releaseStoreFile = providers.gradleProperty("BMC_RELEASE_STORE_FILE").orNull
    ?: System.getenv("BMC_RELEASE_STORE_FILE")
val releaseStorePassword = providers.gradleProperty("BMC_RELEASE_STORE_PASSWORD").orNull
    ?: System.getenv("BMC_RELEASE_STORE_PASSWORD")
val releaseKeyAlias = providers.gradleProperty("BMC_RELEASE_KEY_ALIAS").orNull
    ?: System.getenv("BMC_RELEASE_KEY_ALIAS")
val releaseKeyPassword = providers.gradleProperty("BMC_RELEASE_KEY_PASSWORD").orNull
    ?: System.getenv("BMC_RELEASE_KEY_PASSWORD")

val releaseSigningConfigured = listOf(
    releaseStoreFile,
    releaseStorePassword,
    releaseKeyAlias,
    releaseKeyPassword
).all { !it.isNullOrBlank() }

val releaseTaskRequested = gradle.startParameter.taskNames.any {
    it.contains("release", ignoreCase = true)
}

if (releaseTaskRequested && !releaseSigningConfigured) {
    throw GradleException(
        "Release signing is not configured. Set BMC_RELEASE_STORE_FILE, " +
            "BMC_RELEASE_STORE_PASSWORD, BMC_RELEASE_KEY_ALIAS and BMC_RELEASE_KEY_PASSWORD."
    )
}

android {
    namespace = "in.bmcsalary.calculator"
    compileSdk = 37
    compileSdkMinor = 1
    buildToolsVersion = "37.0.0"

    defaultConfig {
        applicationId = "in.bmcsalary.calculator"
        minSdk = 24
        // Keep target API 36 until API 37 target-behavior and policy validation is complete.
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0"
    }

    signingConfigs {
        create("release") {
            if (releaseSigningConfigured) {
                storeFile = file(requireNotNull(releaseStoreFile))
                storePassword = releaseStorePassword
                keyAlias = releaseKeyAlias
                keyPassword = releaseKeyPassword
            }
        }
    }

    buildTypes {
        getByName("release") {
            signingConfig = signingConfigs.getByName("release")
        }
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        isCoreLibraryDesugaringEnabled = true
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.5")
    implementation(platform("androidx.compose:compose-bom:2026.12.00"))
    implementation("androidx.activity:activity-compose:1.13.1")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.navigation:navigation-compose:2.10.2")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.11.1")
    implementation("com.ibm.icu:icu4j:79.1")
    implementation("com.google.android.libraries.ads.mobile.sdk:ads-mobile-sdk:1.7.0")
    implementation("com.google.android.ump:user-messaging-platform:4.0.0")
    debugImplementation("androidx.compose.ui:ui-tooling")
    testImplementation("junit:junit:4.13.2")
}
