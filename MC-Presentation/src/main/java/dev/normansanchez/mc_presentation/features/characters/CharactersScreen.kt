package dev.normansanchez.mc_presentation.features.characters

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import dev.normansanchez.mc_core.localizable.AndroidLocalizable
import dev.normansanchez.mc_designsystem.animation.MCEntrance
import dev.normansanchez.mc_designsystem.components.button.MCButton
import dev.normansanchez.mc_designsystem.components.card.MCPortraitCard
import dev.normansanchez.mc_designsystem.components.image.MCImage
import dev.normansanchez.mc_designsystem.components.progress.MCLoading
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.textfield.MCSearchField
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.utilities.DarkPreview
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filterNotNull

/**
 * Characters tab: the hero and villain roster with a name filter.
 *
 * @param uiState Models to render.
 * The roster scrolls to the bottom edge, behind the floating bottom bar; the bottom of
 * [contentPadding] goes inside the grid so the last cards can scroll above the bar.
 * Reaching the end of the loaded cards asks for the next page.
 *
 * @param contentPadding Space kept clear around the content, including the floating bottom bar.
 * @param onEvent Receives every user action.
 */
@Composable
fun CharactersScreen(
    uiState: CharactersContract.State,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(MCSpacing.large),
    onEvent: (CharactersContract.Event) -> Unit = {}
) {
    val gridState = rememberLazyGridState()
    val layoutDirection = LocalLayoutDirection.current
    LoadMoreEffect(gridState = gridState, hasMore = uiState.hasMore, onEvent = onEvent)
    Box(modifier = modifier.fillMaxSize()) {
        MCImage(
            model = uiState.background,
            modifier = Modifier.matchParentSize()
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding()
                .padding(
                    start = contentPadding.calculateStartPadding(layoutDirection),
                    top = contentPadding.calculateTopPadding(),
                    end = contentPadding.calculateEndPadding(layoutDirection)
                ),
            verticalArrangement = Arrangement.spacedBy(MCSpacing.small)
        ) {
            MCEntrance {
                Column {
                    MCText(model = uiState.eyebrow)
                    MCText(model = uiState.title)
                    MCText(model = uiState.subtitle)
                }
            }
            MCSearchField(
                model = uiState.search,
                onValueChange = { query ->
                    gridState.requestScrollToItem(0)
                    onEvent(CharactersContract.Event.OnQueryChanged(query))
                }
            )
            uiState.failure?.let { failure ->
                MCText(model = failure.message)
                MCButton(model = failure.retry)
            }
            if (uiState.isLoading) {
                MCLoading(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(bottom = contentPadding.calculateBottomPadding())
                )
            } else {
                MCEntrance(modifier = Modifier.weight(1f)) {
                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(CARD_MIN_WIDTH),
                        modifier = Modifier.fillMaxSize(),
                        state = gridState,
                        contentPadding = PaddingValues(bottom = contentPadding.calculateBottomPadding()),
                        verticalArrangement = Arrangement.spacedBy(MCSpacing.small),
                        horizontalArrangement = Arrangement.spacedBy(MCSpacing.small)
                    ) {
                        uiState.emptyMessage?.let { message ->
                            item(span = { GridItemSpan(maxLineSpan) }) {
                                MCText(model = message)
                            }
                        }
                        items(uiState.characters, key = { it.id }) { character ->
                            MCPortraitCard(
                                model = character.card,
                                onClick = { onEvent(CharactersContract.Event.OnCharacterClicked(character.id)) }
                            )
                        }
                        if (uiState.hasMore) {
                            item(key = LOADING_KEY, span = { GridItemSpan(maxLineSpan) }) {
                                MCLoading()
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Sends [CharactersContract.Event.OnLoadMore] when the last visible card comes within
 * [LOAD_MORE_THRESHOLD] items of the end of the grid, while [hasMore] is true.
 *
 * Asks once per item count, so a page that still leaves the end in view asks for the next one.
 */
@Composable
private fun LoadMoreEffect(
    gridState: LazyGridState,
    hasMore: Boolean,
    onEvent: (CharactersContract.Event) -> Unit
) {
    val currentOnEvent by rememberUpdatedState(onEvent)
    LaunchedEffect(gridState, hasMore) {
        if (!hasMore) return@LaunchedEffect
        snapshotFlow {
            val layoutInfo = gridState.layoutInfo
            val lastVisible = layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: return@snapshotFlow null
            layoutInfo.totalItemsCount.takeIf { lastVisible >= it - LOAD_MORE_THRESHOLD }
        }
            .filterNotNull()
            .distinctUntilChanged()
            .collect { currentOnEvent(CharactersContract.Event.OnLoadMore) }
    }
}

private val CARD_MIN_WIDTH = 140.dp
private const val LOAD_MORE_THRESHOLD = 6
private const val LOADING_KEY = "loading"

/**
 * Builds the same initial state the view model uses, with strings read from the preview's resources.
 */
@Composable
private fun rememberPreviewState(): CharactersContract.State {
    val context = LocalContext.current
    return remember(context) { CharactersProvider.getInitialState(AndroidLocalizable(context)) }
}

@Composable
fun CharactersScreenPreview() {
    CharactersScreen(uiState = rememberPreviewState())
}

@DarkPreview
@Composable
fun CharactersScreenPreviewDark() {
    CharactersScreen(uiState = rememberPreviewState())
}
