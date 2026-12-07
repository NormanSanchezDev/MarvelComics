package dev.normansanchez.mc_presentation.features.movies

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import dev.normansanchez.mc_core.localizable.AndroidLocalizable
import dev.normansanchez.mc_designsystem.animation.MCMotion
import dev.normansanchez.mc_designsystem.components.button.MCButton
import dev.normansanchez.mc_designsystem.components.card.MCInfoCard
import dev.normansanchez.mc_designsystem.components.card.MCInfoField
import dev.normansanchez.mc_designsystem.components.carousel.MCFeatureCarousel
import dev.normansanchez.mc_designsystem.components.tag.MCTagRow
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.utilities.DarkPreview
import kotlinx.coroutines.launch

/**
 * Movies tab: a full screen carousel of the saga's films with the selected film's details below.
 *
 * The carousel fills the first screen; the link under its rail scrolls down to the details,
 * which follow the selected slide. Play and the website button open the film's page on marvel.com.
 *
 * @param uiState Models to render.
 * @param contentPadding Space kept clear around the content, including the floating bottom bar.
 */
@Composable
fun MoviesScreen(
    uiState: MoviesContract.State,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(MCSpacing.large)
) {
    val pagerState = rememberPagerState { uiState.slides.size }
    val sections = rememberPagerState { if (uiState.details.isEmpty()) 1 else 2 }
    val scope = rememberCoroutineScope()

    VerticalPager(
        state = sections,
        flingBehavior = PagerDefaults.flingBehavior(
            state = sections,
            snapPositionalThreshold = SECTION_SNAP_THRESHOLD,
            snapAnimationSpec = MCMotion.timed(SECTION_SETTLE_MILLIS)
        ),
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) { section ->
        if (section == 0) {
            MCFeatureCarousel(
                slides = uiState.slides,
                railTitle = uiState.railTitle,
                onMoreClick = {
                    if (sections.pageCount > 1) scope.launch {
                        sections.animateScrollToPage(1, animationSpec = MCMotion.timed(SECTION_SETTLE_MILLIS))
                    }
                },
                pagerState = pagerState,
                contentPadding = contentPadding
            )
        } else {
            uiState.details.getOrNull(pagerState.currentPage)?.let { details ->
                MovieDetails(details = details, contentPadding = contentPadding)
            }
        }
    }
}

private const val SECTION_SETTLE_MILLIS = 460
private const val SECTION_SNAP_THRESHOLD = 0.12f

/**
 * Details of the selected film, at least one screen tall so the more link lands right on them.
 */
@Composable
private fun MovieDetails(
    details: MoviesContract.Details,
    contentPadding: PaddingValues
) {
    val layoutDirection = LocalLayoutDirection.current
    CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onBackground) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(
                    start = contentPadding.calculateStartPadding(layoutDirection),
                    end = contentPadding.calculateEndPadding(layoutDirection),
                    top = contentPadding.calculateTopPadding() + MCSpacing.large,
                    bottom = contentPadding.calculateBottomPadding() + MCSpacing.large
                ),
            verticalArrangement = Arrangement.spacedBy(MCSpacing.medium)
        ) {
            MCText(model = details.title)
            MCTagRow(tags = details.tags)
            MCText(model = details.synopsisTitle)
            MCText(model = details.synopsis)
            MCInfoCard(
                title = details.infoTitle,
                modifier = Modifier.fillMaxWidth()
            ) {
                details.fields.forEach { field -> MCInfoField(model = field) }
            }
            MCButton(
                modifier = Modifier.fillMaxWidth(),
                model = details.website
            )
        }
    }
}

/**
 * Builds the state with [MoviesMocks], using strings read from the preview's resources.
 */
@Composable
private fun rememberPreviewState(): MoviesContract.State {
    val context = LocalContext.current
    return remember(context) {
        MoviesProvider.getInitialState(
            localizable = AndroidLocalizable(context),
            movies = MoviesMocks.saga,
            onPlayClicked = {},
            onWebsiteClicked = {}
        )
    }
}

@Composable
fun MoviesScreenPreview() {
    MoviesScreen(uiState = rememberPreviewState())
}

@DarkPreview
@Composable
fun MoviesScreenPreviewDark() {
    MoviesScreen(uiState = rememberPreviewState())
}
