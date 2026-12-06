package dev.normansanchez.mc_presentation.features.welcome

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_core.localizable.AndroidLocalizable
import dev.normansanchez.mc_designsystem.components.background.MCBackground
import dev.normansanchez.mc_designsystem.components.button.MCButton
import dev.normansanchez.mc_designsystem.components.image.MCImage
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.logo.MCLogo
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.utilities.DarkPreview
import dev.normansanchez.mc_designsystem.utilities.LightPreview
import dev.normansanchez.mc_presentation.features.welcome.WelcomeProvider.BODY_WIDTH_FRACTION
import dev.normansanchez.mc_presentation.features.welcome.WelcomeProvider.HERO_HEIGHT_FRACTION
import dev.normansanchez.mc_presentation.features.welcome.WelcomeProvider.WATERMARK_ALPHA
import dev.normansanchez.mc_presentation.features.welcome.WelcomeProvider.WATERMARK_SCALE
import dev.normansanchez.mc_presentation.features.welcome.WelcomeProvider.getInitialState

/**
 * Entry screen: brand header on top, hero artwork filling the free space and the
 * welcome copy anchored at the bottom, all inside the safe drawing area.
 */
@Composable
fun WelcomeScreen(
    modifier: Modifier = Modifier,
    uiState: WelcomeContract.State
) {
    MCBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = MCSpacing.large, vertical = MCSpacing.medium),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            WelcomeHeader(tagline = uiState.tagline)
            WelcomeHero(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                hero = uiState.hero
            )
            WelcomeCopy(
                modifier = Modifier.padding(bottom = MCSpacing.small),
                uiState = uiState
            )
            MCButton(
                modifier = Modifier.fillMaxWidth().padding(top = MCSpacing.large),
                model = uiState.cta
            )
        }
    }
}

@Composable
private fun WelcomeHeader(
    modifier: Modifier = Modifier,
    tagline: MCTextModel
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        MCLogo()
        MCText(model = tagline)
    }
}

/**
 * Hero artwork centered over a faint oversized "MULTIVERSE" watermark.
 */
@Composable
private fun WelcomeHero(
    modifier: Modifier = Modifier,
    hero: MCImageModel
) {
    Box(
        modifier = modifier.clipToBounds(),
        contentAlignment = Alignment.Center
    ) {
        MCImage(
            modifier = Modifier
                .fillMaxHeight(HERO_HEIGHT_FRACTION)
                .padding(vertical = MCSpacing.medium),
            model = hero
        )
    }
}

@Composable
private fun WelcomeCopy(
    modifier: Modifier = Modifier,
    uiState: WelcomeContract.State
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(MCSpacing.small)
    ) {
        MCText(model = uiState.eyebrow)
        Box(contentAlignment = Alignment.Center) {
            MCText(
                modifier = Modifier.graphicsLayer {
                    scaleX = WATERMARK_SCALE
                    scaleY = WATERMARK_SCALE
                    alpha = WATERMARK_ALPHA
                },
                model = uiState.watermark
            )
            MCText(model = uiState.title)
        }
        MCText(
            modifier = Modifier
                .fillMaxWidth(BODY_WIDTH_FRACTION)
                .padding(top = MCSpacing.small),
            model = uiState.body
        )
    }
}

/**
 * Builds the same initial state the view model uses, with strings read from the preview's resources.
 */
@Composable
private fun rememberPreviewState(): WelcomeContract.State {
    val context = LocalContext.current
    return remember(context) {
        getInitialState(
            localizable = AndroidLocalizable(context),
            onGetStartedClicked = {}
        )
    }
}

@LightPreview
@Composable
fun WelcomeScreenPreview() {
    WelcomeScreen(uiState = rememberPreviewState())
}

@DarkPreview
@Composable
fun WelcomeScreenPreviewDark() {
    WelcomeScreen(uiState = rememberPreviewState())
}
