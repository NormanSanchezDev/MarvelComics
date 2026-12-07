package dev.normansanchez.mc_designsystem.animation

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.InfiniteRepeatableSpec
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.TweenSpec
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable

@OptIn(ExperimentalMaterial3Api::class)
object MCMotion {
    @Composable
    @ReadOnlyComposable
    fun <T> spatial(): FiniteAnimationSpec<T> = MaterialTheme.motionScheme.defaultSpatialSpec()

    /**
     * Quick spring for small spatial changes such as a press or a chip.
     */
    @Composable
    @ReadOnlyComposable
    fun <T> fastSpatial(): FiniteAnimationSpec<T> = MaterialTheme.motionScheme.fastSpatialSpec()

    /**
     * Slow spring for large spatial changes such as a sheet or a hero.
     */
    @Composable
    @ReadOnlyComposable
    fun <T> slowSpatial(): FiniteAnimationSpec<T> = MaterialTheme.motionScheme.slowSpatialSpec()

    /**
     * Default spec for color and alpha changes.
     */
    @Composable
    @ReadOnlyComposable
    fun <T> effects(): FiniteAnimationSpec<T> = MaterialTheme.motionScheme.defaultEffectsSpec()

    /**
     * Quick spec for small color and alpha changes.
     */
    @Composable
    @ReadOnlyComposable
    fun <T> fastEffects(): FiniteAnimationSpec<T> = MaterialTheme.motionScheme.fastEffectsSpec()

    /**
     * Slow spec for large color and alpha changes.
     */
    @Composable
    @ReadOnlyComposable
    fun <T> slowEffects(): FiniteAnimationSpec<T> = MaterialTheme.motionScheme.slowEffectsSpec()

    /**
     * Linear animation that restarts forever, for ambient motion such as a shimmer or a slow
     * rotation. It has no spring: its length is part of the illustration, not of the theme.
     *
     * @param durationMillis Length of one cycle.
     */
    fun <T> loop(durationMillis: Int): InfiniteRepeatableSpec<T> = infiniteRepeatable(
        animation = tween(durationMillis = durationMillis, easing = LinearEasing),
        repeatMode = RepeatMode.Restart,
    )

    /**
     * Eased animation of a given length, for sequences that choreograph their own timing, such as
     * icons that fade in and out at random moments.
     *
     * @param durationMillis Length of the animation.
     */
    fun <T> timed(durationMillis: Int): TweenSpec<T> = tween(
        durationMillis = durationMillis,
        easing = FastOutSlowInEasing,
    )
}