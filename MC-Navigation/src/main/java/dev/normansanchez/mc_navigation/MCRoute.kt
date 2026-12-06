package dev.normansanchez.mc_navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/**
 * Every destination of the app.
 *
 * Routes live in the navigation module so any feature can navigate to another one without
 * depending on it. They are [Serializable] because `rememberNavBackStack` saves the back stack
 * across process death.
 */
sealed interface MCRoute : NavKey {

    /**
     * Onboarding screen shown on first launch.
     */
    @Serializable
    data object Welcome : MCRoute

    /**
     * Sign-in screen, opened directly when a callback link arrives.
     *
     * @property email Account prefilled from the link.
     * @property verified Whether the link confirmed the account.
     * @property error Error code to show, when the link carried one.
     */
    @Serializable
    data class SignIn(
        val email: String? = null,
        val verified: Boolean = false,
        val error: String? = null
    ) : MCRoute
}
