package dev.normansanchez.mc_designsystem.components.tooltip

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.paneTitle
import androidx.compose.ui.semantics.semantics

/**
 * Plain tooltip shown above [content] on long press or hover.
 *
 * Meant for icon-only actions, so the label stays discoverable without taking space.
 *
 * @param label Text of the tooltip; screen readers announce it when it appears.
 * @param content Anchor the tooltip points at.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MCTooltip(
    label: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    TooltipBox(
        positionProvider = TooltipDefaults.rememberTooltipPositionProvider(TooltipAnchorPosition.Above),
        tooltip = {
            PlainTooltip(
                modifier = Modifier.semantics {
                    liveRegion = LiveRegionMode.Assertive
                    paneTitle = label
                }
            ) {
                Text(text = label, style = MaterialTheme.typography.labelMedium)
            }
        },
        state = rememberTooltipState(),
        modifier = modifier,
        content = content
    )
}
