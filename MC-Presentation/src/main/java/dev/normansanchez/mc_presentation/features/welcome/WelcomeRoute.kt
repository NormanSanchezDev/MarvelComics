package dev.normansanchez.mc_presentation.features.welcome

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Connects [WelcomeViewModel] to [WelcomeScreen].
 *
 * Sends user actions as [WelcomeContract.Event] and turns each [WelcomeContract.Effect]
 * into the matching navigation callback.
 *
 * @param onNavigateToMain Called when the view model asks to open the main shell.
 */
@Composable
fun WelcomeRoute(
    onNavigateToMain: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: WelcomeViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val currentOnNavigateToMain by rememberUpdatedState(onNavigateToMain)

    LaunchedEffect(viewModel) {
        viewModel.effect.collect { effect ->
            when (effect) {
                WelcomeContract.Effect.NavigateToMain -> currentOnNavigateToMain()
            }
        }
    }

    WelcomeScreen(
        modifier = modifier,
        uiState = state
    )
}
