package dev.normansanchez.mc_presentation.features.welcome

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.normansanchez.mc_core.localizable.Localizable
import dev.normansanchez.mc_presentation.features.welcome.WelcomeProvider.getInitialState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WelcomeViewModel @Inject constructor(
    private val localizable: Localizable
): ViewModel(), WelcomeContract {

    private val uiState = MutableStateFlow(getInitialState(
        localizable = localizable,
        onGetStartedClicked = { sendEffect(WelcomeContract.Effect.NavigateToSignIn) }
    ))
    override val state: StateFlow<WelcomeContract.State>
        get() = uiState.asStateFlow()

    private val uiEffect = MutableSharedFlow<WelcomeContract.Effect>()
    override val effect: Flow<WelcomeContract.Effect>
        get() = uiEffect.asSharedFlow()

    override fun event(event: WelcomeContract.Event) {
        when (event) {
            WelcomeContract.Event.OnGetStartedClicked -> sendEffect(WelcomeContract.Effect.NavigateToSignIn)
        }
    }

    private fun sendEffect(effect: WelcomeContract.Effect) {
        viewModelScope.launch { uiEffect.emit(effect) }
    }
}