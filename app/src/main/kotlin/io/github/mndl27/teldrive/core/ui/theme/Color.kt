package io.github.mndl27.teldrive.core.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// --- Sky Blue Dark Palette -------------------------------------------------------------------
// Neutral near-black surfaces keep the dark theme calm while the sky/light-blue accents glow.
val OledBackground = Color(0xFF0D1218)
val OledSurfaceGrouped = Color(0xFF151C24)
val OledSurfaceElevated = Color(0xFF1F2A36)
val OledFloatingBar = Color(0xE6151C24)
val OledFloatingBarBorder = Color(0x2E9BD8F5)
val OledDivider = Color(0x1AFFFFFF)
val OledTextPrimary = Color(0xFFF2F8FC)
val OledTextSecondary = Color(0xFF8FA6B8)
val IosBlue = Color(0xFF38BDF8)
val IosBlueFillDark = Color(0xFF0EA5E9)
val IosGreen = Color(0xFF34D399)
val IosOrange = Color(0xFFFBBF24)
val IosRed = Color(0xFFF87171)
val SkyPinkDark = Color(0xFFF472B6)
val SkyPurpleDark = Color(0xFFA78BFA)
val SkySoftDark = Color(0xFF12384D)
val OnSkySoftDark = Color(0xFFBAE6FD)

// --- Sky Blue Light Counterpart ---------------------------------------------------------------
val LightBackground = Color(0xFFF2F9FF)
val LightSurfaceGrouped = Color(0xFFFFFFFF)
val LightSurfaceElevated = Color(0xFFDDEFFD)
val LightFloatingBar = Color(0xF2FFFFFF)
val LightFloatingBarBorder = Color(0x1F38BDF8)
val LightDivider = Color(0x140B7FB3)
val LightTextPrimary = Color(0xFF0B1F2D)
val LightTextSecondary = Color(0xFF4E6577)
val IosBlueLight = Color(0xFF0281C4)
val IosGreenLight = Color(0xFF16A34A)
val IosOrangeLight = Color(0xFFEA8A0B)
val IosRedLight = Color(0xFFDC2626)
val SkyPinkLight = Color(0xFFDB2777)
val SkyPurpleLight = Color(0xFF7C3AED)
val SkySoftLight = Color(0xFFD6ECFC)
val OnSkySoftLight = Color(0xFF075A85)

/**
 * Semantic sky-blue tokens layered on top of Material 3: sky-blue accents over light-blue
 * containers, with small pink / purple / green / orange highlights for status and badges.
 */
@Immutable
data class TeldriveColors(
    val background: Color,
    val surfaceGrouped: Color,
    val surfaceElevated: Color,
    val floatingBar: Color,
    val floatingBarBorder: Color,
    val bottomScrim: Color,
    val divider: Color,
    val buttonBorder: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val accent: Color,
    val accentOnElevated: Color,
    val accentFill: Color,
    val onAccent: Color,
    val accentSoft: Color,
    val onAccentSoft: Color,
    val green: Color,
    val orange: Color,
    val red: Color,
    val pink: Color,
    val purple: Color,
    val errorContainer: Color,
    val onErrorContainer: Color,
    val segmentedTrack: Color,
    val segmentedThumb: Color,
    val switchTrackUnchecked: Color,
    val switchBorderUnchecked: Color,
    val filterSelectedBg: Color,
    val filterSelectedFg: Color,
    val shimmerBase: Color,
    val shimmerHighlight: Color,
    val isDark: Boolean,
)

internal val OledTeldriveColors =
    TeldriveColors(
        background = OledBackground,
        surfaceGrouped = OledSurfaceGrouped,
        surfaceElevated = OledSurfaceElevated,
        floatingBar = OledFloatingBar,
        floatingBarBorder = OledFloatingBarBorder,
        bottomScrim = Color(0xD90D1218),
        divider = OledDivider,
        buttonBorder = Color(0x1FFFFFFF),
        textPrimary = OledTextPrimary,
        textSecondary = OledTextSecondary,
        accent = IosBlue,
        accentOnElevated = Color(0xFF7DD3FC),
        accentFill = IosBlueFillDark,
        onAccent = Color(0xFF04202D),
        accentSoft = SkySoftDark,
        onAccentSoft = OnSkySoftDark,
        green = IosGreen,
        orange = IosOrange,
        red = IosRed,
        pink = SkyPinkDark,
        purple = SkyPurpleDark,
        errorContainer = Color(0xFF3A1A1E),
        onErrorContainer = Color(0xFFFFB4AB),
        segmentedTrack = Color(0xFF0F151C),
        segmentedThumb = OledSurfaceElevated,
        switchTrackUnchecked = Color(0xFF26323D),
        switchBorderUnchecked = Color(0xFF5B6B7A),
        filterSelectedBg = IosBlue,
        filterSelectedFg = Color(0xFF04202D),
        shimmerBase = Color(0xFF1A232D),
        shimmerHighlight = Color(0xFF27333F),
        isDark = true,
    )

