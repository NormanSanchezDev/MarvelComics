package dev.normansanchez.mc_presentation.features.home

import androidx.compose.ui.text.style.TextAlign
import dev.normansanchez.mc_core.localizable.Localizable
import dev.normansanchez.mc_designsystem.components.carousel.MCCarouselItemModel
import dev.normansanchez.mc_designsystem.components.comic.MCComicBannerModel
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.image.MCImageScrim
import dev.normansanchez.mc_designsystem.components.list.MCRankedItemModel
import dev.normansanchez.mc_designsystem.components.text.MCTextColor
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_presentation.R
import dev.normansanchez.mc_presentation.features.movies.MovieFeature
import dev.normansanchez.mc_presentation.features.movies.MoviesMocks

/**
 * Builds every model [HomeScreen] renders.
 *
 * Shared by [HomeViewModel] and the previews, so both show the same content.
 */
object HomeProvider {

    fun getInitialState(
        localizable: Localizable,
        movies: List<MovieFeature> = MoviesMocks.saga,
        comics: List<HomeComic> = HomeMocks.mostVisitedComics
    ) = HomeContract.State(
        background = MCImageModel(
            image = R.drawable.home_background_img,
            scrim = MCImageScrim.VERTICAL
        ),
        eyebrow = MCTextModel(
            text = localizable.localized(R.string.home_eyebrow),
            type = MCTextType.LABEL_LARGE,
            color = MCTextColor.PRIMARY
        ),
        title = MCTextModel(
            text = localizable.localized(R.string.main_tab_home).uppercase(),
            type = MCTextType.DISPLAY_SMALL,
            color = MCTextColor.PRIMARY_TEXT
        ),
        subtitle = MCTextModel(
            text = localizable.localized(R.string.home_subtitle),
            type = MCTextType.BODY_LARGE,
            color = MCTextColor.SECONDARY_TEXT
        ),
        recommendedMoviesTitle = sectionTitle(localizable.localized(R.string.home_recommended_movies_title)),
        recommendedMovies = movies.map { movie ->
            HomeContract.Recommendation(
                movie = movie,
                card = movie.toCarouselItem(),
                facts = localizable.localized(
                    R.string.home_movie_facts,
                    movie.releaseYear,
                    localizable.localized(R.string.movies_runtime, movie.runtimeMinutes),
                    localizable.localized(R.string.movies_phase, movie.phase)
                )
            )
        },
        timelineBanner = MCComicBannerModel(
            tag = MCTextModel(
                text = localizable.localized(R.string.home_timeline_tag),
                type = MCTextType.LABEL_LARGE,
                isBold = true
            ),
            message = MCTextModel(
                text = localizable.localized(R.string.home_timeline_message),
                type = MCTextType.TITLE_MEDIUM,
                isBold = true
            ),
            action = MCTextModel(
                text = localizable.localized(R.string.home_timeline_action),
                type = MCTextType.LABEL_LARGE,
                isBold = true
            )
        ),
        mostVisitedComicsTitle = sectionTitle(localizable.localized(R.string.home_most_visited_title)),
        mostVisitedComics = comics.mapIndexed { index, comic -> comic.toRankedItem(index + 1, localizable) }
    )

    private fun sectionTitle(text: String) = MCTextModel(
        text = text,
        type = MCTextType.TITLE_LARGE,
        color = MCTextColor.PRIMARY_TEXT,
        isBold = true
    )

    private fun MovieFeature.toCarouselItem() = MCCarouselItemModel(
        image = MCImageModel(image = poster, contentDescription = title),
        title = MCTextModel(text = title, type = MCTextType.TITLE_MEDIUM, maxLines = 2, isBold = true),
        subtitle = MCTextModel(text = releaseYear.toString(), type = MCTextType.LABEL_MEDIUM)
    )

    private fun HomeComic.toRankedItem(position: Int, localizable: Localizable) = MCRankedItemModel(
        rank = MCTextModel(
            text = position.toString(),
            type = MCTextType.DISPLAY_SMALL,
            color = MCTextColor.PRIMARY,
            textAlign = TextAlign.Center,
            isBold = true
        ),
        image = MCImageModel(image = cover, contentDescription = title),
        title = MCTextModel(
            text = title,
            type = MCTextType.TITLE_MEDIUM,
            color = MCTextColor.PRIMARY_TEXT,
            maxLines = 2
        ),
        subtitle = MCTextModel(
            text = "$year · $creators",
            type = MCTextType.BODY_SMALL,
            color = MCTextColor.SECONDARY_TEXT,
            maxLines = 1
        ),
        meta = MCTextModel(
            text = localizable.localized(R.string.home_comic_visits, visits),
            type = MCTextType.LABEL_MEDIUM,
            color = MCTextColor.PRIMARY
        )
    )
}
