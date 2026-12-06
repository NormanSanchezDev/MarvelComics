package dev.normansanchez.mc_presentation.features.main

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LiveTv
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.ui.graphics.vector.ImageVector
import dev.normansanchez.mc_presentation.R

/**
 * Top-level destinations of the main shell, in bottom bar order.
 *
 * @property label Tooltip text and content description.
 * @property icon Icon while the tab is not selected.
 * @property selectedIcon Icon while the tab is selected.
 */
enum class MainTab(
    @param:StringRes val label: Int,
    val icon: ImageVector,
    val selectedIcon: ImageVector
) {
    HOME(R.string.main_tab_home, Icons.Outlined.Home, Icons.Filled.Home),
    CHARACTERS(R.string.main_tab_characters, Icons.Outlined.Groups, Icons.Filled.Groups),
    MOVIES(R.string.main_tab_movies, Icons.Outlined.Movie, Icons.Filled.Movie),
    SERIES(R.string.main_tab_series, Icons.Outlined.LiveTv, Icons.Filled.LiveTv),
    MORE(R.string.main_tab_more, Icons.Outlined.MoreHoriz, Icons.Filled.MoreHoriz);

    companion object {
        /**
         * Tab whose ordinal is [id], or [HOME] when no tab matches.
         */
        fun fromId(id: Int): MainTab = entries.getOrElse(id) { HOME }
    }
}
