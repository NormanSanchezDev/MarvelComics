package dev.normansanchez.mc_designsystem.components.comic

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.keyframes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_designsystem.foundations.ComicGold
import dev.normansanchez.mc_designsystem.foundations.ComicInk
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.foundations.MarvelRed
import dev.normansanchez.mc_designsystem.utilities.DarkPreview

/**
 * Everything [MCComicBanner] renders.
 *
 * @property tag Short shout printed on the tilted red label, such as "PSST!".
 * @property message Question or statement shown inside the speech bubble.
 * @property action Optional call to action under the bubble.
 */
data class MCComicBannerModel(
    val tag: MCTextModel,
    val message: MCTextModel,
    val action: MCTextModel? = null
)

/**
 * Comic book panel: a gold halftone page with a hard ink shadow, a tilted red tag and a
 * speech bubble holding the message.
 *
 * The panel keeps the same comic colors in light and dark themes.
 *
 * @param model Texts to render.
 * @param onClick Called when the panel is tapped; `null` keeps it static.
 */
@Composable
fun MCComicBanner(
    model: MCComicBannerModel,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    val panelShape = MaterialTheme.shapes.extraSmall
    val preview = LocalInspectionMode.current
    var shown by rememberSaveable { mutableStateOf(preview) }
    var inView by remember { mutableStateOf(false) }
    val tag = remember { Animatable(if (shown) 1f else 0f) }
    val bubble = remember { Animatable(if (shown) 1f else 0f) }

    LaunchedEffect(inView) {
        if (!inView || shown) return@LaunchedEffect
        tag.animateTo(1f, keyframes {
            durationMillis = 220
            0f at 75
            1.12f at 140
        })
        bubble.animateTo(1f, keyframes {
            durationMillis = 420
            1.08f at 165
            0.97f at 280
        })
        shown = true
    }

    Box(
        modifier = modifier
            .onGloballyPositioned { coordinates ->
                if (!inView && coordinates.boundsInWindow().height >= coordinates.size.height * 0.25f) {
                    inView = true
                }
            }
            .padding(end = ComicShadowOffset, bottom = ComicShadowOffset)
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .offset(x = ComicShadowOffset, y = ComicShadowOffset)
                .background(color = ComicInk, shape = panelShape)
        )
        CompositionLocalProvider(LocalContentColor provides ComicInk) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(panelShape)
                    .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
                    .background(ComicGold)
                    .halftone(color = ComicInk.copy(alpha = HALFTONE_ALPHA))
                    .border(width = ComicStroke, color = ComicInk, shape = panelShape)
                    .padding(MCSpacing.medium),
                verticalArrangement = Arrangement.spacedBy(MCSpacing.medium)
            ) {
                ComicTag(
                    text = model.tag,
                    modifier = Modifier.graphicsLayer {
                        scaleX = tag.value
                        scaleY = tag.value
                        rotationZ = (1f - tag.value) * -12f
                    }
                )
                SpeechBubble(
                    text = model.message,
                    modifier = Modifier.graphicsLayer {
                        transformOrigin = TransformOrigin(TAIL_START_FRACTION, 1f)
                        scaleX = bubble.value
                        scaleY = bubble.value
                    }
                )
                model.action?.let { action ->
                    MCText(model = action, modifier = Modifier.align(Alignment.End).graphicsLayer { alpha = if (shown) 1f else 0f })
                }
            }
        }
    }
}

/**
 * Tilted red label with white text, like the shout boxes of a comic page.
 */
@Composable
private fun ComicTag(text: MCTextModel, modifier: Modifier) {
    Box(
        modifier = modifier
            .rotate(TAG_ROTATION_DEGREES)
            .background(MarvelRed)
            .border(width = ComicStroke, color = ComicInk)
            .padding(horizontal = MCSpacing.small, vertical = MCSpacing.extraSmall)
    ) {
        CompositionLocalProvider(LocalContentColor provides Color.White) {
            MCText(model = text)
        }
    }
}

/**
 * White speech bubble with an ink outline and a tail pointing down to the left.
 */
@Composable
private fun SpeechBubble(text: MCTextModel, modifier: Modifier) {
    val shape = SpeechBubbleShape(tailHeight = SpeechTailHeight, cornerRadius = SpeechCornerRadius)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(color = Color.White, shape = shape)
            .border(width = ComicStroke, color = ComicInk, shape = shape)
            .padding(
                start = MCSpacing.medium,
                top = MCSpacing.medium,
                end = MCSpacing.medium,
                bottom = MCSpacing.medium + SpeechTailHeight
            )
    ) {
        MCText(model = text)
    }
}

/**
 * Rounded rectangle joined to a triangular tail that hangs from its bottom edge.
 *
 * The tail takes the bottom [tailHeight] of the bounds, so content needs that much extra
 * bottom padding.
 */
private class SpeechBubbleShape(
    private val tailHeight: Dp,
    private val cornerRadius: Dp
) : Shape {

    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val tail = with(density) { tailHeight.toPx() }
        val radius = with(density) { cornerRadius.toPx() }
        val bodyBottom = size.height - tail
        val body = Path().apply {
            addRoundRect(RoundRect(0f, 0f, size.width, bodyBottom, CornerRadius(radius)))
        }
        val tailStart = size.width * TAIL_START_FRACTION
        val pointer = Path().apply {
            moveTo(tailStart, bodyBottom - radius)
            lineTo(tailStart + tail * 1.4f, bodyBottom - radius)
            lineTo(tailStart - tail * 0.5f, size.height)
            close()
        }
        return Outline.Generic(Path.combine(PathOperation.Union, body, pointer))
    }
}

/**
 * Draws a staggered grid of dots behind the content, like the print screen of old comics.
 */
private fun Modifier.halftone(color: Color): Modifier = drawBehind {
    val step = HalftoneStep.toPx()
    val radius = step * HALFTONE_DOT_FRACTION
    var y = 0f
    var row = 0
    while (y < size.height + step) {
        var x = if (row % 2 == 0) 0f else step / 2
        while (x < size.width + step) {
            drawCircle(color = color, radius = radius, center = Offset(x, y))
            x += step
        }
        y += step
        row++
    }
}

private val ComicStroke = 3.dp
private val ComicShadowOffset = 6.dp
private val SpeechTailHeight = 14.dp
private val SpeechCornerRadius = 20.dp
private val HalftoneStep = 10.dp
private const val HALFTONE_ALPHA = 0.14f
private const val HALFTONE_DOT_FRACTION = 0.2f
private const val TAG_ROTATION_DEGREES = -3f
private const val TAIL_START_FRACTION = 0.16f

@Composable
private fun MCComicBannerSample() {
    MCComicBanner(
        model = MCComicBannerModel(
            tag = MCTextModel(text = "PSST, TRUE BELIEVER!", type = MCTextType.LABEL_LARGE, isBold = true),
            message = MCTextModel(
                text = "Want to know how to watch the whole Marvel Universe from the very first movie?",
                type = MCTextType.TITLE_MEDIUM
            ),
            action = MCTextModel(text = "SHOW ME THE ORDER!", type = MCTextType.LABEL_LARGE, isBold = true)
        ),
        modifier = Modifier.padding(MCSpacing.large),
        onClick = {}
    )
}

@Composable
fun MCComicBannerPreview() = MCComicBannerSample()

@DarkPreview
@Composable
fun MCComicBannerPreviewDark() = MCComicBannerSample()
