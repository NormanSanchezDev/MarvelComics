package dev.normansanchez.mc_presentation.features.welcome.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet
import dev.normansanchez.mc_navigation.MCNavEntryInstaller
import dev.normansanchez.mc_navigation.MCNavigator
import dev.normansanchez.mc_presentation.features.signin.navigation.SignInKey
import dev.normansanchez.mc_presentation.features.welcome.WelcomeRoute
import javax.inject.Inject

internal class WelcomeNavEntryInstaller @Inject constructor() : MCNavEntryInstaller {

    override fun EntryProviderScope<NavKey>.install(navigator: MCNavigator) {
        entry<WelcomeKey> {
            WelcomeRoute(
                onNavigateToSignIn = { navigator.navigate(SignInKey()) },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Module
@InstallIn(SingletonComponent::class)
internal interface WelcomeNavigationModule {

    @Binds
    @IntoSet
    fun bindWelcomeNavEntryInstaller(installer: WelcomeNavEntryInstaller): MCNavEntryInstaller
}