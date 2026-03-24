plugins {
    kotlin("multiplatform") version "2.1.10"
}

group = "com.waitaminute.security"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

kotlin {
    jvm {
        withJava()
        compilations.all {
            kotlinOptions.jvmTarget = "21" // Updated to match environment
        }
    }

    // Keep your macosArm64 config here so it's ready for later
    macosArm64("macos") {
        binaries {
            executable {
                baseName = "genpass"
                entryPoint = "main"
            }
        }
    }

    // Target for Intel Macs (Friends)
    macosX64 {
        binaries {
            executable {
                baseName = "genpass-intel"
            }
        }
    }

    // Target for Windows 11
    mingwX64("windows") {
        binaries {
            executable {
                baseName = "genpass"
            }
        }
    }

    sourceSets {
        val commonMain by getting {
            dependencies {
                // Shared logic stays here
            }
        }
        val jvmMain by getting {
            dependsOn(commonMain)
        }
    }
}

// Custom task to run the JVM target without the 'application' plugin conflict
tasks.register<JavaExec>("jvmRun") {
    group = "application"
    mainClass.set("MainKt")
    val compilation = kotlin.targets.getByName<org.jetbrains.kotlin.gradle.targets.jvm.KotlinJvmTarget>("jvm")
        .compilations.getByName("main")
    
    classpath = compilation.output.allOutputs + compilation.runtimeDependencyFiles
}
