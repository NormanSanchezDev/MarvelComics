package dev.normansanchez.mc_presentation.features.series

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Connects [SeriesViewModel] to [SeriesScreen].
 *
 * @param contentPadding Space kept clear around the content, including the floating bottom bar.
 */
@Composable
fun SeriesRoute(
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
    viewModel: SeriesViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    SeriesScreen(
        uiState = state,
        modifier = modifier,
        contentPadding = contentPadding
    )
}
