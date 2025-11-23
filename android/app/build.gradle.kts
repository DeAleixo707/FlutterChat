plugins {
    id("com.android.application")
    id("kotlin-android")
    id("dev.flutter.flutter-gradle-plugin")
    id("com.google.gms.google-services")
}

android {
    namespace = "mz.com.chat"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = "29.0.13113456"
    buildToolsVersion = "36.0.0"

    defaultConfig {
        applicationId = "mz.com.chat"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_11.toString()
    }

    dependencies {
    // Firebase BoM (Bill of Materials)
    implementation(platform("com.google.firebase:firebase-bom:33.16.0"))

    // Firebase Analytics
    implementation("com.google.firebase:firebase-analytics")

    // (Opcional) Firebase Firestore - se estiver usando
    implementation("com.google.firebase:firebase-firestore")

    // Outras dependências, se precisar
}
}

flutter {
    source = "../.."
}


