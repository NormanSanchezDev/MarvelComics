package dev.normansanchez.mc_designsystem.components.progress

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.normansanchez.mc_designsystem.animation.MCMotion
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.utilities.DarkPreview

/**
 * Everything [MCStatBar] renders.
 *
 * @property label Name of the stat.
 * @property value Value shown at the end of the row.
 * @property progress Fill between 0 and 1; `null` hides the bar when the value is unknown.
 */
data class MCStatBarModel(
    val label: MCTextModel,
    val value: MCTextModel,
    val progress: Float?
)

/**
 * Labeled stat with its value and a bar that fills once on first display.
 *
 * @param model Label, value and fill to render.
 */
@Composable
fun MCStatBar(
    model: MCStatBarModel,
    modifier: Modifier = Modifier
) {
    var entered by rememberSaveable { mutableStateOf(false) }
    val progress by animateFloatAsState(
        targetValue = if (entered) model.progress ?: 0f else 0f,
        animationSpec = MCMotion.slowEffects(),
        label = model.label.text
    )
    LaunchedEffect(Unit) { entered = true }
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(MCSpacing.extraSmall)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            MCText(model = model.label)
            MCText(model = model.value)
        }
        if (model.progress != null) {
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(BAR_HEIGHT)
            )
        }
    }
}

private val BAR_HEIGHT = 6.dp

@Composable
private fun MCStatBarSample() {
    Column(
        modifier = Modifier.padding(MCSpacing.medium),
        verticalArrangement = Arrangement.spacedBy(MCSpacing.small)
    ) {
        MCStatBar(
            model = MCStatBarModel(
                label = MCTextModel(text = "Strength"),
                value = MCTextModel(text = "85", type = MCTextType.LABEL_LARGE),
                progress = 0.85f
            )
        )
        MCStatBar(
            model = MCStatBarModel(
                label = MCTextModel(text = "Speed"),
                value = MCTextModel(text = "Unknown", type = MCTextType.LABEL_LARGE),
                progress = null
            )
        )
    }
}

@Composable
fun MCStatBarPreview() = MCStatBarSample()

@DarkPreview
@Composable
fun MCStatBarPreviewDark() = MCStatBarSample()
