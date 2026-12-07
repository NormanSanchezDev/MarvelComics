package dev.normansanchez.marvelcomics.buildlogic

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension

/**
 * Flavor dimension shared by every module, so that choosing a variant on `:app`
 * selects the matching variant in each library.
 */
const val FLAVOR_DIMENSION = "version"

/**
 * Product flavors of the app and of every library module.
 *
 * @property flavorName Name Gradle uses for the flavor and its variants.
 * @property applicationIdSuffix Suffix added to the application id, so both flavors can be installed side by side.
 */
enum class MarvelFlavor(val flavorName: String, val applicationIdSuffix: String) {
    Dev("dev", ".dev"),
    Prod("prod", ""),
}

/**
 * Declares the shared flavors on the app, with application id and version name suffixes.
 */
internal fun ApplicationExtension.configureFlavors() {
    flavorDimensions += FLAVOR_DIMENSION
    productFlavors {
        MarvelFlavor.entries.forEach { flavor ->
            create(flavor.flavorName) {
                dimension = FLAVOR_DIMENSION
                applicationIdSuffix = flavor.applicationIdSuffix
                if (flavor == MarvelFlavor.Dev) versionNameSuffix = "-dev"
            }
        }
    }
}

/**
 * Declares the shared flavors on a library, so its variants match the app variant by name.
 */
internal fun LibraryExtension.configureFlavors() {
    flavorDimensions += FLAVOR_DIMENSION
    productFlavors {
        MarvelFlavor.entries.forEach { flavor ->
            create(flavor.flavorName) {
                dimension = FLAVOR_DIMENSION
            }
        }
    }
}
