package dev.normansanchez.mc_presentation.features.characterdetail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Connects [CharacterDetailViewModel] to [CharacterDetailScreen].
 *
 * Loads the character, and turns each [CharacterDetailContract.Effect] into the matching
 * navigation callback.
 *
 * @param id Character to show.
 * @param onNavigateBack Called when the view model asks to close the screen.
 */
@Composable
fun CharacterDetailRoute(
    id: Int,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CharacterDetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val currentOnNavigateBack by rememberUpdatedState(onNavigateBack)

    LaunchedEffect(viewModel, id) {
        viewModel.event(CharacterDetailContract.Event.OnStart(id))
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collect { effect ->
            when (effect) {
                CharacterDetailContract.Effect.NavigateBack -> currentOnNavigateBack()
            }
        }
    }

    CharacterDetailScreen(
        uiState = state,
        modifier = modifier
    )
}
