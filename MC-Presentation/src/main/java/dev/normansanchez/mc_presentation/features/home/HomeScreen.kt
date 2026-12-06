package dev.normansanchez.mc_presentation.features.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import dev.normansanchez.mc_core.localizable.AndroidLocalizable
import dev.normansanchez.mc_designsystem.components.image.MCImage
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.utilities.DarkPreview
import dev.normansanchez.mc_designsystem.utilities.LightPreview

/**
 * Home tab: the entry point of the multiverse archive.
 *
 * The background image fills the screen behind a black gradient, and the texts sit on top of it.
 *
 * @param uiState Background and texts to render.
 * @param contentPadding Space kept clear around the content, including the floating bottom bar.
 */
@Composable
fun HomeScreen(
    uiState: HomeContract.State,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(MCSpacing.large)
) {
    Box(modifier = modifier.fillMaxSize()) {
        MCImage(
            model = uiState.background,
            modifier = Modifier.matchParentSize()
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding),
            verticalArrangement = Arrangement.spacedBy(MCSpacing.small)
        ) {
            MCText(model = uiState.eyebrow)
            MCText(model = uiState.title)
            MCText(model = uiState.subtitle)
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

@LightPreview
@Composable
fun HomeScreenPreview() {
    HomeScreen(uiState = rememberPreviewState())
}

@DarkPreview
@Composable
fun HomeScreenPreviewDark() {
    HomeScreen(uiState = rememberPreviewState())
}
