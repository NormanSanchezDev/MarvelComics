package dev.normansanchez.mc_presentation.features.more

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
 * More tab: settings, about and credits.
 *
 * @param uiState Background and texts to render.
 * @param contentPadding Space kept clear around the content, including the floating bottom bar.
 */
@Composable
fun MoreScreen(
    uiState: MoreContract.State,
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
private fun rememberPreviewState(): MoreContract.State {
    val context = LocalContext.current
    return remember(context) { MoreProvider.getInitialState(AndroidLocalizable(context)) }
}

@LightPreview
@Composable
fun MoreScreenPreview() {
    MoreScreen(uiState = rememberPreviewState())
}

@DarkPreview
@Composable
fun MoreScreenPreviewDark() {
    MoreScreen(uiState = rememberPreviewState())
}
