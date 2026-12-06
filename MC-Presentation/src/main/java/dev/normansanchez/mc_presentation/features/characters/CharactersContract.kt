package dev.normansanchez.mc_presentation.features.characters

import dev.normansanchez.mc_domain.characters.CharacterSummary
import dev.normansanchez.mc_core.generics.MVI
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.text.MCTextModel

interface CharactersContract : MVI<CharactersContract.State, CharactersContract.Effect, CharactersContract.Event> {

    /**
     * Everything [CharactersScreen] renders, built by [CharactersProvider].
     *
     * @property background Full screen image behind the content, with its scrim.
     * @property eyebrow Small label above the title.
     * @property title Headline of the tab.
     * @property subtitle Short description under the title.
     */
    data class State(
        val background: MCImageModel,
        val eyebrow: MCTextModel,
        val title: MCTextModel,
        val subtitle: MCTextModel,
        val query: String = "",
        val results: List<CharacterSummary> = emptyList(),
        val loading: Boolean = true,
        val hasCatalog: Boolean = false,
        val failed: Boolean = false
    )

    sealed interface Effect

    sealed interface Event {
        data class Search(val value: String) : Event
        data object Open : Event
        data object Retry : Event
    }
}
