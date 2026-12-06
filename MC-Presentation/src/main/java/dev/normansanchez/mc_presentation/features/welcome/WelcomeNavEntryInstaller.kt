package dev.normansanchez.mc_presentation.features.welcome

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import dev.normansanchez.mc_navigation.MCNavEntryInstaller
import dev.normansanchez.mc_navigation.MCNavigator
import dev.normansanchez.mc_navigation.MCRoute
import javax.inject.Inject

/**
 * Registers [MCRoute.Welcome] in the navigation host.
 */
class WelcomeNavEntryInstaller @Inject constructor() : MCNavEntryInstaller {

    override fun EntryProviderScope<NavKey>.install(navigator: MCNavigator) {
        entry<MCRoute.Welcome> {
            WelcomeScreen(
                modifier = Modifier.fillMaxSize(),
                onGetStarted = { navigator.navigate(MCRoute.SignIn()) }
            )
        }
    }
}
