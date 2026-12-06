package dev.normansanchez.mc_presentation.features.more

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
 * Holds the state of the More tab.
 */
@HiltViewModel
class MoreViewModel @Inject constructor(
    localizable: Localizable
) : ViewModel(), MoreContract {

    private val uiState = MutableStateFlow(MoreProvider.getInitialState(localizable))
    override val state: StateFlow<MoreContract.State> = uiState.asStateFlow()

    override val effect: Flow<MoreContract.Effect> = emptyFlow()

    override fun event(event: MoreContract.Event) = Unit
}
