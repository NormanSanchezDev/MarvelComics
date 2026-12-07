package dev.normansanchez.mc_designsystem.components.button

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.components.text.MCTextType
import dev.normansanchez.mc_designsystem.utilities.DarkPreview

/**
 * Visual hierarchy of [MCButton].
 *
 * [PRIMARY] is the main call to action, filled with the theme primary color.
 * [SECONDARY] is an outlined alternative action in the primary color.
 * [TERTIARY] is a low-emphasis tonal action on the secondary container.
 * [TEXT] has no container and is meant for inline or dismissive actions.
 */
enum class MCButtonType {
    PRIMARY,
    SECONDARY,
    TERTIARY,
    TEXT
}

/**
 * Display data for [MCButton].
 *
 * @property text Label, rendered in the uppercase display label style.
 * @property type Visual hierarchy of the button.
 * @property enabled When false the button ignores clicks and uses the theme disabled colors.
 * @property onClick Action invoked on tap.
 */
data class MCButtonModel(
    val text: String,
    val type: MCButtonType = MCButtonType.PRIMARY,
    val enabled: Boolean = true,
    val onClick: () -> Unit
)

/**
 * Design system button bound to `MarvelComicsTheme` colors, shapes and typography.
 *
 * @param uppercaseLabel Apply the standard uppercase treatment to the supplied label.
 */
@Composable
fun MCButton(
    modifier: Modifier = Modifier,
    model: MCButtonModel,
    uppercaseLabel: Boolean = true
) {
    val sizedModifier = modifier.defaultMinSize(minHeight = MIN_HEIGHT)
    val shape = MaterialTheme.shapes.small
    val label: @Composable RowScope.() -> Unit = { MCButtonLabel(if (uppercaseLabel) model.text.uppercase() else model.text) }
    when (model.type) {
        MCButtonType.PRIMARY -> Button(
            onClick = model.onClick,
            modifier = sizedModifier,
            enabled = model.enabled,
            shape = shape,
            contentPadding = ContentPadding,
            content = label
        )

        MCButtonType.SECONDARY -> OutlinedButton(
            onClick = model.onClick,
            modifier = sizedModifier,
            enabled = model.enabled,
            shape = shape,
            border = BorderStroke(
                width = BORDER_WIDTH,
                color = if (model.enabled) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.outlineVariant
            ),
            contentPadding = ContentPadding,
            content = label
        )

        MCButtonType.TERTIARY -> FilledTonalButton(
            onClick = model.onClick,
            modifier = sizedModifier,
            enabled = model.enabled,
            shape = shape,
            contentPadding = ContentPadding,
            content = label
        )

        MCButtonType.TEXT -> TextButton(
            onClick = model.onClick,
            modifier = sizedModifier,
            enabled = model.enabled,
            shape = shape,
            contentPadding = ContentPadding,
            content = label
        )
    }
}

/**
 * Label that inherits the content color the Material button provides for each state.
 */
@Composable
private fun MCButtonLabel(text: String) {
    MCText(
        model = MCTextModel(
            text = text,
            type = MCTextType.LABEL_LARGE,
            maxLines = 1,
            textAlign = TextAlign.Center
        )
    )
}

private val MIN_HEIGHT = 52.dp
private val BORDER_WIDTH = 1.5.dp
private val ContentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)

/**
 * Every [MCButtonType] in its enabled state plus a disabled primary button.
 */
@Composable
private fun MCButtonCatalog() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        MCButtonType.entries.forEach { type ->
            MCButton(
                modifier = Modifier.fillMaxWidth(),
                model = MCButtonModel(text = type.name, type = type, onClick = {})
            )
        }
        MCButton(
            modifier = Modifier.fillMaxWidth(),
            model = MCButtonModel(text = "Disabled", enabled = false, onClick = {})
        )
    }
}

@Composable
fun MCButtonPreview() = MCButtonCatalog()

@DarkPreview
@Composable
fun MCButtonPreviewDark() = MCButtonCatalog()
