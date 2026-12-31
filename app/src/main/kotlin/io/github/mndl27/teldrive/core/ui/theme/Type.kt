package io.github.mndl27.teldrive.core.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import io.github.mndl27.teldrive.R

/**
 * Bundled Inter (SIL OFL 1.1) and JetBrains Mono (SIL OFL 1.1) font families. See
 * `THIRD_PARTY_LICENSES.md` at the repository root for license details.
 */
val InterFontFamily =
    FontFamily(
        Font(R.font.inter_regular, FontWeight.Normal),
        Font(R.font.inter_medium, FontWeight.Medium),
        Font(R.font.inter_semibold, FontWeight.SemiBold),
        Font(R.font.inter_bold, FontWeight.Bold),
    )

val JetBrainsMonoFontFamily =
    FontFamily(
        Font(R.font.jetbrains_mono_regular, FontWeight.Normal),
        Font(R.font.jetbrains_mono_medium, FontWeight.Medium),
    )

/**
 * Platform font of the device: whatever typeface the system font setting selects. Every text role
 * uses it when the "follow system font" setting is enabled, in place of the bundled faces above.
 */
val SystemFontFamily: FontFamily = FontFamily.Default

/** Semantic iOS-OLED typography scale matching Section 3.1 of the design spec. */
@Immutable
data class TeldriveTextStyles(
    val largeTitle: TextStyle,
    val titleMedium: TextStyle,
    val bodyPrimary: TextStyle,
    val bodySecondary: TextStyle,
    val sectionHeader: TextStyle,
    val monoMeta: TextStyle,
)

private fun teldriveTextStyles(displayFont: FontFamily, monoFont: FontFamily): TeldriveTextStyles =
    TeldriveTextStyles(
        largeTitle =
            TextStyle(
                fontFamily = displayFont,
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp,
                lineHeight = 38.sp,
                letterSpacing = (-0.4).sp,
            ),
        titleMedium =
            TextStyle(
                fontFamily = displayFont,
                fontWeight = FontWeight.SemiBold,
                fontSize = 17.sp,
                lineHeight = 22.sp,
                letterSpacing = (-0.2).sp,
            ),
        bodyPrimary =
            TextStyle(
                fontFamily = displayFont,
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp,
                lineHeight = 21.sp,
            ),
        bodySecondary =
            TextStyle(
                fontFamily = displayFont,
                fontWeight = FontWeight.Normal,
                fontSize = 13.sp,
                lineHeight = 18.sp,
            ),
        sectionHeader =
            TextStyle(
                fontFamily = displayFont,
                fontWeight = FontWeight.Medium,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.6.sp,
            ),
        monoMeta =
            TextStyle(
                fontFamily = monoFont,
                fontWeight = FontWeight.Normal,
                fontSize = 12.sp,
                lineHeight = 16.sp,
            ),
    )

/** The app's own scale, backed by the bundled Inter and JetBrains Mono faces. */
val TeldriveTextScale: TeldriveTextStyles =
    teldriveTextStyles(InterFontFamily, JetBrainsMonoFontFamily)

/** System-font scale: every role follows the device font instead of the bundled faces. */
val SystemTeldriveTextScale: TeldriveTextStyles =
    teldriveTextStyles(SystemFontFamily, SystemFontFamily)

internal val LocalTeldriveTypography = staticCompositionLocalOf { TeldriveTextScale }

private fun teldriveTypography(scale: TeldriveTextStyles, displayFont: FontFamily): Typography =
    Typography(
        headlineLarge = scale.largeTitle,
        headlineSmall =
            TextStyle(
                fontFamily = displayFont,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                lineHeight = 30.sp,
                letterSpacing = (-0.2).sp,
            ),
        titleMedium = scale.titleMedium,
        titleSmall =
            TextStyle(
                fontFamily = displayFont,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                lineHeight = 20.sp,
            ),
        bodyLarge = scale.bodyPrimary,
        bodyMedium =
            TextStyle(
                fontFamily = displayFont,
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp,
                lineHeight = 20.sp,
            ),
        bodySmall = scale.bodySecondary,
        labelLarge =
            TextStyle(
                fontFamily = displayFont,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                lineHeight = 20.sp,
            ),
        labelMedium =
            TextStyle(
                fontFamily = displayFont,
                fontWeight = FontWeight.Medium,
                fontSize = 13.sp,
                lineHeight = 18.sp,
            ),
        labelSmall = scale.sectionHeader,
    )

/** Material 3 typography backed by bundled [InterFontFamily] so M3 dialogs and inputs match. */
val TeldriveTypography: Typography = teldriveTypography(TeldriveTextScale, InterFontFamily)

/** Material 3 typography backed by [SystemFontFamily] so M3 dialogs and inputs follow the system. */
val SystemTeldriveTypography: Typography =
    teldriveTypography(SystemTeldriveTextScale, SystemFontFamily)
