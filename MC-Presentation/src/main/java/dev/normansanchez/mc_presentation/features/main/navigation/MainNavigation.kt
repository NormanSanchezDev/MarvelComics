package dev.normansanchez.mc_presentation.features.main.navigation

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
import dev.normansanchez.mc_presentation.features.characterdetail.CharacterDetailRoute
import dev.normansanchez.mc_presentation.features.main.MainRoute
import javax.inject.Inject

@kotlinx.serialization.Serializable
internal data class CharacterDetailKey(val id: Int) : NavKey

internal class MainNavEntryInstaller @Inject constructor() : MCNavEntryInstaller {

    override fun EntryProviderScope<NavKey>.install(navigator: MCNavigator) {
        entry<MainKey> {
            MainRoute(modifier = Modifier.fillMaxSize(), onNavigateToCharacterDetail = { navigator.navigate(CharacterDetailKey(it)) })
        }
        entry<CharacterDetailKey> { key ->
            CharacterDetailRoute(id = key.id, onNavigateBack = { navigator.back() })
        }
    }
}

@Module
@InstallIn(SingletonComponent::class)
internal interface MainNavigationModule {

    @Binds
    @IntoSet
    fun bindMainNavEntryInstaller(installer: MainNavEntryInstaller): MCNavEntryInstaller
}
