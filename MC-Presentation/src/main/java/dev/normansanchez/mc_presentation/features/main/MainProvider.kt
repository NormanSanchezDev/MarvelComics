package dev.normansanchez.mc_presentation.features.main

import androidx.compose.ui.text.style.TextAlign
import dev.normansanchez.mc_core.localizable.Localizable
import dev.normansanchez.mc_designsystem.components.navigation.MCNavigationItem
import dev.normansanchez.mc_designsystem.components.text.MCTextColor
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType

/**
 * Builds every model [MainScreen] renders.
 *
 * Shared by [MainViewModel] and the previews, so both show the same content.
 */
object MainProvider {

    fun getInitialState(localizable: Localizable, selected: MainTab = MainTab.HOME): MainContract.State {
        return MainContract.State(
            tabs = MainTab.entries.map { tab -> tab.toItem(localizable) },
            selected = selected,
            titles = MainTab.entries.associateWith { tab -> title(localizable, tab) }
        )
    }

    private fun MainTab.toItem(localizable: Localizable) = MCNavigationItem(
        id = ordinal,
        label = localizable.localized(label),
        icon = icon,
        selectedIcon = selectedIcon
    )

    private fun title(localizable: Localizable, tab: MainTab) = MCTextModel(
        text = localizable.localized(tab.label).uppercase(),
        type = MCTextType.HEADLINE_LARGE,
        color = MCTextColor.PRIMARY_TEXT,
        textAlign = TextAlign.Center
    )
}