internal val LightTeldriveColors =
    TeldriveColors(
        background = LightBackground,
        surfaceGrouped = LightSurfaceGrouped,
        surfaceElevated = LightSurfaceElevated,
        floatingBar = LightFloatingBar,
        floatingBarBorder = LightFloatingBarBorder,
        bottomScrim = Color(0xE6F2F9FF),
        divider = LightDivider,
        buttonBorder = Color(0x140B7FB3),
        textPrimary = LightTextPrimary,
        textSecondary = LightTextSecondary,
        accent = IosBlueLight,
        accentOnElevated = Color(0xFF036EA8),
        accentFill = Color(0xFF0EA5E9),
        onAccent = Color.White,
        accentSoft = SkySoftLight,
        onAccentSoft = OnSkySoftLight,
        green = IosGreenLight,
        orange = IosOrangeLight,
        red = IosRedLight,
        pink = SkyPinkLight,
        purple = SkyPurpleLight,
        errorContainer = Color(0xFFFFEAE8),
        onErrorContainer = Color(0xFF9E000E),
        segmentedTrack = Color(0xFFDCEBFA),
        segmentedThumb = LightSurfaceGrouped,
        switchTrackUnchecked = Color(0xFFE3EBF3),
        switchBorderUnchecked = Color(0xFF7C93A6),
        filterSelectedBg = Color(0xFF0EA5E9),
        filterSelectedFg = Color.White,
        shimmerBase = Color(0xFFE1EFFA),
        shimmerHighlight = Color(0xFFF7FBFF),
        isDark = false,
    )

internal val LocalTeldriveColors = staticCompositionLocalOf { OledTeldriveColors }

/** Sky-blue Light Material 3 scheme used for M3 controls, sheets, and dialogs. */
val LightColorScheme =
    lightColorScheme(
        primary = Color(0xFF0281C4),
        onPrimary = Color.White,
        primaryContainer = SkySoftLight,
        onPrimaryContainer = OnSkySoftLight,
        secondary = Color(0xFF38BDF8),
        onSecondary = Color(0xFF04212E),
        secondaryContainer = Color(0xFFDFF3FF),
        onSecondaryContainer = Color(0xFF0A3A55),
        tertiary = SkyPinkLight,
        onTertiary = Color.White,
        tertiaryContainer = Color(0xFFFFE1EE),
        onTertiaryContainer = Color(0xFF4D0B2A),
        background = LightBackground,
        onBackground = LightTextPrimary,
        surface = LightBackground,
        onSurface = LightTextPrimary,
        surfaceVariant = LightSurfaceElevated,
        onSurfaceVariant = LightTextSecondary,
        surfaceContainerLowest = LightSurfaceGrouped,
        surfaceContainerLow = LightSurfaceGrouped,
        surfaceContainer = LightSurfaceGrouped,
        surfaceContainerHigh = LightBackground,
        surfaceContainerHighest = LightSurfaceElevated,
        outline = Color(0xFFA8C2D8),
        outlineVariant = Color(0xFFC5D9EA),
        surfaceTint = Color.Transparent,
        error = IosRedLight,
        onError = Color.White,
        errorContainer = Color(0xFFFFEAE8),
        onErrorContainer = Color(0xFF9E000E),
    )

/** Sky-blue Dark Material 3 scheme used for M3 controls, sheets, and dialogs. */
val DarkColorScheme =
    darkColorScheme(
        primary = Color(0xFF38BDF8),
        onPrimary = Color(0xFF04212E),
        primaryContainer = Color(0xFF0F3A50),
        onPrimaryContainer = Color(0xFFC9ECFF),
        secondary = Color(0xFF7DD3FC),
        onSecondary = Color(0xFF04212E),
        secondaryContainer = Color(0xFF143A50),
        onSecondaryContainer = Color(0xFFD6F1FF),
        tertiary = SkyPinkDark,
        onTertiary = Color(0xFF3B0A24),
        tertiaryContainer = Color(0xFF4A1630),
        onTertiaryContainer = Color(0xFFFFD1E5),
        background = OledBackground,
        onBackground = OledTextPrimary,
        surface = OledBackground,
        onSurface = OledTextPrimary,
        surfaceVariant = OledSurfaceElevated,
        onSurfaceVariant = OledTextSecondary,
        surfaceContainerLowest = OledBackground,
        surfaceContainerLow = OledSurfaceGrouped,
        surfaceContainer = OledSurfaceGrouped,
        surfaceContainerHigh = Color(0xFF1B2430),
        surfaceContainerHighest = Color(0xFF24303D),
        outline = Color(0xFF3B4C5E),
        outlineVariant = Color(0xFF26323D),
        surfaceTint = Color.Transparent,
        error = IosRed,
        onError = Color(0xFF3A0A0A),
        errorContainer = Color(0xFF3A1A1E),
        onErrorContainer = Color(0xFFFFB4AB),
    )
