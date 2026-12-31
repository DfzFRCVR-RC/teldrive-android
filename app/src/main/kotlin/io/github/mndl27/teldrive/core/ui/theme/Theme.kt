package io.github.mndl27.teldrive.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

/**
 * Application theme built on the sky-blue palette: dark surfaces are neutral near-black with
 * sky-blue accents, light surfaces are white / pale sky-blue. The brand palette is fixed, so the
 * Material You wallpaper tint is intentionally not applied.
 *
 * When [followSystemFont] is enabled the whole Compose tree renders with the device's system font
 * (`SystemTeldriveTypography`); otherwise the bundled Inter / JetBrains Mono faces are used.
 */
object TeldriveTheme {
    val colors: TeldriveColors
        @Composable @ReadOnlyComposable get() = LocalTeldriveColors.current

    val typography: TeldriveTextStyles
        @Composable @ReadOnlyComposable get() = LocalTeldriveTypography.current
}

@Composable
fun TeldriveTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    @Suppress("UNUSED_PARAMETER") dynamicColor: Boolean = false,
    followSystemFont: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val teldriveColors = if (darkTheme) OledTeldriveColors else LightTeldriveColors

    val textScale = if (followSystemFont) SystemTeldriveTextScale else TeldriveTextScale
    val typography = if (followSystemFont) SystemTeldriveTypography else TeldriveTypography

    CompositionLocalProvider(
        LocalTeldriveColors provides teldriveColors,
        LocalTeldriveTypography provides textScale,
    ) {
        MaterialTheme(colorScheme = colorScheme, typography = typography, content = content)
    }
}
