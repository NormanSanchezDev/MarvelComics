package dev.normansanchez.mc_presentation.features.more

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Connects [MoreViewModel] to [MoreScreen].
 *
 * @param contentPadding Space kept clear around the content, including the floating bottom bar.
 */
@Composable
fun MoreRoute(
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
    viewModel: MoreViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    MoreScreen(
        uiState = state,
        modifier = modifier,
        contentPadding = contentPadding
    )
}
