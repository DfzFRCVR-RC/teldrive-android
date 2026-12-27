package io.github.mndl27.teldrive.core.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.platform.LocalContext

/**
 * Application theme combining OLED Dark (`#000000` / `#1C1C1E` / `#2C2C2E`) and iOS Grouped Light
 * (`#F2F2F7` / `#FFFFFF`) surfaces with optional Android 12+ Dynamic Color accent overrides.
 *
 * Defaults to [dynamicColor] = `false` so true iOS OLED surfaces and accent ship out of the box.
 * When [dynamicColor] is enabled on Android 12+, OLED / Grouped surface tokens stay locked while
 * primary accent highlights adapt to the system wallpaper accent.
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
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val baseColors = if (darkTheme) OledTeldriveColors else LightTeldriveColors
    val baseScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val (colorScheme, teldriveColors) =
        if (dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val context = LocalContext.current
            val dynamic =
                if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
            baseScheme.copy(
                primary = dynamic.primary,
                onPrimary = dynamic.onPrimary,
                primaryContainer = dynamic.primaryContainer,
                onPrimaryContainer = dynamic.onPrimaryContainer,
                inversePrimary = dynamic.inversePrimary,
            ) to
                baseColors.copy(
                    accent = dynamic.primary,
                    accentOnElevated = dynamic.primary,
                    accentFill = dynamic.primary,
                    onAccent = dynamic.onPrimary,
                )
        } else {
            baseScheme to baseColors
        }

    CompositionLocalProvider(
        LocalTeldriveColors provides teldriveColors,
        LocalTeldriveTypography provides TeldriveTextScale,
    ) {
        MaterialTheme(colorScheme = colorScheme, typography = TeldriveTypography, content = content)
    }
}
