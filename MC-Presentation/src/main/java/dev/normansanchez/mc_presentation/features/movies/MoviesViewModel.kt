package dev.normansanchez.mc_presentation.features.movies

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
 * Holds the state of the Movies tab.
 */
@HiltViewModel
class MoviesViewModel @Inject constructor(
    localizable: Localizable
) : ViewModel(), MoviesContract {

    private val uiState = MutableStateFlow(MoviesProvider.getInitialState(localizable))
    override val state: StateFlow<MoviesContract.State> = uiState.asStateFlow()

    override val effect: Flow<MoviesContract.Effect> = emptyFlow()

    override fun event(event: MoviesContract.Event) = Unit
}
