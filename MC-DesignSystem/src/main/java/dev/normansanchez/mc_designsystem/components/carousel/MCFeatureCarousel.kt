package dev.normansanchez.mc_designsystem.components.carousel

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.normansanchez.mc_designsystem.animation.MCMotion
import dev.normansanchez.mc_designsystem.R
import dev.normansanchez.mc_designsystem.components.button.MCIconButton
import dev.normansanchez.mc_designsystem.components.button.MCIconButtonModel
import dev.normansanchez.mc_designsystem.components.button.MCIconButtonType
import dev.normansanchez.mc_designsystem.components.image.MCImage
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.image.MCImageScrim
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.utilities.DarkPreview
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

/**
 * One slide of an [MCFeatureCarousel].
 *
 * Keep the texts' color as default: the carousel draws them in white over the artwork.
 *
 * @property backdrop Artwork that fills the screen while the slide is selected.
 * @property thumbnail Small artwork shown in the rail at the bottom.
 * @property title Headline drawn over the backdrop.
 * @property detail Short line under [title], such as the runtime.
 * @property play Main call to action of the slide.
 * @property more Label of the link at the bottom of the screen, pointing down to more content.
 */
data class MCFeatureSlideModel(
    val backdrop: MCImageModel,
    val thumbnail: MCImageModel,
    val title: MCTextModel,
    val detail: MCTextModel,
    val play: MCIconButtonModel,
    val more: MCTextModel
)

/**
 * Full screen carousel of featured items, such as films.
 *
 * Each slide fills the screen with its backdrop, title, detail and play button, and the user
 * swipes between them. A rail at the bottom shows every slide's thumbnail over a timeline;
 * tapping a thumbnail jumps to its slide. A bouncing link under the rail invites the user to
 * read more about the selected slide below the carousel.
 *
 * @param slides Slides to show, in order.
 * @param railTitle Header of the thumbnail rail.
 * @param onMoreClick Called when the user taps the link under the rail, for example to scroll
 * down to the selected slide's details.
 * @param pagerState Selected slide; hoist it to show content that follows the selection.
 * @param contentPadding Space kept clear around the texts and the rail; the backdrops still
 * draw edge to edge.
 */
@Composable
fun MCFeatureCarousel(
    slides: List<MCFeatureSlideModel>,
    railTitle: MCTextModel,
    onMoreClick: () -> Unit,
    modifier: Modifier = Modifier,
    pagerState: PagerState = rememberPagerState { slides.size },
    contentPadding: PaddingValues = PaddingValues(MCSpacing.large)
) {
    if (slides.isEmpty()) return
    CompositionLocalProvider(LocalContentColor provides Color.White) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(Color.Black)
        ) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { page ->
                FeatureSlide(
                    slide = slides[page],
                    selected = page == pagerState.settledPage,
                    pageOffset = pagerState.offsetOf(page),
                    contentPadding = contentPadding
                )
            }
            FeatureRail(
                slides = slides,
                title = railTitle,
                pagerState = pagerState,
                contentPadding = contentPadding,
                onMoreClick = onMoreClick,
                modifier = Modifier.align(Alignment.BottomStart)
            )
        }
    }
}

/**
 * Backdrop and texts of one slide.
 *
 * The backdrop moves at half the swipe speed and the texts fade out as the slide leaves.
 */
@Composable
private fun FeatureSlide(
    slide: MCFeatureSlideModel,
    selected: Boolean,
    pageOffset: Float,
    contentPadding: PaddingValues
) {
    val entrance = remember { Animatable(1f) }
    LaunchedEffect(selected) {
        if (selected) entrance.animateTo(0f, MCMotion.timed(CAPTION_DURATION_MILLIS))
        else entrance.snapTo(1f)
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .clipToBounds()
    ) {
        MCImage(
            model = slide.backdrop,
            modifier = Modifier
                .matchParentSize()
                .graphicsLayer { translationX = pageOffset * size.width * PARALLAX_FACTOR }
        )
        Column(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .fillMaxWidth()
                .graphicsLayer { translationX = entrance.value * size.width }
                .padding(contentPadding)
                .padding(bottom = RAIL_CLEARANCE)
                .graphicsLayer { alpha = 1f - (pageOffset.absoluteValue * TEXT_FADE_SPEED).coerceIn(0f, 1f) },
            verticalArrangement = Arrangement.spacedBy(MCSpacing.small)
        ) {
            MCText(model = slide.title)
            MCText(model = slide.detail)
            Box(
                modifier = Modifier
                    .padding(vertical = MCSpacing.small)
                    .size(width = ACCENT_WIDTH, height = ACCENT_HEIGHT)
                    .background(LocalContentColor.current)
            )
            PulsingPlayButton(slide.play)
        }
    }
}

