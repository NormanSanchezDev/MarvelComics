package dev.normansanchez.mc_presentation.features.home

import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.AbsoluteAlignment
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.lerp
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionOnScreen
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import dev.normansanchez.mc_designsystem.animation.MCMotion
import dev.normansanchez.mc_designsystem.components.button.MCButton
import dev.normansanchez.mc_designsystem.components.button.MCButtonModel
import dev.normansanchez.mc_designsystem.components.button.MCIconButton
import dev.normansanchez.mc_designsystem.components.button.MCIconButtonModel
import dev.normansanchez.mc_designsystem.components.button.MCIconButtonType
import dev.normansanchez.mc_designsystem.components.image.MCImage
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_presentation.R
import kotlin.math.roundToInt

/** Flips the selected card around its vertical axis while expanding from its screen bounds. */
@Composable
internal fun HomeMovieDialog(
    recommendation: HomeContract.Recommendation,
    source: Rect?,
    onDismiss: () -> Unit
) {
    var closing by remember { mutableStateOf(false) }
    val flip = remember { Animatable(if (source == null) 1f else 0f) }
    Dialog(
        onDismissRequest = { closing = true },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        var origin by remember { mutableStateOf<Offset?>(null) }
        LaunchedEffect(origin, closing) {
            if (origin == null) return@LaunchedEffect
            if (closing) {
                if (source != null) flip.animateTo(0f, MCMotion.timed(380))
                onDismiss()
            } else {
                flip.animateTo(1f, MCMotion.timed(680))
            }
        }
        BoxWithConstraints(
            modifier = Modifier.fillMaxSize().onGloballyPositioned { origin = it.positionOnScreen() },
            contentAlignment = AbsoluteAlignment.TopLeft
        ) {
            val windowOrigin = origin ?: return@BoxWithConstraints
            val density = LocalDensity.current
            val width = with(density) { (maxWidth - MCSpacing.medium * 2).coerceAtMost(620.dp).toPx() }
            val height = constraints.maxHeight * 0.90f
            val left = (constraints.maxWidth - width) / 2
            val top = (constraints.maxHeight - height) / 2
            val destination = Rect(left, top, left + width, top + height)
            val progress = flip.value
            val bounds = lerp(source?.translate(-windowOrigin) ?: destination, destination, progress)
            val back = progress >= 0.5f

            CompositionLocalProvider(LocalContentColor provides Color.White) {
                Box(
                    Modifier.absoluteOffset { IntOffset(bounds.left.roundToInt(), bounds.top.roundToInt()) }
                        .size(with(density) { bounds.width.toDp() }, with(density) { bounds.height.toDp() })
                        .graphicsLayer {
                            cameraDistance = size.width * 2f
                            rotationY = 180f * progress - if (back) 180f else 0f
                        }
                        .clip(MaterialTheme.shapes.extraLarge)
                        .background(Color.Black)
                ) {
                    MCImage(recommendation.card.image.copy(contentDescription = null), Modifier.matchParentSize())
                    if (back) {
                        MovieInformation(recommendation)
                        MCIconButton(
                            model = MCIconButtonModel(
                                icon = Icons.Outlined.Close,
                                contentDescription = stringResource(R.string.home_movie_close),
                                type = MCIconButtonType.FLOATING,
                                onClick = { closing = true }
                            ),
                            modifier = Modifier.align(Alignment.TopEnd).padding(MCSpacing.small)
                        )
                    } else {
                        Column(
                            Modifier.align(Alignment.BottomStart).fillMaxWidth()
                                .background(frontShade).padding(MCSpacing.medium)
                        ) {
                            MCText(model = recommendation.card.title)
                            recommendation.card.subtitle?.let { MCText(model = it) }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MovieInformation(recommendation: HomeContract.Recommendation) {
    val movie = recommendation.movie
    val uriHandler = LocalUriHandler.current
    Column(
        modifier = Modifier.fillMaxSize().background(posterShade)
            .padding(start = MCSpacing.large, end = MCSpacing.large, top = 64.dp, bottom = MCSpacing.large)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(MCSpacing.small, Alignment.Bottom)
    ) {
        MCText(model = MCTextModel(movie.title, MCTextType.HEADLINE_LARGE, isBold = true))
        MCText(model = MCTextModel(recommendation.facts, MCTextType.LABEL_LARGE))
        Spacer(Modifier.height(MCSpacing.small))
        MCText(model = MCTextModel(movie.synopsis, MCTextType.BODY_LARGE))
        Spacer(Modifier.height(MCSpacing.small))
        MCText(model = MCTextModel(stringResource(R.string.movies_director), MCTextType.LABEL_MEDIUM))
        MCText(model = MCTextModel(movie.director, MCTextType.TITLE_MEDIUM, isBold = true))
        MCButton(
            modifier = Modifier.fillMaxWidth().padding(top = MCSpacing.small),
            model = MCButtonModel(
                text = stringResource(R.string.home_movie_play_here),
                onClick = { uriHandler.openUri(movie.url) }
            ),
            uppercaseLabel = false
        )
    }
}

private val frontShade = Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.85f)))
private val posterShade = Brush.verticalGradient(
    0f to Color.Black.copy(alpha = 0.32f),
    0.32f to Color.Black.copy(alpha = 0.36f),
    0.60f to Color.Black.copy(alpha = 0.86f),
    1f to Color.Black
)
