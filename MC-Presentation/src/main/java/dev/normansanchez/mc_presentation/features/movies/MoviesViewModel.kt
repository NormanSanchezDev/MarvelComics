package dev.normansanchez.mc_presentation.features.movies

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.normansanchez.mc_core.localizable.Localizable
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Holds the films of the Movies tab and turns taps into [MoviesContract.Effect.OpenUrl].
 */
@HiltViewModel
class MoviesViewModel @Inject constructor(
    localizable: Localizable
) : ViewModel(), MoviesContract {

    private val movies = MoviesMocks.saga

    private val uiState = MutableStateFlow(
        MoviesProvider.getInitialState(
            localizable = localizable,
            movies = movies,
            onPlayClicked = { index -> event(MoviesContract.Event.OnPlayClicked(index)) },
            onWebsiteClicked = { index -> event(MoviesContract.Event.OnWebsiteClicked(index)) }
        )
    )
    override val state: StateFlow<MoviesContract.State> = uiState.asStateFlow()

    private val uiEffect = MutableSharedFlow<MoviesContract.Effect>()
    override val effect: Flow<MoviesContract.Effect>
        get() = uiEffect.asSharedFlow()

    override fun event(event: MoviesContract.Event) {
        when (event) {
            is MoviesContract.Event.OnPlayClicked -> openMovie(event.index)
            is MoviesContract.Event.OnWebsiteClicked -> openMovie(event.index)
        }
    }

    private fun openMovie(index: Int) {
        val movie = movies.getOrNull(index) ?: return
        viewModelScope.launch { uiEffect.emit(MoviesContract.Effect.OpenUrl(movie.url)) }
    }
}
