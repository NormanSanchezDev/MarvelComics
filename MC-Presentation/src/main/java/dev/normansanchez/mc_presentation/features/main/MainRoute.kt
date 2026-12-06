package dev.normansanchez.mc_presentation.features.main

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Connects [MainViewModel] to [MainScreen].
 */
@Composable
fun MainRoute(
    onNavigateToCharacterDetail: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MainViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    MainScreen(
        uiState = state,
        onEvent = viewModel::event,
        onNavigateToCharacterDetail = onNavigateToCharacterDetail,
        modifier = modifier
    )
}
