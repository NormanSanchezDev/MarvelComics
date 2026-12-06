package dev.normansanchez.mc_designsystem.components.logo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.AlignmentLine
import androidx.compose.ui.layout.FirstBaseline
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.dp
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextColor
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_designsystem.utilities.LightPreview

@Composable
fun MCLogo(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.wrapContentWidth()
            .wrapContentHeight()
            .background(MaterialTheme.colorScheme.primary)
            .padding(8.dp)
    ) {
        MCText(
            modifier = Modifier.cropBelowBaseline(),
            model = MCTextModel(
                "MARVEL",
                color = MCTextColor.ON_PRIMARY,
                type = MCTextType.DISPLAY_LARGE
            )
        )
    }
}

/**
 * Ends the layout height at the first baseline, dropping the descender space the font reserves.
 *
 * Only safe for all-caps text without descenders, such as the logo wordmark.
 */
private fun Modifier.cropBelowBaseline(): Modifier = layout { measurable, constraints ->
    val placeable = measurable.measure(constraints)
    val baseline = placeable[FirstBaseline]
    val height = if (baseline == AlignmentLine.Unspecified) placeable.height else baseline
    layout(placeable.width, height) { placeable.place(0, 0) }
}

@LightPreview
@Composable
fun MCLogoPreview() = MCLogo()