package dev.normansanchez.mc_designsystem.components.textfield

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.normansanchez.mc_designsystem.components.text.MCText
import dev.normansanchez.mc_designsystem.components.text.MCTextModel
import dev.normansanchez.mc_designsystem.foundations.MCSpacing
import dev.normansanchez.mc_designsystem.utilities.DarkPreview

/**
 * Everything [MCSearchField] renders.
 *
 * @property value Current query.
 * @property label Hint shown inside the field.
 * @property clearDescription Accessibility label of the clear button.
 */
data class MCSearchFieldModel(
    val value: String,
    val label: MCTextModel,
    val clearDescription: String
)

/**
 * Single line search field with a search icon and a clear button while it has text.
 *
 * @param model Query and labels to render.
 * @param onValueChange Called with the new query on every edit, and with an empty string on clear.
 */
@Composable
fun MCSearchField(
    model: MCSearchFieldModel,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = model.value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        singleLine = true,
        label = { MCText(model = model.label) },
        shape = MaterialTheme.shapes.large,
        leadingIcon = { Icon(imageVector = Icons.Outlined.Search, contentDescription = null) },
        trailingIcon = {
            if (model.value.isNotEmpty()) {
                IconButton(onClick = { onValueChange("") }) {
                    Icon(imageVector = Icons.Outlined.Close, contentDescription = model.clearDescription)
                }
            }
        },
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            focusedContainerColor = MaterialTheme.colorScheme.surface
        )
    )
}

@Composable
private fun MCSearchFieldSample() {
    MCSearchField(
        model = MCSearchFieldModel(
            value = "Hulk",
            label = MCTextModel(text = "Search by name"),
            clearDescription = "Clear search"
        ),
        onValueChange = {},
        modifier = Modifier.padding(MCSpacing.medium)
    )
}

@Composable
fun MCSearchFieldPreview() = MCSearchFieldSample()

@DarkPreview
@Composable
fun MCSearchFieldPreviewDark() = MCSearchFieldSample()