@Composable
private fun PulsingPlayButton(model: MCIconButtonModel) {
    val scale by rememberInfiniteTransition(label = "PlayPulse").animateFloat(
        initialValue = 1f,
        targetValue = 1.045f,
        animationSpec = infiniteRepeatable(MCMotion.timed(1800), RepeatMode.Reverse),
        label = "PlayScale"
    )
    MCIconButton(
        model = model,
        modifier = Modifier.size(PLAY_SIZE).graphicsLayer {
            scaleX = scale
            scaleY = scale
        }
    )
}

/**
 * Thumbnails over a timeline, plus the link to the selected slide.
 */
@Composable
private fun FeatureRail(
    slides: List<MCFeatureSlideModel>,
    title: MCTextModel,
    pagerState: PagerState,
    contentPadding: PaddingValues,
    onMoreClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val layoutDirection = LocalLayoutDirection.current
    val start = contentPadding.calculateStartPadding(layoutDirection)
    val end = contentPadding.calculateEndPadding(layoutDirection)
    val railState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val selected = pagerState.currentPage

    // One clock for the whole rail keeps the sequence intact as LazyRow recycles items.
    val elapsed = remember(slides.size) { Animatable(0f) }
    LaunchedEffect(elapsed) {
        val duration = LINE_REVEAL_MILLIS + (slides.size - 1) * ITEM_STAGGER_MILLIS + ITEM_REVEAL_MILLIS
        elapsed.animateTo(duration.toFloat(), tween(duration, easing = LinearEasing))
    }

    LaunchedEffect(selected) {
        railState.animateScrollToItem((selected - 1).coerceAtLeast(0))
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = contentPadding.calculateBottomPadding()),
        verticalArrangement = Arrangement.spacedBy(MCSpacing.small)
    ) {
        MCText(model = title, modifier = Modifier.padding(start = start, end = end))
        LazyRow(
            state = railState,
            contentPadding = PaddingValues(start = start, end = end),
            horizontalArrangement = Arrangement.spacedBy(RAIL_SPACING)
        ) {
            itemsIndexed(slides) { index, slide ->
                RailItem(
                    thumbnail = slide.thumbnail,
                    lineAlpha = { (elapsed.value / LINE_REVEAL_MILLIS).coerceIn(0f, 1f) },
                    reveal = {
                        val startMillis = LINE_REVEAL_MILLIS + index * ITEM_STAGGER_MILLIS
                        ((elapsed.value - startMillis) / ITEM_REVEAL_MILLIS).coerceIn(0f, 1f)
                    },
                    isSelected = index == selected,
                    onClick = { scope.launch { pagerState.animateScrollToPage(index, animationSpec = MCMotion.timed(450)) } }
                )
            }
        }
        AnimatedContent(
            targetState = selected,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            modifier = Modifier.align(Alignment.CenterHorizontally),
            label = "FeatureCarouselMore"
        ) { page ->
            MoreLink(text = slides[page].more, onClick = onMoreClick)
        }
    }
}

/**
 * Thumbnail with its timeline dot; the line drawn behind the dot joins it to its neighbours.
 */
