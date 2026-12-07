package dev.normansanchez.mc_presentation.features.main

import dev.normansanchez.mc_core.generics.MVI
import dev.normansanchez.mc_designsystem.components.navigation.MCNavigationItem

interface MainContract : MVI<MainContract.State, MainContract.Effect, MainContract.Event> {

    /**
     * Everything [MainScreen] renders, built by [MainProvider].
     *
     * @property tabs Bottom bar destinations, one per [MainTab].
     * @property selected Tab whose content is shown.
     */
    data class State(
        val tabs: List<MCNavigationItem>,
        val selected: MainTab
    )

    sealed interface Effect

    sealed interface Event {
        /**
         * The user tapped the bottom bar destination with [id].
         */
        data class OnTabSelected(val id: Int) : Event
    }
}
