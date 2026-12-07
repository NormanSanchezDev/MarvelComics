package dev.normansanchez.mc_presentation.features.signin.navigation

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
import dev.normansanchez.mc_presentation.features.signin.SignInScreen
import javax.inject.Inject

internal class SignInNavEntryInstaller @Inject constructor() : MCNavEntryInstaller {

    override fun EntryProviderScope<NavKey>.install(navigator: MCNavigator) {
        entry<SignInKey> { key ->
            SignInScreen(key = key, modifier = Modifier.fillMaxSize())
        }
    }
}

@Module
@InstallIn(SingletonComponent::class)
internal interface SignInNavigationModule {

    @Binds
    @IntoSet
    fun bindSignInNavEntryInstaller(installer: SignInNavEntryInstaller): MCNavEntryInstaller
}
