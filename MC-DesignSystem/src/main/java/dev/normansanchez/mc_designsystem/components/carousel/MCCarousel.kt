package dev.normansanchez.mc_designsystem.components.carousel

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.carousel.CarouselItemDrawInfo
import androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.normansanchez.mc_designsystem.R
import dev.normansanchez.mc_designsystem.components.image.MCImage
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.utilities.DarkPreview
import dev.normansanchez.mc_designsystem.utilities.LightPreview

/**
 * One card of an [MCCarousel].
 *
 * @property image Artwork that fills the card.
 * @property title Name drawn over the bottom of the artwork.
 * @property subtitle Optional supporting line under [title].
 */
data class MCCarouselItemModel(
    val image: MCImageModel,
    val title: MCTextModel,
    val subtitle: MCTextModel? = null
)

/**
 * Material 3 multi-browse carousel.
 *
 * Cards at the edges shrink and grow back as they scroll into the large slot. The texts of
 * each card fade out while it shrinks, so small cards only show their artwork.
 *
 * @param items Cards to show, in order.
 * @param contentPadding Space before the first card and after the last one.
 * @param preferredItemWidth Width the large cards try to reach.
 * @param itemHeight Height of every card.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MCCarousel(
    items: List<MCCarouselItemModel>,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(horizontal = MCSpacing.medium),
    preferredItemWidth: Dp = 186.dp,
    itemHeight: Dp = 240.dp
) {
    HorizontalMultiBrowseCarousel(
        state = rememberCarouselState { items.size },
        preferredItemWidth = preferredItemWidth,
        modifier = modifier
            .fillMaxWidth()
            .height(itemHeight),
        itemSpacing = MCSpacing.small,
        contentPadding = contentPadding
    ) { index ->
        val item = items[index]
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(itemHeight)
                .maskClip(MaterialTheme.shapes.extraLarge)
        ) {
            MCImage(model = item.image, modifier = Modifier.matchParentSize())
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(captionScrimBrush)
            )
            CarouselCaption(
                item = item,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .graphicsLayer { alpha = carouselItemDrawInfo.expandedFraction() }
            )
        }
    }
}

/**
 * Title and subtitle of a card, drawn in white over the caption scrim.
 */
@Composable
private fun CarouselCaption(
    item: MCCarouselItemModel,
    modifier: Modifier = Modifier
) {
    CompositionLocalProvider(LocalContentColor provides Color.White) {
        Column(
            modifier = modifier.padding(MCSpacing.medium),
            verticalArrangement = Arrangement.spacedBy(MCSpacing.extraSmall)
        ) {
            MCText(model = item.title)
            item.subtitle?.let { MCText(model = it) }
        }
    }
}

/**
 * How far this card is between its smallest size (`0`) and its full size (`1`).
 */
private fun CarouselItemDrawInfo.expandedFraction(): Float {
    val range = maxSize - minSize
    if (range <= 0f) return 1f
    return ((size - minSize) / range).coerceIn(0f, 1f)
}

private val captionScrimBrush = Brush.verticalGradient(
    0.45f to Color.Transparent,
    1f to Color.Black.copy(alpha = 0.85f)
)

@Composable
private fun MCCarouselSample() {
    val items = List(6) { index ->
        MCCarouselItemModel(
            image = MCImageModel(image = R.drawable.ironman),
            title = MCTextModel(text = "Iron Man ${index + 1}", type = MCTextType.TITLE_MEDIUM, maxLines = 1),
            subtitle = MCTextModel(text = "2008", type = MCTextType.LABEL_MEDIUM)
        )
    }
    MCCarousel(items = items, modifier = Modifier.padding(vertical = MCSpacing.medium))
}

@LightPreview
@Composable
fun MCCarouselPreview() = MCCarouselSample()

@DarkPreview
@Composable
fun MCCarouselPreviewDark() = MCCarouselSample()
