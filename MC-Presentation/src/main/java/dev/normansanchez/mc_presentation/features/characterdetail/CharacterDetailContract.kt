package dev.normansanchez.mc_presentation.features.characterdetail

import dev.normansanchez.mc_core.generics.MVI
import dev.normansanchez.mc_designsystem.components.button.MCIconButtonModel
import dev.normansanchez.mc_designsystem.components.card.MCInfoFieldModel
import dev.normansanchez.mc_designsystem.components.image.MCRemoteImageModel
import dev.normansanchez.mc_designsystem.components.progress.MCStatBarModel
import dev.normansanchez.mc_designsystem.components.tag.MCTagModel
import dev.normansanchez.mc_designsystem.components.text.MCTextModel

interface CharacterDetailContract :
    MVI<CharacterDetailContract.State, CharacterDetailContract.Effect, CharacterDetailContract.Event> {

    /**
     * Everything [CharacterDetailScreen] renders, built by [CharacterDetailProvider].
     *
     * @property back Button that closes the screen.
     * @property isLoading Whether the character is still being read.
     * @property missingMessage Text shown when the character does not exist; `null` otherwise.
     * @property dossier Content of the character once loaded; `null` while loading or when missing.
     */
    data class State(
        val back: MCIconButtonModel,
        val isLoading: Boolean = true,
        val missingMessage: MCTextModel? = null,
        val dossier: Dossier? = null
    )

    /**
     * Full profile of one character.
     *
     * @property portrait Edge to edge image at the top, fading into the background.
     * @property tags Short facts over the bottom of the portrait, such as publisher and alignment.
     * @property name Name over the bottom of the portrait.
     * @property realName Full name under [name]; `null` when unknown or equal to [name].
     * @property stats Card with one bar per known power stat; `null` when every stat is unknown.
     * @property sections Cards of labeled fields with known values, in display order; empty cards are left out.
     */
    data class Dossier(
        val portrait: MCRemoteImageModel,
        val tags: List<MCTagModel>,
        val name: MCTextModel,
        val realName: MCTextModel?,
        val stats: StatsSection?,
        val sections: List<InfoSection>
    )

    /**
     * Card of power stats.
     *
     * @property title Header of the card.
     * @property stats One bar per stat.
     */
    data class StatsSection(
        val title: MCTextModel,
        val stats: List<MCStatBarModel>
    )

    /**
     * Card of labeled fields.
     *
     * @property title Header of the card.
     * @property fields Label and value pairs.
     */
    data class InfoSection(
        val title: MCTextModel,
        val fields: List<MCInfoFieldModel>
    )

    sealed interface Effect {
        data object NavigateBack : Effect
    }

    sealed interface Event {
        data class OnStart(val id: Int) : Event
        data object OnBackClicked : Event
    }
}
