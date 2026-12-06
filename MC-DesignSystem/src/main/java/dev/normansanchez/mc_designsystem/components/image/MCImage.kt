package dev.normansanchez.mc_designsystem.components.image

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import dev.normansanchez.mc_designsystem.R
import dev.normansanchez.mc_designsystem.utilities.LightPreview


data class MCImageModel(
    @param:DrawableRes val image: Int
)

@Composable
fun MCImage(
    modifier: Modifier = Modifier,
    model: MCImageModel
) {
    Image(
        painter = painterResource(id = model.image),
        contentDescription = null,
        modifier = modifier
    )
}

@LightPreview
@Composable
fun MCImagePreview() = MCImage(
    model = MCImageModel(
        image = R.drawable.ironman
    )
)