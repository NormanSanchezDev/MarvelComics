package dev.normansanchez.mc_presentation.features.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Rect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import dev.normansanchez.mc_core.localizable.AndroidLocalizable
import dev.normansanchez.mc_designsystem.components.carousel.MCCarousel
import dev.normansanchez.mc_designsystem.components.comic.MCComicBanner
import dev.normansanchez.mc_designsystem.components.image.MCImage
import dev.normansanchez.mc_designsystem.components.list.MCRankedItem
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.utilities.DarkPreview

/**
 * Home tab: the entry point of the multiverse archive.
 *
 * The background image stays fixed behind a black gradient while the header, the recommended
 * movies carousel, the watch order comic banner and the most visited comics scroll over it.
 * The carousel runs edge to edge; every other section keeps the horizontal content padding.
 *
 * @param uiState Background, texts and sections to render.
 * @param contentPadding Space kept clear around the content, including the floating bottom bar.
 */
@Composable
fun HomeScreen(
    uiState: HomeContract.State,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(MCSpacing.large)
) {
    val layoutDirection = LocalLayoutDirection.current
    val horizontalPadding = PaddingValues(
        start = contentPadding.calculateStartPadding(layoutDirection),
        end = contentPadding.calculateEndPadding(layoutDirection)
    )
    Box(modifier = modifier.fillMaxSize()) {
        MCImage(
            model = uiState.background,
            modifier = Modifier.matchParentSize()
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(
                    top = contentPadding.calculateTopPadding(),
                    bottom = contentPadding.calculateBottomPadding()
                ),
            verticalArrangement = Arrangement.spacedBy(MCSpacing.extraLarge)
        ) {
            HomeHeader(uiState = uiState, modifier = Modifier.padding(horizontalPadding))
            RecommendedMovies(uiState = uiState, horizontalPadding = horizontalPadding)
            MCComicBanner(
                model = uiState.timelineBanner,
                modifier = Modifier.padding(horizontalPadding)
            )
            MostVisitedComics(uiState = uiState, modifier = Modifier.padding(horizontalPadding))
        }
    }
}

@Composable
private fun HomeHeader(
    uiState: HomeContract.State,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(MCSpacing.small)
    ) {
        MCText(model = uiState.eyebrow)
        MCText(model = uiState.title)
        MCText(model = uiState.subtitle)
    }
}

/**
 * Section header plus the carousel, which bleeds to the screen edges and starts its first
 * card at [horizontalPadding].
 */
@Composable
private fun RecommendedMovies(
    uiState: HomeContract.State,
    horizontalPadding: PaddingValues
) {
    var selectedId by rememberSaveable { mutableStateOf<String?>(null) }
    var source by remember { mutableStateOf<Rect?>(null) }
    val movies = uiState.recommendedMovies
    val selectedIndex = movies.indexOfFirst { it.movie.url == selectedId }
    Column(verticalArrangement = Arrangement.spacedBy(MCSpacing.medium)) {
        MCText(
            model = uiState.recommendedMoviesTitle,
            modifier = Modifier.padding(horizontalPadding)
        )
        MCCarousel(
            items = remember(movies) { movies.map { it.card } },
            contentPadding = horizontalPadding,
            liftedIndex = selectedIndex,
            onItemClick = { index, bounds ->
                source = bounds
                selectedId = movies[index].movie.url
            }
        )
    }
    movies.getOrNull(selectedIndex)?.let { recommendation ->
        HomeMovieDialog(recommendation, source, onDismiss = { selectedId = null })
    }
}

@Composable
private fun MostVisitedComics(
    uiState: HomeContract.State,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(MCSpacing.small)
    ) {
        MCText(model = uiState.mostVisitedComicsTitle)
        uiState.mostVisitedComics.forEach { comic ->
            MCRankedItem(model = comic)
        }
    }
}

/**
 * Builds the same initial state the view model uses, with strings read from the preview's resources.
 */
@Composable
private fun rememberPreviewState(): HomeContract.State {
    val context = LocalContext.current
    return remember(context) { HomeProvider.getInitialState(AndroidLocalizable(context)) }
}

@Composable
fun HomeScreenPreview() {
    HomeScreen(uiState = rememberPreviewState())
}

@DarkPreview
@Composable
fun HomeScreenPreviewDark() {
    HomeScreen(uiState = rememberPreviewState())
}
