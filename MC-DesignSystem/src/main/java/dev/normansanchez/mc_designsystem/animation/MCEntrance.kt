package dev.normansanchez.mc_designsystem.animation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

/**
 * Fades and slides [content] in the first time it enters the composition.
 *
 * The played state survives configuration changes, so the animation does not repeat on rotation.
 */
@Composable
fun MCEntrance(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    var shown by rememberSaveable { mutableStateOf(false) }
    val visible = remember { MutableTransitionState(shown).apply { targetState = true } }
    LaunchedEffect(visible.currentState) {
        if (visible.currentState) shown = true
    }
    AnimatedVisibility(
        visibleState = visible,
        modifier = modifier,
        enter = fadeIn(MCMotion.effects()) +
            slideInVertically(MCMotion.spatial()) { height -> height.coerceAtMost(MAX_OFFSET) / 2 }
    ) {
        content()
    }
}

private const val MAX_OFFSET = 64
