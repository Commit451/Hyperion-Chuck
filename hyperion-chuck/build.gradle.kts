plugins {
    alias(libs.plugins.androidLibrary)
    `maven-publish`
}

android {
    namespace = "com.commit451.hyperion.chuck"
    // This is a Java-only library; do not introduce a Kotlin bytecode target or runtime.
    enableKotlin = false
    compileSdk {
        version = release(libs.versions.compileSdk.get().toInt()) {
            minorApiLevel = libs.versions.compileSdkMinor.get().toInt()
        }
    }

    defaultConfig {
        minSdk = libs.versions.libraryMinSdk.get().toInt()
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    compileOptions {
        // Preserve AGP 4.0's Java 7 consumer bytecode rather than adopting AGP 9's default.
        sourceCompatibility = JavaVersion.VERSION_1_7
        targetCompatibility = JavaVersion.VERSION_1_7
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    resourcePrefix = "hchuck_"

    publishing {
        singleVariant("release") {
            withSourcesJar()
            withJavadocJar()
        }
    }
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(libs.versions.compilerJdk.get().toInt())
    }
}

dependencies {
    api(libs.androidxAnnotation)
    compileOnly(libs.kotlinStdlib)
    api(libs.hyperionPlugin)
    compileOnly(libs.autoServiceAnnotations)
    annotationProcessor(libs.autoServiceProcessor)
    api(libs.chuckLibrary)
}

publishing {
    publications {
        register<MavenPublication>("release") {
            groupId = "com.github.Commit451"
            artifactId = "Hyperion-Chuck"
            version = providers.environmentVariable("VERSION").orElse(project.version.toString()).get()
            afterEvaluate {
                from(components["release"])
            }
        }
    }
}
