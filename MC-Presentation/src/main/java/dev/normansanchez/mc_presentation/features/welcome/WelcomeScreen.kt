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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.normansanchez.mc_designsystem.R
import dev.normansanchez.mc_designsystem.components.background.MCBackground
import dev.normansanchez.mc_designsystem.components.button.MCButton
import dev.normansanchez.mc_designsystem.components.button.MCButtonModel
import dev.normansanchez.mc_designsystem.components.button.MCButtonType
import dev.normansanchez.mc_designsystem.components.image.MCImage
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.logo.MCLogo
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextColor
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_designsystem.utilities.DarkPreview
import dev.normansanchez.mc_designsystem.utilities.LightPreview

/**
 * Entry screen: brand header on top, hero artwork filling the free space and the
 * welcome copy anchored at the bottom, all inside the safe drawing area.
 */
@Composable
fun WelcomeScreen(
    modifier: Modifier = Modifier,
    onGetStarted: () -> Unit = {}
) {
    MCBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            WelcomeHeader()
            WelcomeHero(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            )
            WelcomeCopy(modifier = Modifier.padding(bottom = 8.dp))
            MCButton(
                modifier = Modifier.fillMaxWidth().padding(top = 20.dp),
                model = MCButtonModel(
                    text = "GET STARTED",
                    type = MCButtonType.PRIMARY,
                    onClick = onGetStarted
                )
            )
        }
    }
}

@Composable
private fun WelcomeHeader(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        MCLogo()
        MCText(
            model = MCTextModel(
                "COMICS & MCU",
                type = MCTextType.LABEL_MEDIUM,
                color = MCTextColor.SECONDARY_TEXT,
                isBold = true
            )
        )
    }
}

/**
 * Hero artwork centered over a faint oversized "MULTIVERSE" watermark.
 */
@Composable
private fun WelcomeHero(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.clipToBounds(),
        contentAlignment = Alignment.Center
    ) {
        MCImage(
            modifier = Modifier
                .fillMaxHeight(HERO_HEIGHT_FRACTION)
                .padding(vertical = 16.dp),
            model = MCImageModel(R.drawable.ironman)
        )
    }
}

@Composable
private fun WelcomeCopy(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        MCText(
            model = MCTextModel(
                "THE INFINITY ARCHIVE",
                type = MCTextType.TITLE_MEDIUM,
                color = MCTextColor.PRIMARY,
                textAlign = TextAlign.Center,
                isBold = true
            )
        )
        Box(contentAlignment = Alignment.Center) {
            MCText(
                modifier = Modifier.graphicsLayer {
                    scaleX = WATERMARK_SCALE
                    scaleY = WATERMARK_SCALE
                    alpha = WATERMARK_ALPHA
                },
                model = MCTextModel(
                    "MULTIVERSE",
                    type = MCTextType.DISPLAY_LARGE,
                    color = MCTextColor.PRIMARY_TEXT,
                    maxLines = 1
                )
            )
            MCText(
                model = MCTextModel(
                    "EXPLORE THE\nMULTIVERSE",
                    type = MCTextType.DISPLAY_LARGE,
                    color = MCTextColor.PRIMARY_TEXT,
                    textAlign = TextAlign.Center
                )
            )
        }
        MCText(
            modifier = Modifier
                .fillMaxWidth(BODY_WIDTH_FRACTION)
                .padding(top = 8.dp),
            model = MCTextModel(
                text = "Experience the complete MCU cinema timeline, dynamic hero palettes, and iconic Marvel Comics issues in one place.",
                type = MCTextType.BODY_MEDIUM,
                color = MCTextColor.SECONDARY_TEXT,
                textAlign = TextAlign.Center
            )
        )
    }
}

private const val WATERMARK_SCALE = 2.8f
private const val WATERMARK_ALPHA = 0.08f
private const val HERO_HEIGHT_FRACTION = 0.95f
private const val BODY_WIDTH_FRACTION = 0.85f

@LightPreview
@Composable
fun WelcomeScreenPreview() {
    WelcomeScreen()
}

@DarkPreview
@Composable
fun WelcomeScreenPreviewDark() {
    WelcomeScreen()
}
