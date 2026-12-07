package dev.normansanchez.mc_designsystem.components.tag

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_designsystem.foundations.LocalMCExtendedColors
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.utilities.DarkPreview

/**
 * Everything [MCTag] renders.
 *
 * @property text Short label inside the tag; keep its color as default so it follows [type].
 * @property type Color style of the tag.
 */
data class MCTagModel(
    val text: MCTextModel,
    val type: MCTagType = MCTagType.NEUTRAL
)

/**
 * Color styles of [MCTag], each tied to a meaning rather than a hue.
 */
enum class MCTagType {
    /**
     * Plain fact, such as a publisher or a race.
     */
    NEUTRAL,

    /**
     * Positive trait, such as a heroic alignment.
     */
    POSITIVE,

    /**
     * Negative trait, such as a villainous alignment.
     */
    NEGATIVE
}

/**
 * Small rounded label for short facts.
 *
 * @param model Text and style to render.
 */
@Composable
fun MCTag(
    model: MCTagModel,
    modifier: Modifier = Modifier
) {
    val (container, content) = model.type.colors()
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = container,
        contentColor = content
    ) {
        MCText(
            model = model.text,
            modifier = Modifier.padding(horizontal = TAG_HORIZONTAL_PADDING, vertical = MCSpacing.extraSmall)
        )
    }
}

/**
 * Row of [MCTag]s that wraps onto new lines when it runs out of width.
 *
 * @param tags Tags in display order.
 */
@Composable
fun MCTagRow(
    tags: List<MCTagModel>,
    modifier: Modifier = Modifier
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(MCSpacing.small),
        verticalArrangement = Arrangement.spacedBy(MCSpacing.small)
    ) {
        tags.forEach { tag -> MCTag(model = tag) }
    }
}

private val TAG_HORIZONTAL_PADDING = MCSpacing.small + MCSpacing.extraSmall

@Composable
private fun MCTagType.colors(): Pair<Color, Color> {
    val scheme = MaterialTheme.colorScheme
    val extended = LocalMCExtendedColors.current
    return when (this) {
        MCTagType.NEUTRAL -> scheme.secondaryContainer to scheme.onSecondaryContainer
        MCTagType.POSITIVE -> extended.successContainer to extended.onSuccessContainer
        MCTagType.NEGATIVE -> scheme.errorContainer to scheme.onErrorContainer
    }
}

@Composable
private fun MCTagSample() {
    MCTagRow(
        modifier = Modifier.padding(MCSpacing.medium),
        tags = listOf(
            MCTagModel(text = MCTextModel(text = "Marvel Comics", type = MCTextType.LABEL_MEDIUM)),
            MCTagModel(text = MCTextModel(text = "Hero", type = MCTextType.LABEL_MEDIUM), type = MCTagType.POSITIVE),
            MCTagModel(text = MCTextModel(text = "Villain", type = MCTextType.LABEL_MEDIUM), type = MCTagType.NEGATIVE)
        )
    )
}

@Composable
fun MCTagPreview() = MCTagSample()

@DarkPreview
@Composable
fun MCTagPreviewDark() = MCTagSample()
