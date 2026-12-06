package dev.normansanchez.mc_presentation.features.characters

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Connects [CharactersViewModel] to [CharactersScreen].
 *
 * Starts the roster sync, sends user actions as [CharactersContract.Event] and turns each
 * [CharactersContract.Effect] into the matching navigation callback.
 *
 * @param contentPadding Space kept clear around the content, including the floating bottom bar.
 * @param onNavigateToCharacterDetail Called with the id of the character to open.
 */
@Composable
fun CharactersRoute(
    contentPadding: PaddingValues,
    onNavigateToCharacterDetail: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CharactersViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val currentOnNavigateToCharacterDetail by rememberUpdatedState(onNavigateToCharacterDetail)

    LaunchedEffect(viewModel) {
        viewModel.event(CharactersContract.Event.OnStart)
        viewModel.effect.collect { effect ->
            when (effect) {
                is CharactersContract.Effect.NavigateToCharacterDetail -> currentOnNavigateToCharacterDetail(effect.id)
            }
        }
    }

    CharactersScreen(
        uiState = state,
        modifier = modifier,
        contentPadding = contentPadding,
        onEvent = viewModel::event
    )
}
