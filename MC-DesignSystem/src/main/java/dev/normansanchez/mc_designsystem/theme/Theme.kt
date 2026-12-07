package dev.normansanchez.mc_designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import dev.normansanchez.mc_designsystem.foundations.ComicGold
import dev.normansanchez.mc_designsystem.foundations.ComicGoldContainerDark
import dev.normansanchez.mc_designsystem.foundations.DarkBackground
import dev.normansanchez.mc_designsystem.foundations.DarkOnSurface
import dev.normansanchez.mc_designsystem.foundations.DarkOnSurfaceVariant
import dev.normansanchez.mc_designsystem.foundations.DarkOutline
import dev.normansanchez.mc_designsystem.foundations.DarkSurface
import dev.normansanchez.mc_designsystem.foundations.DarkSurfaceVariant
import dev.normansanchez.mc_designsystem.foundations.HeroBlueContainerDark
import dev.normansanchez.mc_designsystem.foundations.HeroBlueLight
import dev.normansanchez.mc_designsystem.foundations.LocalMCExtendedColors
import dev.normansanchez.mc_designsystem.foundations.MCDarkExtendedColors
import dev.normansanchez.mc_designsystem.foundations.MCExtendedColors
import dev.normansanchez.mc_designsystem.foundations.MarvelRed
import dev.normansanchez.mc_designsystem.foundations.MarvelRedContainerDark
import dev.normansanchez.mc_designsystem.foundations.MarvelShapes
import dev.normansanchez.mc_designsystem.foundations.MarvelTypography

val MarvelDarkColorScheme = darkColorScheme(
    primary = MarvelRed,
    onPrimary = Color.White,
    primaryContainer = MarvelRedContainerDark,
    onPrimaryContainer = Color(0xFFFFDAD6),

    secondary = HeroBlueLight,
    onSecondary = Color(0xFF00325F),
    secondaryContainer = HeroBlueContainerDark,
    onSecondaryContainer = Color(0xFFD6E3FF),

    tertiary = ComicGold,
    onTertiary = Color(0xFF3F2E00),
    tertiaryContainer = ComicGoldContainerDark,
    onTertiaryContainer = Color(0xFFFFE082),

    background = DarkBackground,
    onBackground = DarkOnSurface,

    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    surfaceContainerLowest = Color(0xFF0B0C0E),
    surfaceContainerLow = DarkSurface,
    surfaceContainer = DarkSurfaceVariant,
    surfaceContainerHigh = Color(0xFF2C303A),
    surfaceContainerHighest = Color(0xFF373B47),

    outline = DarkOutline,
    outlineVariant = Color(0xFF444854),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6)
)

/**
 * App theme. Always dark, whatever the system setting is.
 */
@Composable
fun MarvelComicsTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalMCExtendedColors provides MCDarkExtendedColors) {
        MaterialTheme(
            colorScheme = MarvelDarkColorScheme,
            shapes = MarvelShapes,
            typography = MarvelTypography,
            content = content
        )
    }
}

/**
 * Accessors for Marvel Comics tokens that live outside [MaterialTheme].
 */
object MarvelComicsTheme {

    /**
     * Status colors (success, warning, info) of the dark theme.
     */
    val extendedColors: MCExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalMCExtendedColors.current
}

