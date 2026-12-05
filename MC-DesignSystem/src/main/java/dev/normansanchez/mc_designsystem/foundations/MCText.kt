package dev.normansanchez.mc_designsystem.foundations

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.normansanchez.mc_designsystem.utilities.DarkPreview
import dev.normansanchez.mc_designsystem.utilities.LightPreview

/**
 * Typography variants of [MCText], one per style defined in `MarvelTypography`.
 */
enum class MCTextType {
    DISPLAY_LARGE,
    DISPLAY_MEDIUM,
    DISPLAY_SMALL,
    HEADLINE_LARGE,
    HEADLINE_MEDIUM,
    HEADLINE_SMALL,
    TITLE_LARGE,
    TITLE_MEDIUM,
    TITLE_SMALL,
    BODY_LARGE,
    BODY_MEDIUM,
    BODY_SMALL,
    LABEL_LARGE,
    LABEL_MEDIUM,
    LABEL_SMALL,
}

/**
 * Color variants of [MCText], each bound to a role of the active `MaterialTheme.colorScheme`.
 *
 * [DEFAULT] keeps the content color provided by the enclosing surface.
 */
enum class MCTextColor {
    DEFAULT,
    ON_BACKGROUND,
    ON_SURFACE,
    ON_SURFACE_VARIANT,
    PRIMARY,
    ON_PRIMARY,
    ON_PRIMARY_CONTAINER,
    SECONDARY,
    ON_SECONDARY,
    ON_SECONDARY_CONTAINER,
    TERTIARY,
    ON_TERTIARY,
    ON_TERTIARY_CONTAINER,
    ERROR,
    ON_ERROR,
    ON_ERROR_CONTAINER,
    OUTLINE,
}

/**
 * Display data for [MCText].
 *
 * @property text Content to render.
 * @property type Typography variant resolved from the theme.
 * @property color Color role resolved from the theme.
 * @property maxLines Maximum number of visible lines.
 * @property textAlign Optional horizontal alignment.
 */
data class MCTextModel(
    val text: String,
    val type: MCTextType = MCTextType.BODY_MEDIUM,
    val color: MCTextColor = MCTextColor.DEFAULT,
    val maxLines: Int = Int.MAX_VALUE,
    val textAlign: TextAlign? = null,
)

/**
 * Design system text bound to `MarvelComicsTheme` typography and color scheme.
 */
@Composable
fun MCText(
    modifier: Modifier = Modifier,
    model: MCTextModel,
) {
    Text(
        text = model.text,
        modifier = modifier,
        style = model.type.toTextStyle(),
        color = model.color.toColor(),
        maxLines = model.maxLines,
        overflow = TextOverflow.Ellipsis,
        textAlign = model.textAlign,
    )
}

/**
 * Resolves the theme [TextStyle] for this variant.
 */
@Composable
@ReadOnlyComposable
fun MCTextType.toTextStyle(): TextStyle {
    val typography = MaterialTheme.typography
    return when (this) {
        MCTextType.DISPLAY_LARGE -> typography.displayLarge
        MCTextType.DISPLAY_MEDIUM -> typography.displayMedium
        MCTextType.DISPLAY_SMALL -> typography.displaySmall
        MCTextType.HEADLINE_LARGE -> typography.headlineLarge
        MCTextType.HEADLINE_MEDIUM -> typography.headlineMedium
        MCTextType.HEADLINE_SMALL -> typography.headlineSmall
        MCTextType.TITLE_LARGE -> typography.titleLarge
        MCTextType.TITLE_MEDIUM -> typography.titleMedium
        MCTextType.TITLE_SMALL -> typography.titleSmall
        MCTextType.BODY_LARGE -> typography.bodyLarge
        MCTextType.BODY_MEDIUM -> typography.bodyMedium
        MCTextType.BODY_SMALL -> typography.bodySmall
        MCTextType.LABEL_LARGE -> typography.labelLarge
        MCTextType.LABEL_MEDIUM -> typography.labelMedium
        MCTextType.LABEL_SMALL -> typography.labelSmall
    }
}

/**
 * Resolves the theme [Color] for this role, or [Color.Unspecified] for [MCTextColor.DEFAULT].
 */
@Composable
@ReadOnlyComposable
fun MCTextColor.toColor(): Color {
    val colors = MaterialTheme.colorScheme
    return when (this) {
        MCTextColor.DEFAULT -> Color.Unspecified
        MCTextColor.ON_BACKGROUND -> colors.onBackground
        MCTextColor.ON_SURFACE -> colors.onSurface
        MCTextColor.ON_SURFACE_VARIANT -> colors.onSurfaceVariant
        MCTextColor.PRIMARY -> colors.primary
        MCTextColor.ON_PRIMARY -> colors.onPrimary
        MCTextColor.ON_PRIMARY_CONTAINER -> colors.onPrimaryContainer
        MCTextColor.SECONDARY -> colors.secondary
        MCTextColor.ON_SECONDARY -> colors.onSecondary
        MCTextColor.ON_SECONDARY_CONTAINER -> colors.onSecondaryContainer
        MCTextColor.TERTIARY -> colors.tertiary
        MCTextColor.ON_TERTIARY -> colors.onTertiary
        MCTextColor.ON_TERTIARY_CONTAINER -> colors.onTertiaryContainer
        MCTextColor.ERROR -> colors.error
        MCTextColor.ON_ERROR -> colors.onError
        MCTextColor.ON_ERROR_CONTAINER -> colors.onErrorContainer
        MCTextColor.OUTLINE -> colors.outline
    }
}

@Composable
private fun MCTextTypeCatalog() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        MCTextType.entries.forEach { type ->
            MCText(model = MCTextModel(text = type.name, type = type))
        }
    }
}

@Composable
private fun MCTextColorCatalog() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        MCTextColor.entries.forEach { color ->
            MCText(
                model = MCTextModel(
                    text = color.name,
                    type = MCTextType.TITLE_MEDIUM,
                    color = color,
                )
            )
        }
    }
}

@LightPreview
@Composable
private fun MCTextTypesLightPreview() = MCTextTypeCatalog()

@DarkPreview
@Composable
private fun MCTextTypesDarkPreview() = MCTextTypeCatalog()

@LightPreview
@Composable
private fun MCTextColorsLightPreview() = MCTextColorCatalog()

@DarkPreview
@Composable
private fun MCTextColorsDarkPreview() = MCTextColorCatalog()
