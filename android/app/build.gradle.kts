import java.util.Properties
import java.io.FileInputStream

plugins {
    id("com.android.application")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

// Load environment variables from .env file
val envProperties = Properties()
val envFile = File(rootProject.projectDir.parent, ".env")
val hasEnvFile = envFile.exists()
if (hasEnvFile) {
    envProperties.load(FileInputStream(envFile))
}

android {
    namespace = "com.example.init_3_44_1"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    defaultConfig {
        // TODO: Specify your own unique Application ID (https://developer.android.com/studio/build/application-id.html).
        applicationId = "com.example.init_3_44_1"
        // You can update the following values to match your application needs.
        // For more information, see: https://flutter.dev/to/review-gradle-config.
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName

        // Intercom keys from .env so MyApp can init the SDK in Application.onCreate
        buildConfigField("String", "INTERCOM_APP_ID", "\"${envProperties.getProperty("INTERCOM_APP_ID", "")}\"")
        buildConfigField("String", "INTERCOM_ANDROID_KEY", "\"${envProperties.getProperty("INTERCOM_ANDROID_API_KEY", "")}\"")
    }

    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        release {
            // TODO: Add your own signing config for the release build.
            // Signing with the debug keys for now, so `flutter run --release` works.
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}

flutter {
    source = "../.."
}
