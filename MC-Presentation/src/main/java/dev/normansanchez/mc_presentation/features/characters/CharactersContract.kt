package dev.normansanchez.mc_presentation.features.characters

import dev.normansanchez.mc_core.generics.MVI
import dev.normansanchez.mc_designsystem.components.button.MCButtonModel
import dev.normansanchez.mc_designsystem.components.card.MCPortraitCardModel
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.textfield.MCSearchFieldModel

interface CharactersContract : MVI<CharactersContract.State, CharactersContract.Effect, CharactersContract.Event> {

    /**
     * Everything [CharactersScreen] renders, built by [CharactersProvider].
     *
     * @property background Full screen image behind the content, with its scrim.
     * @property eyebrow Small label above the title.
     * @property title Headline of the tab.
     * @property subtitle Short description under the title.
     * @property search Name filter over the roster.
     * @property isLoading Whether the roster is still being fetched for the first time.
     * @property failure Error shown when the last sync failed; `null` when it did not.
     * @property emptyMessage Text shown when the filter matches no character; `null` otherwise.
     * @property characters Cards shown so far, one page at a time, of the characters that match the filter.
 * @property hasMore Whether more matching characters remain to be shown.
     */
    data class State(
        val background: MCImageModel,
        val eyebrow: MCTextModel,
        val title: MCTextModel,
        val subtitle: MCTextModel,
        val search: MCSearchFieldModel,
        val isLoading: Boolean = true,
        val failure: Failure? = null,
        val emptyMessage: MCTextModel? = null,
        val characters: List<CharacterItem> = emptyList(),
        val hasMore: Boolean = false
    )

    /**
     * Sync error with the action that retries it.
     *
     * @property message What went wrong.
     * @property retry Button that syncs again.
     */
    data class Failure(
        val message: MCTextModel,
        val retry: MCButtonModel
    )

    /**
     * One card of the roster grid.
     *
     * @property id Character the card opens.
     * @property card Portrait and name to render.
     */
    data class CharacterItem(
        val id: Int,
        val card: MCPortraitCardModel
    )

    sealed interface Effect {
        data class NavigateToCharacterDetail(val id: Int) : Effect
    }

    sealed interface Event {
        data object OnStart : Event
        data class OnQueryChanged(val value: String) : Event
        data object OnRetryClicked : Event
        data object OnLoadMore : Event
        data class OnCharacterClicked(val id: Int) : Event
    }
}
