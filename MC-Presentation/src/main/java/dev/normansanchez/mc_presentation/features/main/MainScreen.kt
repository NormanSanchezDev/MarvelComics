package dev.normansanchez.mc_presentation.features.main

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import dev.normansanchez.mc_core.localizable.AndroidLocalizable
import dev.normansanchez.mc_designsystem.components.navigation.LocalMCNavigationBarClearance
import dev.normansanchez.mc_designsystem.components.navigation.MCNavigationScaffold
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.utilities.DarkPreview
import dev.normansanchez.mc_presentation.features.characters.CharactersRoute
import dev.normansanchez.mc_presentation.features.home.HomeRoute
import dev.normansanchez.mc_presentation.features.more.MoreRoute
import dev.normansanchez.mc_presentation.features.movies.MoviesRoute
import dev.normansanchez.mc_presentation.features.series.SeriesRoute

/**
 * Main shell: the selected tab's content above the floating bottom bar.
 *
 * @param uiState Tabs, selection and tab content to render.
 * @param onEvent Receives the user's tab selections.
 */
@Composable
fun MainScreen(
    uiState: MainContract.State,
    onEvent: (MainContract.Event) -> Unit,
    onNavigateToCharacterDetail: (Int) -> Unit = {},
    modifier: Modifier = Modifier
) {
    MCNavigationScaffold(
        modifier = modifier,
        items = uiState.tabs,
        selectedId = uiState.selected.ordinal,
        onSelect = { id -> onEvent(MainContract.Event.OnTabSelected(id)) },
    ) { safeArea ->
        AnimatedContent(targetState = uiState.selected, label = "MainTabContent") { tab ->
            MainTabContent(tab = tab, safeArea = safeArea, onNavigateToCharacterDetail = onNavigateToCharacterDetail)
        }
    }
}

/**
 * Feature screen of [tab], drawn edge to edge.
 *
 * Only the content stays inside the safe area: [safeArea] from the scaffold, the floating
 * bottom bar clearance and the screen margins all go into the screen's content padding.
 */
@Composable
private fun MainTabContent(
    tab: MainTab,
    safeArea: PaddingValues,
    onNavigateToCharacterDetail: (Int) -> Unit
) {
    val layoutDirection = LocalLayoutDirection.current
    val contentPadding = PaddingValues(
        start = safeArea.calculateStartPadding(layoutDirection) + MCSpacing.large,
        top = safeArea.calculateTopPadding() + MCSpacing.large,
        end = safeArea.calculateEndPadding(layoutDirection) + MCSpacing.large,
        bottom = safeArea.calculateBottomPadding() + LocalMCNavigationBarClearance.current + MCSpacing.large
    )
    when (tab) {
        MainTab.HOME -> HomeRoute(contentPadding = contentPadding)
        MainTab.CHARACTERS -> CharactersRoute(contentPadding = contentPadding, onNavigateToCharacterDetail = onNavigateToCharacterDetail)
        MainTab.MOVIES -> MoviesRoute(contentPadding = contentPadding)
        MainTab.SERIES -> SeriesRoute(contentPadding = contentPadding)
        MainTab.MORE -> MoreRoute(contentPadding = contentPadding)
    }
}

/**
 * Interactive shell built with the same provider the view model uses.
 */
@Composable
private fun MainScreenSample() {
    val context = LocalContext.current
    var uiState by remember(context) {
        mutableStateOf(MainProvider.getInitialState(localizable = AndroidLocalizable(context)))
    }
    MainScreen(
        uiState = uiState,
        onEvent = { event ->
            when (event) {
                is MainContract.Event.OnTabSelected ->
                    uiState = uiState.copy(selected = MainTab.fromId(event.id))
            }
        }
    )
}

@Composable
fun MainScreenPreview() = MainScreenSample()

@DarkPreview
@Composable
fun MainScreenPreviewDark() = MainScreenSample()
