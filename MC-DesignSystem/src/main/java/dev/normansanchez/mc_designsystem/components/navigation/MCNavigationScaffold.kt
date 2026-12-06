package dev.normansanchez.mc_designsystem.components.navigation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FloatingToolbarDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import dev.normansanchez.mc_designsystem.animation.MCMotion
import dev.normansanchez.mc_designsystem.foundations.MCSpacing

/**
 * One destination of [MCNavigationBar].
 *
 * @property id Stable identifier passed back through `onSelect`.
 * @property label Tooltip text and content description.
 * @property icon Icon shown while the destination is not selected.
 * @property selectedIcon Icon shown while the destination is selected.
 */
@Immutable
data class MCNavigationItem(
    val id: Int,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector = icon
)

/**
 * Floating action button docked next to [MCNavigationBar].
 *
 * @property label Tooltip text and content description.
 * @property icon Icon of the button.
 */
@Immutable
data class MCNavigationFab(
    val label: String,
    val icon: ImageVector
)

/**
 * Vertical space the floating bottom bar covers, measured from the bottom of the safe area.
 *
 * Scrollable content inside [MCNavigationScaffold] adds it as bottom padding so its last item
 * is not hidden behind the bar.
 */
val LocalMCNavigationBarClearance = compositionLocalOf { 0.dp }

private const val BAR_SCALE = 0.92f

/**
 * Screen scaffold with a floating bottom bar that swaps between three states: the
 * navigation toolbar, a search bar when [searchBar] is set, or nothing while the keyboard
 * is open. Each swap fades and scales with the theme motion scheme.
 *
 * @param items Destinations, three to five, with unique ids.
 * @param selectedId Id of the selected destination.
 * @param onSelect Called with the id of the tapped destination.
 * @param fab Optional action next to the toolbar.
 * @param onFabClick Called when [fab] is tapped.
 * @param searchBar When set, replaces the toolbar.
 * @param content Screen content; read [LocalMCNavigationBarClearance] to pad scrollables.
 */
@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MCNavigationScaffold(
    modifier: Modifier = Modifier,
    items: List<MCNavigationItem>,
    selectedId: Int,
    onSelect: (Int) -> Unit,
    fab: MCNavigationFab? = null,
    onFabClick: () -> Unit = {},
    searchBar: (@Composable () -> Unit)? = null,
    content: @Composable (PaddingValues) -> Unit
) {
    require(items.size in 3..5) { "Navigation requires three to five destinations" }
    require(items.map { it.id }.distinct().size == items.size) { "Destination ids must be unique" }
    val density = LocalDensity.current
    val enterEffects = MCMotion.effects<Float>()
    val enterSpatial = MCMotion.spatial<Float>()
    val exitEffects = MCMotion.fastEffects<Float>()
    val exitSpatial = MCMotion.fastSpatial<Float>()
    var barHeight by remember { mutableStateOf(MCNavigationBarDefaults.Height) }
    val keyboardVisible = WindowInsets.isImeVisible
    val bottomBar = when {
        searchBar != null -> BottomBar.SEARCH
        keyboardVisible -> BottomBar.HIDDEN
        else -> BottomBar.NAVIGATION
    }

    Scaffold(
        modifier = modifier,
        contentWindowInsets = WindowInsets.systemBars,
    ) { padding ->
        Box(Modifier.fillMaxSize()) {
            AnimatedContent(
                targetState = bottomBar,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .imePadding()
                    .offset(y = -FloatingToolbarDefaults.ScreenOffset)
                    .onSizeChanged { barHeight = with(density) { it.height.toDp() } }
                    .zIndex(1f),
                transitionSpec = {
                    (fadeIn(enterEffects) + scaleIn(enterSpatial, initialScale = BAR_SCALE))
                        .togetherWith(fadeOut(exitEffects) + scaleOut(exitSpatial, targetScale = BAR_SCALE))
                },
                label = "MCNavigationBar",
            ) { shown ->
                when (shown) {
                    BottomBar.SEARCH -> if (searchBar != null) {
                        Box(Modifier.fillMaxWidth().padding(horizontal = MCSpacing.medium)) { searchBar() }
                    }
                    BottomBar.NAVIGATION -> Box(modifier = Modifier.padding(horizontal = MCSpacing.small)) {
                        MCNavigationBar(
                            items = items,
                            selectedId = selectedId,
                            onSelect = onSelect,
                            fab = fab,
                            onFabClick = onFabClick,
                        )
                    }
                    BottomBar.HIDDEN -> Unit
                }
            }
            CompositionLocalProvider(
                LocalMCNavigationBarClearance provides barHeight + FloatingToolbarDefaults.ScreenOffset,
            ) {
                content(padding)
            }
        }
    }
}

private enum class BottomBar { SEARCH, NAVIGATION, HIDDEN }
