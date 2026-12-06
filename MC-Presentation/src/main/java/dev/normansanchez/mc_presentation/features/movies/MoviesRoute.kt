package dev.normansanchez.mc_presentation.features.movies

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Connects [MoviesViewModel] to [MoviesScreen], and opens each
 * [MoviesContract.Effect.OpenUrl] in the browser.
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
    val uriHandler = LocalUriHandler.current

    LaunchedEffect(viewModel) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is MoviesContract.Effect.OpenUrl -> runCatching { uriHandler.openUri(effect.url) }
            }
        }
    }

    MoviesScreen(
        uiState = state,
        modifier = modifier,
        contentPadding = contentPadding
    )
}
