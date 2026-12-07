package dev.normansanchez.mc_presentation.features.series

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
 * Holds the state of the Series tab.
 */
@HiltViewModel
class SeriesViewModel @Inject constructor(
    localizable: Localizable
) : ViewModel(), SeriesContract {

    private val uiState = MutableStateFlow(SeriesProvider.getInitialState(localizable))
    override val state: StateFlow<SeriesContract.State> = uiState.asStateFlow()

    override val effect: Flow<SeriesContract.Effect> = emptyFlow()

    override fun event(event: SeriesContract.Event) = Unit
}
