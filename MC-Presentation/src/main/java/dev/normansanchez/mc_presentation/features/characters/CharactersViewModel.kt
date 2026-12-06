package dev.normansanchez.mc_presentation.features.characters

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.normansanchez.mc_core.localizable.Localizable
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.emptyFlow
import javax.inject.Inject

/**
 * Holds the state of the Characters tab.
 */
@HiltViewModel
class CharactersViewModel @Inject constructor(
    localizable: Localizable
) : ViewModel(), CharactersContract {

    private val uiState = MutableStateFlow(CharactersProvider.getInitialState(localizable))
    override val state: StateFlow<CharactersContract.State> = uiState.asStateFlow()

    override val effect: Flow<CharactersContract.Effect> = emptyFlow()

    override fun event(event: CharactersContract.Event) = Unit
}
