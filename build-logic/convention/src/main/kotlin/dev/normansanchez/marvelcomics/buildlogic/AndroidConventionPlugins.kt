package dev.normansanchez.marvelcomics.buildlogic

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

/**
 * SDK levels and Java version shared by every module.
 */
internal object MarvelSdk {
    const val COMPILE = 37
    const val COMPILE_MINOR = 1
    const val MIN = 35
    const val TARGET = 36
    val JAVA = JavaVersion.VERSION_11
}

/**
 * Applies `com.android.application` with the shared SDK levels, flavors and build types.
 *
 * Release builds run R8: code shrinking, obfuscation, optimization and resource shrinking.
 */
class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        target.pluginManager.apply("com.android.application")
        target.extensions.configure<ApplicationExtension> {
            compileSdk {
                version = release(MarvelSdk.COMPILE) {
                    minorApiLevel = MarvelSdk.COMPILE_MINOR
                }
            }
            defaultConfig {
                minSdk = MarvelSdk.MIN
                targetSdk = MarvelSdk.TARGET
                testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
            }
            compileOptions {
                sourceCompatibility = MarvelSdk.JAVA
                targetCompatibility = MarvelSdk.JAVA
            }
            buildTypes {
                getByName("debug") {
                    applicationIdSuffix = ".debug"
                    isDebuggable = true
                    enableUnitTestCoverage = true
                    enableAndroidTestCoverage = true
                }
                getByName("release") {
                    isDebuggable = false
                    isMinifyEnabled = true
                    isShrinkResources = true
                    proguardFiles(
                        getDefaultProguardFile("proguard-android-optimize.txt"),
                        target.file("src/main/keepRules/rules.keep"),
                    )
                }
            }
            configureFlavors()
        }
    }
}

/**
 * Applies `com.android.library` with the same SDK levels and flavors as the app.
 */
class AndroidLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        target.pluginManager.apply("com.android.library")
        target.extensions.configure<LibraryExtension> {
            compileSdk {
                version = release(MarvelSdk.COMPILE) {
                    minorApiLevel = MarvelSdk.COMPILE_MINOR
                }
            }
            defaultConfig {
                minSdk = MarvelSdk.MIN
                testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
            }
            compileOptions {
                sourceCompatibility = MarvelSdk.JAVA
                targetCompatibility = MarvelSdk.JAVA
            }
            configureFlavors()
        }
    }
}
