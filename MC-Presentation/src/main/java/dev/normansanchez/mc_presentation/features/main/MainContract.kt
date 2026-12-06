package dev.normansanchez.mc_presentation.features.main

import dev.normansanchez.mc_core.generics.MVI
import dev.normansanchez.mc_designsystem.components.navigation.MCNavigationItem
import dev.normansanchez.mc_designsystem.components.text.MCTextModel

interface MainContract : MVI<MainContract.State, MainContract.Effect, MainContract.Event> {

    /**
     * Everything [MainScreen] renders, built by [MainProvider].
     *
     * @property tabs Bottom bar destinations, one per [MainTab].
     * @property selected Tab whose content is shown.
     * @property titles Placeholder headline of each tab until its feature exists.
     */
    data class State(
        val tabs: List<MCNavigationItem>,
        val selected: MainTab,
        val titles: Map<MainTab, MCTextModel>
    )

    sealed interface Effect

    sealed interface Event {
        /**
         * The user tapped the bottom bar destination with [id].
         */
        data class OnTabSelected(val id: Int) : Event
    }
}
