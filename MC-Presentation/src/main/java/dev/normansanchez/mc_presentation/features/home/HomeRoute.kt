package dev.normansanchez.mc_presentation.features.home

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Connects [HomeViewModel] to [HomeScreen].
 *
 * @param contentPadding Space kept clear around the content, including the floating bottom bar.
 */
@Composable
fun HomeRoute(
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    HomeScreen(
        uiState = state,
        modifier = modifier,
        contentPadding = contentPadding
    )
}
