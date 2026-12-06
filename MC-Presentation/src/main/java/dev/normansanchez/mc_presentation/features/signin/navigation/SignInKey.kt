package dev.normansanchez.mc_presentation.features.signin.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/**
 * Sign-in destination, optionally filled from an auth callback link.
 *
 * @property email Email returned by the callback, if any.
 * @property verified Whether the callback confirmed the account.
 * @property error Error returned by the callback, if any.
 */
@Serializable
data class SignInKey(
    val email: String? = null,
    val verified: Boolean = false,
    val error: String? = null
) : NavKey
