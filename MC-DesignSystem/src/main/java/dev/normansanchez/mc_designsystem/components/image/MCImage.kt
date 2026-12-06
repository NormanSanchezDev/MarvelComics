package dev.normansanchez.mc_designsystem.components.image

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import dev.normansanchez.mc_designsystem.R
import dev.normansanchez.mc_designsystem.utilities.DarkPreview
import dev.normansanchez.mc_designsystem.utilities.LightPreview

/**
 * Darkening layer drawn on top of an [MCImage] so text placed over it stays readable.
 */
enum class MCImageScrim {
    /**
     * The image is drawn as is.
     */
    NONE,

    /**
     * Black gradient: dim at the top, lighter in the middle and fully black at the bottom.
     */
    VERTICAL
}

/**
 * Everything [MCImage] renders.
 *
 * @property image Drawable resource to show.
 * @property contentDescription Text read by accessibility services; `null` for decorative images.
 * @property contentScale How the image fills its bounds.
 * @property scrim Layer drawn in front of the image.
 */
data class MCImageModel(
    @param:DrawableRes val image: Int,
    val contentDescription: String? = null,
    val contentScale: ContentScale = ContentScale.Crop,
    val scrim: MCImageScrim = MCImageScrim.NONE
)

/**
 * Design system image, optionally covered by a [MCImageScrim].
 *
 * @param model Image, scale and scrim to render.
 */
@Composable
fun MCImage(
    model: MCImageModel,
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(id = model.image),
        contentDescription = model.contentDescription,
        modifier = modifier.scrim(model.scrim),
        contentScale = model.contentScale
    )
}

private val verticalScrimBrush = Brush.verticalGradient(
    0f to Color.Black.copy(alpha = 0.7f),
    0.45f to Color.Black.copy(alpha = 0.35f),
    1f to Color.Black
)

private fun Modifier.scrim(scrim: MCImageScrim): Modifier = when (scrim) {
    MCImageScrim.NONE -> this
    MCImageScrim.VERTICAL -> drawWithContent {
        drawContent()
        drawRect(brush = verticalScrimBrush)
    }
}

@LightPreview
@Composable
fun MCImagePreview() = MCImage(
    model = MCImageModel(image = R.drawable.ironman)
)

@DarkPreview
@Composable
fun MCImageScrimPreview() = MCImage(
    model = MCImageModel(image = R.drawable.ironman, scrim = MCImageScrim.VERTICAL)
)
