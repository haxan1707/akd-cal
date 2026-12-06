package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class AldPaletteColors(
    val headerGradientStart: Color,
    val headerGradientMid: Color,
    val headerGradientEnd: Color,
    val sectionHeaderBg: Color,
    val subHeaderBg: Color,
    val cardBorder: Color,
    val cellBorder: Color,
    val rowLabelBg: Color,
    val rowLabelText: Color,
    val rowLabelDarkBg: Color,
    val rowLabelDarkText: Color,
    val yellowInputBg: Color,
    val inputText: Color,
    val filerHeaderBg: Color,
    val filerHeaderText: Color,
    val filerColBg: Color,
    val nonFilerHeaderBg: Color,
    val nonFilerHeaderText: Color,
    val nonFilerColBg: Color,
    val totalRowBg: Color,
    val totalRowText: Color,
    val footerBg: Color,
    val footerTitleGold: Color,
    val footerSubtitle: Color,
    val exportGoldStart: Color,
    val exportGoldEnd: Color,
    val exportGoldText: Color,
    val resetRedStart: Color,
    val resetRedEnd: Color,
    val resetRedText: Color,
    val subtitleGreen: Color,
    val mutedText: Color,
)

private val LightAldPalette = AldPaletteColors(
    headerGradientStart = AldGreenDark,
    headerGradientMid = AldGreenMid,
    headerGradientEnd = AldGreenLight,
    sectionHeaderBg = AldGreenDark,
    subHeaderBg = AldGreenHeader,
    cardBorder = AldGreenLight,
    cellBorder = AldCellBorder,
    rowLabelBg = AldRowLabelBg,
    rowLabelText = AldGreenHeader,
    rowLabelDarkBg = AldRowLabelDarkBg,
    rowLabelDarkText = AldGreenDark,
    yellowInputBg = AldYellowInput,
    inputText = AldTextDark,
    filerHeaderBg = AldFilerHeaderBg,
    filerHeaderText = AldGreenHeader,
    filerColBg = AldFilerColBg,
    nonFilerHeaderBg = AldNonFilerHeaderBg,
    nonFilerHeaderText = AldNonFilerText,
    nonFilerColBg = AldNonFilerColBg,
    totalRowBg = AldTotalRowBg,
    totalRowText = AldGreenDark,
    footerBg = AldGreenFooter,
    footerTitleGold = AldGoldStart,
    footerSubtitle = AldSubtitleGreen,
    exportGoldStart = AldGoldStart,
    exportGoldEnd = AldGoldEnd,
    exportGoldText = AldTextDark,
    resetRedStart = AldRedStart,
    resetRedEnd = AldRedEnd,
    resetRedText = AldSurfaceWhite,
    subtitleGreen = AldSubtitleGreen,
    mutedText = AldTextMuted,
)

private val DarkAldPalette = AldPaletteColors(
    headerGradientStart = AldGreenDark,
    headerGradientMid = AldGreenMid,
    headerGradientEnd = AldGreenHeader,
    sectionHeaderBg = AldGreenDark,
    subHeaderBg = AldGreenHeader,
    cardBorder = AldGreenMid,
    cellBorder = AldDarkCellBorder,
    rowLabelBg = AldDarkRowLabelBg,
    rowLabelText = AldSubtitleGreen,
    rowLabelDarkBg = AldDarkSurfaceVariant,
    rowLabelDarkText = AldSubtitleGreen,
    yellowInputBg = AldDarkYellowInput,
    inputText = AldDarkTextPrimary,
    filerHeaderBg = AldDarkFilerHeaderBg,
    filerHeaderText = AldSubtitleGreen,
    filerColBg = AldDarkFilerColBg,
    nonFilerHeaderBg = AldDarkNonFilerHeaderBg,
    nonFilerHeaderText = AldDarkNonFilerText,
    nonFilerColBg = AldDarkNonFilerColBg,
    totalRowBg = AldDarkTotalRowBg,
    totalRowText = AldSubtitleGreen,
    footerBg = AldGreenFooter,
    footerTitleGold = AldGoldStart,
    footerSubtitle = AldSubtitleGreen,
    exportGoldStart = AldGoldStart,
    exportGoldEnd = AldGoldEnd,
    exportGoldText = AldTextDark,
    resetRedStart = AldRedStart,
    resetRedEnd = AldRedEnd,
    resetRedText = AldSurfaceWhite,
    subtitleGreen = AldSubtitleGreen,
    mutedText = AldDarkTextMuted,
)

val LocalAldColors = staticCompositionLocalOf { LightAldPalette }

private val LightColorScheme = lightColorScheme(
    primary = AldGreenDark,
    onPrimary = AldSurfaceWhite,
    primaryContainer = AldTotalRowBg,
    onPrimaryContainer = AldGreenDark,
    secondary = AldGoldStart,
    onSecondary = AldTextDark,
    secondaryContainer = AldNonFilerHeaderBg,
    onSecondaryContainer = AldNonFilerText,
    tertiary = AldGreenMid,
    onTertiary = AldSurfaceWhite,
    background = AldBodyBackground,
    onBackground = AldTextDark,
    surface = AldSurfaceWhite,
    onSurface = AldTextDark,
    surfaceVariant = AldRowLabelBg,
    onSurfaceVariant = AldTextMuted,
    outline = AldCellBorder,
    error = AldRedStart,
    onError = AldSurfaceWhite,
)

private val DarkColorScheme = darkColorScheme(
    primary = AldGreenLight,
    onPrimary = AldTextDark,
    primaryContainer = AldDarkTotalRowBg,
    onPrimaryContainer = AldSubtitleGreen,
    secondary = AldGoldStart,
    onSecondary = AldTextDark,
    secondaryContainer = AldDarkNonFilerHeaderBg,
    onSecondaryContainer = AldDarkNonFilerText,
    tertiary = AldGreenMid,
    onTertiary = AldSurfaceWhite,
    background = AldDarkBackground,
    onBackground = AldDarkTextPrimary,
    surface = AldDarkSurface,
    onSurface = AldDarkTextPrimary,
    surfaceVariant = AldDarkSurfaceVariant,
    onSurfaceVariant = AldDarkTextMuted,
    outline = AldDarkCellBorder,
    error = AldRedStart,
    onError = AldSurfaceWhite,
)

val AldShapes = Shapes(
    small = RoundedCornerShape(6.dp),
    medium = RoundedCornerShape(8.dp),
    large = RoundedCornerShape(12.dp),
)

@Composable
fun AldPropertyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val aldColors = if (darkTheme) DarkAldPalette else LightAldPalette

    CompositionLocalProvider(LocalAldColors provides aldColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = AldShapes,
            content = content,
        )
    }
}