@Composable
private fun RailItem(
    thumbnail: MCImageModel,
    lineAlpha: () -> Float,
    reveal: () -> Float,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val alpha by animateFloatAsState(if (isSelected) 1f else UNSELECTED_ALPHA, label = "RailItemAlpha")
    val dotSize by animateDpAsState(if (isSelected) SELECTED_DOT_SIZE else DOT_SIZE, label = "RailItemDot")
    val lineColor = LocalContentColor.current.copy(alpha = LINE_ALPHA)
    val dotColor = if (isSelected) MaterialTheme.colorScheme.primary else LocalContentColor.current
    Column(
        modifier = Modifier.clickable(role = Role.Tab, onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(MCSpacing.small)
    ) {
        MCImage(
            model = thumbnail,
            modifier = Modifier
                .size(width = THUMBNAIL_WIDTH, height = THUMBNAIL_HEIGHT)
                .graphicsLayer {
                    val progress = reveal()
                    this.alpha = alpha * progress
                    translationY = (1f - progress) * MCSpacing.small.toPx()
                }
                .clip(MaterialTheme.shapes.small)
                .then(
                    if (isSelected) Modifier.border(SELECTED_BORDER, Color.White, MaterialTheme.shapes.small)
                    else Modifier
                )
        )
        Box(
            modifier = Modifier
                .width(THUMBNAIL_WIDTH)
                .height(SELECTED_DOT_SIZE)
                .drawBehind {
                    val extension = RAIL_SPACING.toPx() / 2
                    drawLine(
                        color = lineColor,
                        alpha = lineAlpha(),
                        start = Offset(-extension, center.y),
                        end = Offset(size.width + extension, center.y),
                        strokeWidth = LINE_WIDTH.toPx()
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(dotSize)
                    .graphicsLayer {
                        val progress = reveal()
                        scaleX = progress
                        scaleY = progress
                    }
                    .background(dotColor, CircleShape)
            )
        }
    }
}

/**
 * Label over a chevron that bounces, hinting that there is more content below.
 */
@Composable
private fun MoreLink(
    text: MCTextModel,
    onClick: () -> Unit
) {
    val bounce by rememberInfiniteTransition(label = "MoreLinkBounce").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(BOUNCE_DURATION_MILLIS),
            repeatMode = RepeatMode.Reverse
        ),
        label = "MoreLinkOffset"
    )
    Column(
        modifier = Modifier
            .clip(MaterialTheme.shapes.small)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = MCSpacing.medium, vertical = MCSpacing.extraSmall),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        MCText(model = text)
        Icon(
            imageVector = Icons.Outlined.KeyboardArrowDown,
            contentDescription = null,
            modifier = Modifier.graphicsLayer { translationY = bounce * BOUNCE_HEIGHT.toPx() }
        )
    }
}

/**
 * Signed distance, in pages, between [page] and the page the user is looking at.
 */
private fun PagerState.offsetOf(page: Int): Float = (currentPage - page) + currentPageOffsetFraction

private const val CAPTION_DURATION_MILLIS = 560
private const val LINE_REVEAL_MILLIS = 285
private const val ITEM_STAGGER_MILLIS = 125
private const val ITEM_REVEAL_MILLIS = 310
private const val PARALLAX_FACTOR = 0.5f
private const val TEXT_FADE_SPEED = 2f
private const val UNSELECTED_ALPHA = 0.6f
private const val LINE_ALPHA = 0.5f
private const val BOUNCE_DURATION_MILLIS = 900
private val BOUNCE_HEIGHT: Dp = 4.dp
private val RAIL_CLEARANCE: Dp = 240.dp
private val RAIL_SPACING: Dp = MCSpacing.medium
private val THUMBNAIL_WIDTH: Dp = 72.dp
private val THUMBNAIL_HEIGHT: Dp = 104.dp
private val SELECTED_BORDER: Dp = 2.dp
private val DOT_SIZE: Dp = 6.dp
private val SELECTED_DOT_SIZE: Dp = 10.dp
private val LINE_WIDTH: Dp = 1.dp
private val ACCENT_WIDTH: Dp = 24.dp
private val ACCENT_HEIGHT: Dp = 2.dp
private val PLAY_SIZE: Dp = 56.dp

@Composable
private fun MCFeatureCarouselSample() {
    val slides = List(5) { index ->
        MCFeatureSlideModel(
            backdrop = MCImageModel(image = R.drawable.ironman, scrim = MCImageScrim.VERTICAL),
            thumbnail = MCImageModel(image = R.drawable.ironman),
            title = MCTextModel(text = "IRON MAN ${index + 1}", type = MCTextType.DISPLAY_SMALL, isBold = true),
            detail = MCTextModel(text = "126 min", type = MCTextType.LABEL_LARGE),
            play = MCIconButtonModel(
                icon = Icons.Outlined.PlayArrow,
                contentDescription = "Watch",
                onClick = {},
                type = MCIconButtonType.OUTLINED
            ),
            more = MCTextModel(text = "MORE ABOUT IRON MAN", type = MCTextType.LABEL_MEDIUM)
        )
    }
    MCFeatureCarousel(
        slides = slides,
        railTitle = MCTextModel(text = "Marvel Cinematic Universe", type = MCTextType.TITLE_SMALL, isBold = true),
        onMoreClick = {}
    )
}

@Composable
fun MCFeatureCarouselPreview() = MCFeatureCarouselSample()

@DarkPreview
@Composable
fun MCFeatureCarouselPreviewDark() = MCFeatureCarouselSample()
