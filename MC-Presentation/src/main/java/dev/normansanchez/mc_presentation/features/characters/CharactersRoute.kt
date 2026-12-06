package dev.normansanchez.mc_presentation.features.characters

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun CharactersRoute(
    contentPadding: PaddingValues,
    onCharacter: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CharactersViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(viewModel) { viewModel.event(CharactersContract.Event.Open) }
    CharactersScreen(uiState = state, modifier = modifier, contentPadding = contentPadding,
        onEvent = viewModel::event, onCharacter = onCharacter)
}
