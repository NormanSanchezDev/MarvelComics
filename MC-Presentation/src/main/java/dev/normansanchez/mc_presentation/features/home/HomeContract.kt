package dev.normansanchez.mc_presentation.features.home

import dev.normansanchez.mc_core.generics.MVI
import dev.normansanchez.mc_designsystem.components.carousel.MCCarouselItemModel
import dev.normansanchez.mc_designsystem.components.comic.MCComicBannerModel
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.list.MCRankedItemModel
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_presentation.features.movies.MovieFeature

interface HomeContract : MVI<HomeContract.State, HomeContract.Effect, HomeContract.Event> {

    /**
     * Everything [HomeScreen] renders, built by [HomeProvider].
     *
     * @property background Full screen image behind the content, with its scrim.
     * @property eyebrow Small label above the title.
     * @property title Headline of the tab.
     * @property subtitle Short description under the title.
     * @property recommendedMoviesTitle Header of the recommended movies carousel.
     * @property recommendedMovies Cards of the recommended movies carousel.
     * @property timelineBanner Comic panel that invites the user to the watch order guide.
     * @property mostVisitedComicsTitle Header of the most visited comics list.
     * @property mostVisitedComics Rows of the most visited comics list, best first.
     */
    data class State(
        val background: MCImageModel,
        val eyebrow: MCTextModel,
        val title: MCTextModel,
        val subtitle: MCTextModel,
        val recommendedMoviesTitle: MCTextModel,
        val recommendedMovies: List<Recommendation>,
        val timelineBanner: MCComicBannerModel,
        val mostVisitedComicsTitle: MCTextModel,
        val mostVisitedComics: List<MCRankedItemModel>
    )

    data class Recommendation(val movie: MovieFeature, val card: MCCarouselItemModel, val facts: String)

    sealed interface Effect

    sealed interface Event
}
