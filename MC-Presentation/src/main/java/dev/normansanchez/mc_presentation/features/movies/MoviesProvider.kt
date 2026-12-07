package dev.normansanchez.mc_presentation.features.movies

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.PlayArrow
import dev.normansanchez.mc_core.localizable.Localizable
import dev.normansanchez.mc_designsystem.components.button.MCButtonModel
import dev.normansanchez.mc_designsystem.components.button.MCButtonType
import dev.normansanchez.mc_designsystem.components.button.MCIconButtonModel
import dev.normansanchez.mc_designsystem.components.button.MCIconButtonType
import dev.normansanchez.mc_designsystem.components.card.MCInfoFieldModel
import dev.normansanchez.mc_designsystem.components.carousel.MCFeatureSlideModel
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.image.MCImageScrim
import dev.normansanchez.mc_designsystem.components.tag.MCTagModel
import dev.normansanchez.mc_designsystem.components.text.MCTextColor
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_presentation.R

/**
 * Builds every model [MoviesScreen] renders.
 *
 * Shared by [MoviesViewModel] and the previews, so both show the same content.
 */
object MoviesProvider {

    /**
     * @param onPlayClicked Called with the film's index when its play button is tapped.
     * @param onWebsiteClicked Called with the film's index when its website button is tapped.
     */
    fun getInitialState(
        localizable: Localizable,
        movies: List<MovieFeature>,
        onPlayClicked: (Int) -> Unit,
        onWebsiteClicked: (Int) -> Unit
    ) = MoviesContract.State(
        railTitle = MCTextModel(
            text = localizable.localized(R.string.movies_rail_title),
            type = MCTextType.TITLE_SMALL,
            isBold = true
        ),
        slides = movies.mapIndexed { index, movie ->
            getSlide(localizable = localizable, movie = movie, onPlay = { onPlayClicked(index) })
        },
        details = movies.mapIndexed { index, movie ->
            getDetails(localizable = localizable, movie = movie, onWebsite = { onWebsiteClicked(index) })
        }
    )

    private fun getSlide(
        localizable: Localizable,
        movie: MovieFeature,
        onPlay: () -> Unit
    ) = MCFeatureSlideModel(
        backdrop = MCImageModel(
            image = movie.poster,
            contentDescription = movie.title,
            scrim = MCImageScrim.VERTICAL
        ),
        thumbnail = MCImageModel(image = movie.poster, contentDescription = movie.title),
        title = MCTextModel(
            text = movie.title.uppercase(),
            type = MCTextType.DISPLAY_SMALL,
            maxLines = TITLE_MAX_LINES,
            isBold = true
        ),
        detail = MCTextModel(
            text = localizable.localized(R.string.movies_runtime, movie.runtimeMinutes),
            type = MCTextType.LABEL_LARGE
        ),
        play = MCIconButtonModel(
            icon = Icons.Outlined.PlayArrow,
            contentDescription = localizable.localized(R.string.movies_play, movie.title),
            onClick = onPlay,
            type = MCIconButtonType.OUTLINED
        ),
        more = MCTextModel(
            text = localizable.localized(R.string.movies_more, movie.title).uppercase(),
            type = MCTextType.LABEL_MEDIUM,
            maxLines = 1
        )
    )

    private fun getDetails(
        localizable: Localizable,
        movie: MovieFeature,
        onWebsite: () -> Unit
    ) = MoviesContract.Details(
        title = MCTextModel(
            text = movie.title,
            type = MCTextType.HEADLINE_MEDIUM,
            isBold = true
        ),
        tags = listOf(
            getTag(localizable.localized(R.string.movies_phase, movie.phase)),
            getTag(movie.releaseYear.toString()),
            getTag(localizable.localized(R.string.movies_runtime, movie.runtimeMinutes))
        ),
        synopsisTitle = getSectionTitle(localizable.localized(R.string.movies_synopsis_title)),
        synopsis = MCTextModel(text = movie.synopsis, type = MCTextType.BODY_LARGE),
        infoTitle = getSectionTitle(localizable.localized(R.string.movies_info_title)),
        fields = listOf(
            getField(localizable.localized(R.string.movies_director), movie.director),
            getField(localizable.localized(R.string.movies_release), movie.releaseYear.toString()),
            getField(
                localizable.localized(R.string.movies_runtime_label),
                localizable.localized(R.string.movies_runtime, movie.runtimeMinutes)
            )
        ),
        website = MCButtonModel(
            text = localizable.localized(R.string.movies_website),
            type = MCButtonType.SECONDARY,
            onClick = onWebsite
        )
    )

    private fun getTag(text: String) = MCTagModel(
        text = MCTextModel(text = text, type = MCTextType.LABEL_MEDIUM)
    )

    private fun getSectionTitle(text: String) = MCTextModel(
        text = text,
        type = MCTextType.TITLE_MEDIUM,
        isBold = true
    )

    private fun getField(label: String, value: String) = MCInfoFieldModel(
        label = MCTextModel(text = label, type = MCTextType.LABEL_MEDIUM, color = MCTextColor.PRIMARY),
        value = MCTextModel(text = value, type = MCTextType.BODY_LARGE)
    )

    private const val TITLE_MAX_LINES = 3
}
