package dev.normansanchez.mc_designsystem.components.card

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextColor
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.utilities.DarkPreview

/**
 * One labeled value of an [MCInfoCard].
 *
 * @property label Name of the field.
 * @property value Content of the field.
 */
data class MCInfoFieldModel(
    val label: MCTextModel,
    val value: MCTextModel
)

/**
 * Card with a title over a column of free content, such as [MCInfoField] rows or stat bars.
 *
 * @param title Header of the card.
 * @param content Rows drawn under [title].
 */
@Composable
fun MCInfoCard(
    title: MCTextModel,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    MCCard(
        modifier = modifier,
        content = {
            Column(
                modifier = Modifier.padding(MCSpacing.medium),
                verticalArrangement = Arrangement.spacedBy(MCSpacing.small)
            ) {
                MCText(model = title)
                content()
            }
        }
    )
}

/**
 * Label over value, used inside an [MCInfoCard].
 *
 * @param model Label and value to render.
 */
@Composable
fun MCInfoField(
    model: MCInfoFieldModel,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        MCText(model = model.label)
        MCText(model = model.value)
    }
}

@Composable
private fun MCInfoCardSample() {
    MCInfoCard(
        title = MCTextModel(text = "Biography", type = MCTextType.TITLE_LARGE),
        modifier = Modifier.padding(MCSpacing.medium)
    ) {
        MCInfoField(
            model = MCInfoFieldModel(
                label = MCTextModel(text = "Full name", type = MCTextType.LABEL_MEDIUM, color = MCTextColor.PRIMARY),
                value = MCTextModel(text = "Anthony Edward Stark")
            )
        )
    }
}

@Composable
fun MCInfoCardPreview() = MCInfoCardSample()

@DarkPreview
@Composable
fun MCInfoCardPreviewDark() = MCInfoCardSample()
