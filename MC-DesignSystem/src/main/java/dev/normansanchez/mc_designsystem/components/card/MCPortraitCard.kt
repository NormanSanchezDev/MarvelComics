package dev.normansanchez.mc_designsystem.components.card

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.normansanchez.mc_designsystem.components.image.MCRemoteImage
import dev.normansanchez.mc_designsystem.components.image.MCRemoteImageModel
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.utilities.DarkPreview

/**
 * Everything [MCPortraitCard] renders.
 *
 * @property image Portrait at the top of the card.
 * @property title Name under the portrait.
 */
data class MCPortraitCardModel(
    val image: MCRemoteImageModel,
    val title: MCTextModel
)

/**
 * Card with a portrait and a name under it, meant for grids of people or characters.
 *
 * @param model Portrait and name to render.
 * @param onClick Called when the card is tapped; `null` keeps it static.
 */
@Composable
fun MCPortraitCard(
    model: MCPortraitCardModel,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    MCCard(
        modifier = modifier.then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
        content = {
            MCRemoteImage(
                model = model.image,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(PORTRAIT_RATIO)
            )
            MCText(
                model = model.title,
                modifier = Modifier.padding(MCSpacing.small)
            )
        }
    )
}

private const val PORTRAIT_RATIO = 0.9f

@Composable
private fun MCPortraitCardSample() {
    MCPortraitCard(
        model = MCPortraitCardModel(
            image = MCRemoteImageModel(url = null),
            title = MCTextModel(text = "Iron Man", type = MCTextType.TITLE_MEDIUM)
        ),
        modifier = Modifier
            .padding(MCSpacing.medium)
            .width(160.dp)
    )
}

@Composable
fun MCPortraitCardPreview() = MCPortraitCardSample()

@DarkPreview
@Composable
fun MCPortraitCardPreviewDark() = MCPortraitCardSample()
