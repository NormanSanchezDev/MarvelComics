package dev.normansanchez.mc_navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay

/**
 * App navigation host built on Navigation 3.
 *
 * Owns the back stack, so it is saved across configuration changes and process death.
 * Each feature adds its screens through an [MCNavEntryInstaller].
 *
 * @param startKey First entry of the back stack.
 * @param installers Features that register their entries.
 * @param pendingRoute Route pushed once from outside the host, such as a deep link.
 * @param onPendingRouteHandled Called after [pendingRoute] is on the back stack.
 */
@Composable
fun MCNavHost(
    startKey: NavKey,
    installers: Set<MCNavEntryInstaller>,
    modifier: Modifier = Modifier,
    pendingRoute: NavKey? = null,
    onPendingRouteHandled: () -> Unit = {}
) {
    val backStack = rememberNavBackStack(startKey)
    val navigator = remember(backStack) { BackStackNavigator(backStack) }
    val currentOnPendingRouteHandled by rememberUpdatedState(onPendingRouteHandled)

    LaunchedEffect(pendingRoute) {
        val route = pendingRoute ?: return@LaunchedEffect
        if (backStack.lastOrNull() != route) navigator.navigate(route)
        currentOnPendingRouteHandled()
    }

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        onBack = { navigator.back() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            installers.forEach { installer -> with(installer) { install(navigator) } }
        },
    )
}
