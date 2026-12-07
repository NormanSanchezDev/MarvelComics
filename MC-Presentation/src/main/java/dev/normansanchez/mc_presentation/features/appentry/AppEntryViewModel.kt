package dev.normansanchez.mc_presentation.features.appentry

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation3.runtime.NavKey
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.normansanchez.mc_domain.callback.HandleCallbackUseCaseContract
import dev.normansanchez.mc_domain.callback.SignInCallback
import dev.normansanchez.mc_presentation.features.signin.navigation.SignInKey
import dev.normansanchez.mc_presentation.features.welcome.navigation.WelcomeKey
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * What [AppEntryRoute] renders.
 *
 * @property startRoute First entry of the back stack; `null` while it is being resolved.
 * @property processing A callback link is being handled.
 * @property signIn Sign-in route waiting to be pushed onto the back stack.
 */
data class AppEntryUiState(
    val startRoute: NavKey? = null,
    val processing: Boolean = false,
    val signIn: SignInKey? = null
)

/**
 * Root view model of the app, scoped to the activity and outside the navigation host.
 *
 * Decides the start route and turns callback links into a pending [SignInKey].
 * The last handled link is kept in [SavedStateHandle], so a recreated activity that still
 * carries the same intent does not open the sign-in screen twice.
 */
@HiltViewModel
class AppEntryViewModel @Inject constructor(
    private val saved: SavedStateHandle,
    private val handleCallback: HandleCallbackUseCaseContract
) : ViewModel() {

    private val mutableState = MutableStateFlow(AppEntryUiState(signIn = restoredSignIn()))
    val state: StateFlow<AppEntryUiState> = mutableState.asStateFlow()

    private var processingFingerprint: String? = null

    init {
        resolveStartRoute()
    }

    /**
     * Handles a link from the launching or a new intent. Repeated links are ignored.
     */
    fun onLink(link: String?) {
        if (link.isNullOrBlank()) return
        if (link == processingFingerprint || link == saved[Saved.FINGERPRINT.name]) return
        processingFingerprint = link
        mutableState.update { it.copy(processing = true) }
        viewModelScope.launch {
            val route = handleCallback(link)?.toRoute()
            saved[Saved.FINGERPRINT.name] = link
            savePendingSignIn(route)
            processingFingerprint = null
            mutableState.update { it.copy(processing = false, signIn = route) }
        }
    }

    /**
     * Clears the pending sign-in route once the navigation host pushed it.
     */
    fun onSignInShown() {
        savePendingSignIn(null)
        mutableState.update { it.copy(signIn = null) }
    }

    private fun resolveStartRoute() {
        mutableState.update { it.copy(startRoute = WelcomeKey) }
    }

    private fun restoredSignIn(): SignInKey? {
        val verified = saved.get<Boolean>(Saved.VERIFIED.name) ?: return null
        return SignInKey(
            email = saved[Saved.EMAIL.name],
            verified = verified,
            error = saved[Saved.ERROR.name]
        )
    }

    private fun savePendingSignIn(route: SignInKey?) {
        saved[Saved.EMAIL.name] = route?.email
        saved[Saved.VERIFIED.name] = route?.verified
        saved[Saved.ERROR.name] = route?.error
    }

    private fun SignInCallback.toRoute() = SignInKey(
        email = email,
        verified = verified,
        error = error
    )

    private enum class Saved { EMAIL, VERIFIED, ERROR, FINGERPRINT }
}
