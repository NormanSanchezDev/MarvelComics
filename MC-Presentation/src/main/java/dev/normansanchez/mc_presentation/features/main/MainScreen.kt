package dev.normansanchez.mc_presentation.features.main

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import dev.normansanchez.mc_core.localizable.AndroidLocalizable
import dev.normansanchez.mc_designsystem.components.navigation.LocalMCNavigationBarClearance
import dev.normansanchez.mc_designsystem.components.navigation.MCNavigationScaffold
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.utilities.DarkPreview
import dev.normansanchez.mc_designsystem.utilities.LightPreview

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
    modifier: Modifier = Modifier
) {
    MCNavigationScaffold(
        modifier = modifier,
        items = uiState.tabs,
        selectedId = uiState.selected.ordinal,
        onSelect = { id -> onEvent(MainContract.Event.OnTabSelected(id)) },
    ) { padding ->
        AnimatedContent(targetState = uiState.selected, label = "MainTabContent") { tab ->
            MainTabPlaceholder(uiState = uiState, tab = tab, padding = padding)
        }
    }
}

/**
 * Centered headline shown until each tab has its own feature screen.
 */
@Composable
private fun MainTabPlaceholder(
    uiState: MainContract.State,
    tab: MainTab,
    padding: PaddingValues
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(bottom = LocalMCNavigationBarClearance.current)
            .padding(MCSpacing.large),
        contentAlignment = Alignment.Center
    ) {
        uiState.titles[tab]?.let { title -> MCText(model = title) }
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

@LightPreview
@Composable
fun MainScreenPreview() = MainScreenSample()

@DarkPreview
@Composable
fun MainScreenPreviewDark() = MainScreenSample()
