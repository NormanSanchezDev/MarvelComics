package dev.normansanchez.mc_presentation.features.series

import dev.normansanchez.mc_core.generics.MVI
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.text.MCTextModel

interface SeriesContract : MVI<SeriesContract.State, SeriesContract.Effect, SeriesContract.Event> {

    /**
     * Everything [SeriesScreen] renders, built by [SeriesProvider].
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
