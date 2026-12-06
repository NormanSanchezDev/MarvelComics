package dev.normansanchez.mc_designsystem.components.image

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import dev.normansanchez.mc_designsystem.utilities.DarkPreview

/**
 * Everything [MCRemoteImage] renders.
 *
 * @property url Address of the image; `null` shows only the placeholder.
 * @property contentDescription Text read by accessibility services; `null` for decorative images.
 * @property scrim Layer drawn in front of the image and its placeholder.
 * @property isRounded Whether the corners use the large theme shape; `false` for edge to edge images.
 */
data class MCRemoteImageModel(
    val url: String?,
    val contentDescription: String? = null,
    val scrim: MCImageScrim = MCImageScrim.NONE,
    val isRounded: Boolean = true
)

/**
 * Image loaded from the network, cropped from the top, over a placeholder that stays visible
 * while it loads or when it fails.
 *
 * @param model Address and description of the image.
 */
@Composable
fun MCRemoteImage(
    model: MCRemoteImageModel,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(if (model.isRounded) MaterialTheme.shapes.large else RectangleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .scrim(model.scrim, MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Outlined.Person,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
        AsyncImage(
            model = model.url,
            contentDescription = model.contentDescription,
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop,
            alignment = Alignment.TopCenter
        )
    }
}

@Composable
fun MCRemoteImagePreview() = MCRemoteImage(
    model = MCRemoteImageModel(url = null),
    modifier = Modifier.size(120.dp)
)

@DarkPreview
@Composable
fun MCRemoteImagePreviewDark() = MCRemoteImage(
    model = MCRemoteImageModel(url = null),
    modifier = Modifier.size(120.dp)
)
