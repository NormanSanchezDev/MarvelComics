package dev.normansanchez.mc_presentation.features.appentry

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.normansanchez.mc_designsystem.components.background.MCBackground
import dev.normansanchez.mc_navigation.MCNavEntryInstaller
import dev.normansanchez.mc_navigation.MCNavHost

/**
 * Root composable of the app.
 *
 * Shows the themed background until [AppEntryViewModel] resolves the start route, then hosts
 * every feature registered through [installers]. A callback [link] becomes a sign-in route
 * pushed on top of the back stack.
 *
 * @param link Data of the launching or newest intent, or `null`.
 * @param onLinkHandled Called once [link] was handed to the view model, so the caller can clear it.
 */
@Composable
fun AppEntryRoute(
    link: String?,
    installers: Set<MCNavEntryInstaller>,
    onLinkHandled: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AppEntryViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val currentOnLinkHandled by rememberUpdatedState(onLinkHandled)

    LaunchedEffect(link) {
        if (link == null) return@LaunchedEffect
        viewModel.onLink(link)
        currentOnLinkHandled()
    }

    val startRoute = state.startRoute
    if (startRoute == null) {
        MCBackground(modifier = modifier) {}
        return
    }
    MCNavHost(
        startKey = startRoute,
        installers = installers,
        modifier = modifier,
        pendingRoute = state.signIn,
        onPendingRouteHandled = viewModel::onSignInShown
    )
}
