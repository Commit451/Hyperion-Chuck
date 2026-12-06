plugins {
    alias(libs.plugins.androidApplication)
}

android {
    namespace = "com.commit451.hyperion.chuck.sample"
    compileSdk {
        version = release(libs.versions.compileSdk.get().toInt()) {
            minorApiLevel = libs.versions.compileSdkMinor.get().toInt()
        }
    }

    defaultConfig {
        applicationId = "com.commit451.hyperion.chuck.sample"
        minSdk = libs.versions.appMinSdk.get().toInt()
        targetSdk = libs.versions.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    compileOptions {
        // Modern Kotlin requires JVM 8 or newer; this sample is not a published library.
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
}

kotlin {
    jvmToolchain(libs.versions.compilerJdk.get().toInt())
}

dependencies {
    implementation(libs.kotlinStdlib)
    implementation(libs.androidxAppcompat)
    implementation(libs.material)

    debugImplementation(libs.hyperionCore)
    debugImplementation(project(":hyperion-chuck"))

    releaseImplementation(libs.hyperionCoreNoOp)
    releaseImplementation(libs.chuckLibraryNoOp)
}
