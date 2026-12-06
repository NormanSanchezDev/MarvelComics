package dev.normansanchez.mc_designsystem.components.button

import androidx.compose.foundation.BorderStroke
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import dev.normansanchez.mc_designsystem.foundations.LocalMCExtendedColors
import dev.normansanchez.mc_designsystem.utilities.DarkPreview

/**
 * Display data for [MCIconButton].
 *
 * @property icon Glyph drawn in the button.
 * @property contentDescription Text read by accessibility services.
 * @property onClick Action invoked on tap.
 * @property type Container style of the button.
 */
data class MCIconButtonModel(
    val icon: ImageVector,
    val contentDescription: String,
    val onClick: () -> Unit,
    val type: MCIconButtonType = MCIconButtonType.STANDARD
)

/**
 * Container styles of [MCIconButton].
 */
enum class MCIconButtonType {
    /**
     * Icon only, for buttons drawn over plain surfaces.
     */
    STANDARD,

    /**
     * Icon on a translucent ink circle, for buttons drawn over images.
     */
    FLOATING,

    /**
     * Icon inside a thin ring of the content color, with no fill, for calls to action over artwork.
     */
    OUTLINED
}

/**
 * Design system icon-only button, such as the back arrow of a detail screen.
 */
@Composable
fun MCIconButton(
    model: MCIconButtonModel,
    modifier: Modifier = Modifier
) {
    val extendedColors = LocalMCExtendedColors.current
    when (model.type) {
        MCIconButtonType.STANDARD -> IconButton(onClick = model.onClick, modifier = modifier) {
            Icon(imageVector = model.icon, contentDescription = model.contentDescription)
        }
        MCIconButtonType.FLOATING -> IconButton(
            onClick = model.onClick,
            modifier = modifier,
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = extendedColors.ink.copy(alpha = FLOATING_CONTAINER_ALPHA),
                contentColor = extendedColors.onInk
            )
        ) {
            Icon(imageVector = model.icon, contentDescription = model.contentDescription)
        }
        MCIconButtonType.OUTLINED -> OutlinedIconButton(
            onClick = model.onClick,
            modifier = modifier,
            border = BorderStroke(OUTLINE_WIDTH, LocalContentColor.current)
        ) {
            Icon(imageVector = model.icon, contentDescription = model.contentDescription)
        }
    }
}

private const val FLOATING_CONTAINER_ALPHA = 0.6f
private val OUTLINE_WIDTH = 1.5.dp

@Composable
fun MCIconButtonPreview() = MCIconButton(
    model = MCIconButtonModel(icon = Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = "Back", onClick = {})
)

@DarkPreview
@Composable
fun MCIconButtonPreviewDark() = MCIconButton(
    model = MCIconButtonModel(icon = Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = "Back", onClick = {}, type = MCIconButtonType.FLOATING)
)
