package dev.normansanchez.mc_presentation.features.movies

import dev.normansanchez.mc_core.generics.MVI
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.text.MCTextModel

interface MoviesContract : MVI<MoviesContract.State, MoviesContract.Effect, MoviesContract.Event> {

    /**
     * Everything [MoviesScreen] renders, built by [MoviesProvider].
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
