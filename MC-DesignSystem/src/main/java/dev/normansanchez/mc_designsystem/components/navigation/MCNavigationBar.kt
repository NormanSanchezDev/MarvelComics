package dev.normansanchez.mc_designsystem.components.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.LiveTv
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FloatingToolbarDefaults
import androidx.compose.material3.FloatingToolbarScrollBehavior
import androidx.compose.material3.HorizontalFloatingToolbar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import dev.normansanchez.mc_designsystem.components.tooltip.MCTooltip
import dev.normansanchez.mc_designsystem.foundations.MCIconSize
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.theme.MarvelComicsTheme
import dev.normansanchez.mc_designsystem.utilities.DarkPreview
import dev.normansanchez.mc_designsystem.utilities.LightPreview

/**
 * Dimensions of the Material 3 horizontal floating toolbar.
 */
object MCNavigationBarDefaults {
    /**
     * Height of the floating toolbar, as defined by Material 3.
     */
    val Height = 64.dp
}

/**
 * Floating bottom navigation: an ink pill with three to five icon destinations and an
 * optional floating action button beside it.
 *
 * Each destination shows its label in a tooltip and exposes it to screen readers as a tab.
 *
 * @param items Destinations, three to five, with unique [MCNavigationItem.id].
 * @param selectedId Id of the destination shown as selected.
 * @param onSelect Called with the id of the tapped destination.
 * @param fab Optional action rendered next to the toolbar.
 * @param onFabClick Called when [fab] is tapped.
 * @param scrollBehavior Optional behavior that hides the toolbar while content scrolls.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MCNavigationBar(
    modifier: Modifier = Modifier,
    items: List<MCNavigationItem>,
    selectedId: Int,
    onSelect: (Int) -> Unit,
    fab: MCNavigationFab? = null,
    onFabClick: () -> Unit = {},
    scrollBehavior: FloatingToolbarScrollBehavior? = null
) {
    require(items.size in 3..5) { "Navigation requires three to five destinations" }
    require(items.map { it.id }.distinct().size == items.size) { "Destination ids must be unique" }
    val extended = MarvelComicsTheme.extendedColors
    val colors = FloatingToolbarDefaults.standardFloatingToolbarColors(
        toolbarContainerColor = extended.ink,
        toolbarContentColor = extended.onInk,
    )
    val destinations: @Composable RowScope.() -> Unit = {
        items.forEach { item ->
            MCNavigationDestination(
                item = item,
                selected = item.id == selectedId,
                onSelect = onSelect
            )
        }
    }
    if (fab == null) {
        HorizontalFloatingToolbar(
            expanded = true,
            modifier = modifier,
            colors = colors,
            scrollBehavior = scrollBehavior,
            content = destinations,
        )
    } else {
        HorizontalFloatingToolbar(
            expanded = true,
            floatingActionButton = { MCNavigationFabButton(fab = fab, onClick = onFabClick) },
            modifier = modifier,
            colors = colors,
            scrollBehavior = scrollBehavior,
            content = destinations,
        )
    }
}

/**
 * One icon destination; the selected one sits on a secondary container pill.
 */
@Composable
private fun MCNavigationDestination(
    item: MCNavigationItem,
    selected: Boolean,
    onSelect: (Int) -> Unit
) {
    val scheme = MaterialTheme.colorScheme
    MCTooltip(label = item.label) {
        IconToggleButton(
            checked = selected,
            onCheckedChange = { onSelect(item.id) },
            modifier = Modifier.semantics {
                role = Role.Tab
                this.selected = selected
            },
            colors = IconButtonDefaults.iconToggleButtonColors(
                contentColor = MarvelComicsTheme.extendedColors.onInk,
                checkedContainerColor = scheme.secondaryContainer,
                checkedContentColor = scheme.onSecondaryContainer,
            ),
        ) {
            Icon(
                imageVector = if (selected) item.selectedIcon else item.icon,
                contentDescription = item.label,
                modifier = Modifier.size(MCIconSize.Medium),
            )
        }
    }
}

/**
 * Primary-colored floating action button docked next to the toolbar.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun MCNavigationFabButton(
    fab: MCNavigationFab,
    onClick: () -> Unit
) {
    val scheme = MaterialTheme.colorScheme
    MCTooltip(label = fab.label) {
        FloatingToolbarDefaults.StandardFloatingActionButton(
            onClick = onClick,
            containerColor = scheme.primary,
            contentColor = scheme.onPrimary,
        ) {
            Icon(
                imageVector = fab.icon,
                contentDescription = fab.label,
                modifier = Modifier.size(MCIconSize.Medium),
            )
        }
    }
}

private val PreviewItems = listOf(
    MCNavigationItem(id = 0, label = "Home", icon = Icons.Outlined.Home, selectedIcon = Icons.Filled.Home),
    MCNavigationItem(id = 1, label = "Characters", icon = Icons.Outlined.Groups, selectedIcon = Icons.Filled.Groups),
    MCNavigationItem(id = 2, label = "Movies", icon = Icons.Outlined.Movie, selectedIcon = Icons.Filled.Movie),
    MCNavigationItem(id = 3, label = "Series", icon = Icons.Outlined.LiveTv, selectedIcon = Icons.Filled.LiveTv),
    MCNavigationItem(id = 4, label = "More", icon = Icons.Outlined.MoreHoriz, selectedIcon = Icons.Filled.MoreHoriz),
)

/**
 * Interactive bar with the five main destinations of the app.
 */
@Composable
private fun MCNavigationBarSample() {
    var selectedId by remember { mutableIntStateOf(PreviewItems.first().id) }
    Box(modifier = Modifier.padding(MCSpacing.medium)) {
        MCNavigationBar(
            items = PreviewItems,
            selectedId = selectedId,
            onSelect = { selectedId = it },
        )
    }
}

@LightPreview
@Composable
fun MCNavigationBarPreview() = MCNavigationBarSample()

@DarkPreview
@Composable
fun MCNavigationBarPreviewDark() = MCNavigationBarSample()
