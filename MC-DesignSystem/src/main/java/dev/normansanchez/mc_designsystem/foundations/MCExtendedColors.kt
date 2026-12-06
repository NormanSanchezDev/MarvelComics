package dev.normansanchez.mc_designsystem.foundations

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Color roles the Material color scheme does not cover.
 *
 * @property success Positive status, such as a completed action.
 * @property warning Status that needs attention but is not an error.
 * @property info Neutral informative status.
 * @property ink High-contrast container for floating chrome such as the navigation toolbar.
 * @property onInk Content drawn on [ink].
 * @property scan Accent for highlights and focus rings.
 * @property brandGradientStart First stop of the brand gradient.
 * @property brandGradientEnd Last stop of the brand gradient.
 */
@Immutable
data class MCExtendedColors(
    val success: Color,
    val onSuccess: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val warning: Color,
    val onWarning: Color,
    val warningContainer: Color,
    val onWarningContainer: Color,
    val info: Color,
    val onInfo: Color,
    val infoContainer: Color,
    val onInfoContainer: Color,
    val ink: Color,
    val onInk: Color,
    val scan: Color,
    val brandGradientStart: Color,
    val brandGradientEnd: Color,
)

internal val MCLightExtendedColors = MCExtendedColors(
    success = Color(0xFF1B6D2F),
    onSuccess = Color.White,
    successContainer = Color(0xFFA4F4AA),
    onSuccessContainer = Color(0xFF002109),
    warning = Color(0xFF7A5900),
    onWarning = Color.White,
    warningContainer = ComicGoldContainerLight,
    onWarningContainer = Color(0xFF261A00),
    info = HeroBlue,
    onInfo = Color.White,
    infoContainer = HeroBlueContainerLight,
    onInfoContainer = Color(0xFF001B3E),
    ink = LightOnSurface,
    onInk = DarkOnSurface,
    scan = MarvelRed,
    brandGradientStart = MarvelRed,
    brandGradientEnd = MarvelRedDark
)

internal val MCDarkExtendedColors = MCExtendedColors(
    success = Color(0xFF88D78F),
    onSuccess = Color(0xFF003914),
    successContainer = Color(0xFF005320),
    onSuccessContainer = Color(0xFFA4F4AA),
    warning = ComicGold,
    onWarning = Color(0xFF3F2E00),
    warningContainer = ComicGoldContainerDark,
    onWarningContainer = ComicGoldContainerLight,
    info = HeroBlueLight,
    onInfo = Color(0xFF00325F),
    infoContainer = HeroBlueContainerDark,
    onInfoContainer = HeroBlueContainerLight,
    ink = Color(0xFF2C303A),
    onInk = DarkOnSurface,
    scan = MarvelRedLight,
    brandGradientStart = MarvelRed,
    brandGradientEnd = MarvelRedDark
)

/**
 * Provides [MCExtendedColors] down the composition tree.
 */
val LocalMCExtendedColors = staticCompositionLocalOf { MCLightExtendedColors }
