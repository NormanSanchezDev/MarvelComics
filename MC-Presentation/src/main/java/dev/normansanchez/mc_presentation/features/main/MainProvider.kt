package dev.normansanchez.mc_presentation.features.main

import dev.normansanchez.mc_core.localizable.Localizable
import dev.normansanchez.mc_designsystem.components.navigation.MCNavigationItem

/**
 * Builds every model [MainScreen] renders.
 *
 * Shared by [MainViewModel] and the previews, so both show the same content.
 */
object MainProvider {

    fun getInitialState(localizable: Localizable, selected: MainTab = MainTab.HOME): MainContract.State {
        return MainContract.State(
            tabs = MainTab.entries.map { tab -> tab.toItem(localizable) },
            selected = selected
        )
    }

    private fun MainTab.toItem(localizable: Localizable) = MCNavigationItem(
        id = ordinal,
        label = localizable.localized(label),
        icon = icon,
        selectedIcon = selectedIcon
    )
}
