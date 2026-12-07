package dev.normansanchez.mc_presentation.features.more

import dev.normansanchez.mc_core.generics.MVI
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.text.MCTextModel

interface MoreContract : MVI<MoreContract.State, MoreContract.Effect, MoreContract.Event> {

    /**
     * Everything [MoreScreen] renders, built by [MoreProvider].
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
        val subtitle: MCTextModel
    )

    sealed interface Effect

    sealed interface Event
}
