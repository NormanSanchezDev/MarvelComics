package dev.normansanchez.mc_designsystem.components.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.normansanchez.mc_designsystem.R
import dev.normansanchez.mc_designsystem.components.image.MCImage
import dev.normansanchez.mc_designsystem.components.image.MCImageModel
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextColor
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.utilities.DarkPreview
import dev.normansanchez.mc_designsystem.utilities.LightPreview

/**
 * Everything [MCRankedItem] renders.
 *
 * @property rank Position in the ranking, shown as a large number.
 * @property image Cover thumbnail.
 * @property title Name of the entry.
 * @property subtitle Supporting line under [title], such as year and creators.
 * @property meta Short highlighted fact, such as the number of visits.
 */
data class MCRankedItemModel(
    val rank: MCTextModel,
    val image: MCImageModel,
    val title: MCTextModel,
    val subtitle: MCTextModel,
    val meta: MCTextModel
)

/**
 * Row of a top list: rank number, cover thumbnail and texts on a translucent surface, so it
 * stays readable over background images.
 *
 * @param model Rank, cover and texts to render.
 * @param onClick Called when the row is tapped; `null` keeps it static.
 */
@Composable
fun MCRankedItem(
    model: MCRankedItemModel,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface.copy(alpha = SURFACE_ALPHA)
    ) {
        Row(
            modifier = Modifier
                .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
                .padding(MCSpacing.small),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(MCSpacing.medium)
        ) {
            MCText(model = model.rank, modifier = Modifier.width(RankWidth))
            MCImage(
                model = model.image,
                modifier = Modifier
                    .size(width = CoverWidth, height = CoverHeight)
                    .clip(MaterialTheme.shapes.small)
            )
            Column(verticalArrangement = Arrangement.spacedBy(MCSpacing.extraSmall)) {
                MCText(model = model.title)
                MCText(model = model.subtitle)
                MCText(model = model.meta)
            }
        }
    }
}

private val RankWidth = 40.dp
private val CoverWidth = 56.dp
private val CoverHeight = 84.dp
private const val SURFACE_ALPHA = 0.88f

@Composable
private fun MCRankedItemSample() {
    Column(
        modifier = Modifier.padding(MCSpacing.medium),
        verticalArrangement = Arrangement.spacedBy(MCSpacing.small)
    ) {
        (1..3).forEach { position ->
            MCRankedItem(
                model = MCRankedItemModel(
                    rank = MCTextModel(
                        text = "$position",
                        type = MCTextType.DISPLAY_SMALL,
                        color = MCTextColor.PRIMARY,
                        textAlign = TextAlign.Center,
                        isBold = true
                    ),
                    image = MCImageModel(image = R.drawable.ironman),
                    title = MCTextModel(
                        text = "Tales of Suspense #39",
                        type = MCTextType.TITLE_MEDIUM,
                        color = MCTextColor.PRIMARY_TEXT,
                        maxLines = 2
                    ),
                    subtitle = MCTextModel(
                        text = "1963 · Stan Lee, Don Heck",
                        type = MCTextType.BODY_SMALL,
                        color = MCTextColor.SECONDARY_TEXT,
                        maxLines = 1
                    ),
                    meta = MCTextModel(
                        text = "98K visits",
                        type = MCTextType.LABEL_MEDIUM,
                        color = MCTextColor.PRIMARY
                    )
                )
            )
        }
    }
}

@LightPreview
@Composable
fun MCRankedItemPreview() = MCRankedItemSample()

@DarkPreview
@Composable
fun MCRankedItemPreviewDark() = MCRankedItemSample()
