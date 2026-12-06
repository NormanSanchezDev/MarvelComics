package dev.normansanchez.mc_designsystem.components.background

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.utilities.DarkPreview
import dev.normansanchez.mc_designsystem.utilities.LightPreview

/**
 * Full-screen backdrop: theme background with a soft primary wash at the top and a
 * primary glow around the upper third, both fading to transparent so no hard edges show.
 */
@Composable
fun MCBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val background = MaterialTheme.colorScheme.background
    val glow = MaterialTheme.colorScheme.primary
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(background)
            .drawBehind { drawGlow(glow) },
        content = content
    )
}

/**
 * Paints the top wash and the centered radial glow, sized relative to the canvas.
 */
private fun DrawScope.drawGlow(glow: Color) {
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(glow.copy(alpha = TOP_WASH_ALPHA), Color.Transparent),
            endY = size.height * TOP_WASH_HEIGHT_FRACTION
        )
    )
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(glow.copy(alpha = HERO_GLOW_ALPHA), Color.Transparent),
            center = Offset(size.width / 2f, size.height * HERO_GLOW_CENTER_FRACTION),
            radius = size.width * HERO_GLOW_RADIUS_FRACTION
        )
    )
}

private const val TOP_WASH_ALPHA = 0.28f
private const val TOP_WASH_HEIGHT_FRACTION = 0.45f
private const val HERO_GLOW_ALPHA = 0.22f
private const val HERO_GLOW_CENTER_FRACTION = 0.38f
private const val HERO_GLOW_RADIUS_FRACTION = 0.75f

@LightPreview
@Composable
fun MCBackgroundPreview() = MCBackground {
    MCText(model = MCTextModel("Lorem ipsum"))
}

@DarkPreview
@Composable
fun MCBackgroundPreviewDark() = MCBackground {
    MCText(model = MCTextModel("Lorem ipsum"))
}
