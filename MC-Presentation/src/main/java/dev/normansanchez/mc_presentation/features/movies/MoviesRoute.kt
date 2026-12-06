package dev.normansanchez.mc_presentation.features.movies

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Connects [MoviesViewModel] to [MoviesScreen].
 *
 * @param contentPadding Space kept clear around the content, including the floating bottom bar.
 */
@Composable
fun MoviesRoute(
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
    viewModel: MoviesViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    MoviesScreen(
        uiState = state,
        modifier = modifier,
        contentPadding = contentPadding
    )
}
