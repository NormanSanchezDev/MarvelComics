package dev.normansanchez.mc_presentation.features.characters

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Connects [CharactersViewModel] to [CharactersScreen].
 *
 * @param contentPadding Space kept clear around the content, including the floating bottom bar.
 */
@Composable
fun CharactersRoute(
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
    viewModel: CharactersViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    CharactersScreen(
        uiState = state,
        modifier = modifier,
        contentPadding = contentPadding
    )
}
