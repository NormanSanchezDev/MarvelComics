package dev.normansanchez.mc_domain.callback

/**
 * Outcome of a sign-in callback link opened from outside the app.
 *
 * @property email Account the link was issued for, when present.
 * @property verified Whether the backend confirmed the account.
 * @property error Backend error code carried by the link, when present.
 */
data class SignInCallback(
    val email: String?,
    val verified: Boolean,
    val error: String?
)
