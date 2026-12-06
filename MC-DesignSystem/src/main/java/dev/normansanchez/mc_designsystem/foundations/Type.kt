package dev.normansanchez.mc_designsystem.foundations

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.sp
import dev.normansanchez.mc_designsystem.R

/**
 * Marvel display face. The file ships a single heavy cut, registered as [FontWeight.Normal]
 * so that any requested weight of 600 or more is rendered with synthetic bold on top of it.
 */
val MarvelDisplayFont = FontFamily(
    Font(R.font.marvel_font, FontWeight.Normal)
)

/**
 * Inter body face with one static file per weight, from Thin (100) to Black (900),
 * so every [FontWeight] resolves to a real cut on devices and in Compose previews.
 */
val MarvelBodyFont = FontFamily(
    Font(R.font.inter_thin, FontWeight.Thin),
    Font(R.font.inter_extralight, FontWeight.ExtraLight),
    Font(R.font.inter_light, FontWeight.Light),
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold),
    Font(R.font.inter_bold, FontWeight.Bold),
    Font(R.font.inter_extrabold, FontWeight.ExtraBold),
    Font(R.font.inter_black, FontWeight.Black)
)

/**
 * Centers display glyphs in their line box and trims the extra leading above the first line
 * and below the last one, so all-caps display titles do not carry uneven vertical space.
 */
private val DisplayLineHeightStyle = LineHeightStyle(
    alignment = LineHeightStyle.Alignment.Center,
    trim = LineHeightStyle.Trim.Both
)
val MarvelTypography = Typography(
    // Títulos gigantes: Hero banners, nombre de evento o personaje principal
    displayLarge = TextStyle(
        fontFamily = MarvelDisplayFont,
        fontWeight = FontWeight.Normal,
        fontSize = 44.sp,
        lineHeight = 36.sp,
        letterSpacing = 0.sp,
        lineHeightStyle = DisplayLineHeightStyle,

    ),
    displayMedium = TextStyle(
        fontFamily = MarvelDisplayFont,
        fontWeight = FontWeight.Normal,
        fontSize = 36.sp,
        lineHeight = 40.sp,
        letterSpacing = 0.25.sp,
        lineHeightStyle = DisplayLineHeightStyle
    ),
    displaySmall = TextStyle(
        fontFamily = MarvelDisplayFont,
        fontWeight = FontWeight.Normal,
        fontSize = 30.sp,
        lineHeight = 34.sp,
        lineHeightStyle = DisplayLineHeightStyle
    ),

    // Encabezados de pantalla y secciones ("CÓMICS DESTACADOS", "SERIES")
    headlineLarge = TextStyle(
        fontFamily = MarvelDisplayFont,
        fontWeight = FontWeight.Normal,
        fontSize = 28.sp,
        lineHeight = 32.sp,
        letterSpacing = 0.5.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = MarvelDisplayFont,
        fontWeight = FontWeight.Normal,
        fontSize = 24.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.4.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = MarvelDisplayFont,
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.3.sp
    ),

    // Títulos de tarjetas de cómic y subtítulos destacados
    titleLarge = TextStyle(
        fontFamily = MarvelBodyFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),
    titleMedium = TextStyle(
        fontFamily = MarvelBodyFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.15.sp
    ),
    titleSmall = TextStyle(
        fontFamily = MarvelBodyFont,
        fontWeight = FontWeight.Medium,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.1.sp
    ),

    // Textos generales: sinopsis, biografías, descripciones
    bodyLarge = TextStyle(
        fontFamily = MarvelBodyFont,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.25.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = MarvelBodyFont,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.2.sp
    ),
    bodySmall = TextStyle(
        fontFamily = MarvelBodyFont,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.2.sp
    ),

    // Etiquetas: botones, badges (#12, "EN STOCK", año de publicación)
    labelLarge = TextStyle(
        fontFamily = MarvelDisplayFont,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.8.sp
    ),
    labelMedium = TextStyle(
        fontFamily = MarvelBodyFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    ),
    labelSmall = TextStyle(
        fontFamily = MarvelBodyFont,
        fontWeight = FontWeight.Medium,
        fontSize = 10.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.5.sp
    )
)