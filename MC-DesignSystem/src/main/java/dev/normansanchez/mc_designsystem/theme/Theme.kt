package dev.normansanchez.mc_designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import dev.normansanchez.mc_designsystem.foundations.ComicGold
import dev.normansanchez.mc_designsystem.foundations.ComicGoldContainerDark
import dev.normansanchez.mc_designsystem.foundations.ComicGoldContainerLight
import dev.normansanchez.mc_designsystem.foundations.ComicGoldDark
import dev.normansanchez.mc_designsystem.foundations.DarkBackground
import dev.normansanchez.mc_designsystem.foundations.DarkOnSurface
import dev.normansanchez.mc_designsystem.foundations.DarkOnSurfaceVariant
import dev.normansanchez.mc_designsystem.foundations.DarkOutline
import dev.normansanchez.mc_designsystem.foundations.DarkSurface
import dev.normansanchez.mc_designsystem.foundations.DarkSurfaceVariant
import dev.normansanchez.mc_designsystem.foundations.HeroBlue
import dev.normansanchez.mc_designsystem.foundations.HeroBlueContainerDark
import dev.normansanchez.mc_designsystem.foundations.HeroBlueContainerLight
import dev.normansanchez.mc_designsystem.foundations.HeroBlueLight
import dev.normansanchez.mc_designsystem.foundations.LightBackground
import dev.normansanchez.mc_designsystem.foundations.LightOnSurface
import dev.normansanchez.mc_designsystem.foundations.LightOnSurfaceVariant
import dev.normansanchez.mc_designsystem.foundations.LightOutline
import dev.normansanchez.mc_designsystem.foundations.LightSurface
import dev.normansanchez.mc_designsystem.foundations.LightSurfaceVariant
import dev.normansanchez.mc_designsystem.foundations.LocalMCExtendedColors
import dev.normansanchez.mc_designsystem.foundations.MCDarkExtendedColors
import dev.normansanchez.mc_designsystem.foundations.MCExtendedColors
import dev.normansanchez.mc_designsystem.foundations.MCLightExtendedColors
import dev.normansanchez.mc_designsystem.foundations.MarvelRed
import dev.normansanchez.mc_designsystem.foundations.MarvelRedContainerDark
import dev.normansanchez.mc_designsystem.foundations.MarvelRedContainerLight
import dev.normansanchez.mc_designsystem.foundations.MarvelRedLight
import dev.normansanchez.mc_designsystem.foundations.MarvelShapes
import dev.normansanchez.mc_designsystem.foundations.MarvelTypography

val MarvelLightColorScheme = lightColorScheme(
    primary = MarvelRed,
    onPrimary = Color.White,
    primaryContainer = MarvelRedContainerLight,
    onPrimaryContainer = Color(0xFF410002),

    secondary = HeroBlue,
    onSecondary = Color.White,
    secondaryContainer = HeroBlueContainerLight,
    onSecondaryContainer = Color(0xFF001B3E),

    tertiary = ComicGoldDark,
    onTertiary = Color.White,
    tertiaryContainer = ComicGoldContainerLight,
    onTertiaryContainer = Color(0xFF261A00),

    background = LightBackground,
    onBackground = LightOnSurface,

    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFF7F5F2),
    surfaceContainer = LightSurfaceVariant,
    surfaceContainerHigh = Color(0xFFEAE5DE),
    surfaceContainerHighest = Color(0xFFE2DDD5),

    outline = LightOutline,
    outlineVariant = Color(0xFFCBC9D2),
    error = Color(0xFFBA1A1A),
    onError = Color.White,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002)
)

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

@Composable
fun MarvelComicsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> MarvelDarkColorScheme
        else -> MarvelLightColorScheme
    }

    val extendedColors = if (darkTheme) MCDarkExtendedColors else MCLightExtendedColors

    CompositionLocalProvider(LocalMCExtendedColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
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
     * Status colors (success, warning, info) for the current theme.
     */
    val extendedColors: MCExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalMCExtendedColors.current
}

