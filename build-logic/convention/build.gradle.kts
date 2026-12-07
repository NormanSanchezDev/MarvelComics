plugins {
    `kotlin-dsl`
}

group = "dev.normansanchez.marvelcomics.buildlogic"

dependencies {
    compileOnly(libs.android.gradle.plugin)
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = libs.plugins.marvelcomics.android.application.get().pluginId
            implementationClass = "dev.normansanchez.marvelcomics.buildlogic.AndroidApplicationConventionPlugin"
        }
        register("androidLibrary") {
            id = libs.plugins.marvelcomics.android.library.get().pluginId
            implementationClass = "dev.normansanchez.marvelcomics.buildlogic.AndroidLibraryConventionPlugin"
        }
    }
}
