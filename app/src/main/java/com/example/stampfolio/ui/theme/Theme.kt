package com.example.stampfolio.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val VintageLightColorScheme = lightColorScheme(
    primary = BurgundyPrimary,
    onPrimary = LightTextOnBurgundy,
    primaryContainer = BurgundyLight,
    onPrimaryContainer = LightTextOnBurgundy,
    secondary = LeatherBrown,
    onSecondary = ParchmentCream,
    secondaryContainer = LeatherLight,
    onSecondaryContainer = ParchmentLight,
    tertiary = AgedGold,
    onTertiary = EspressoText,
    tertiaryContainer = GoldLeaf,
    onTertiaryContainer = EspressoText,
    background = ParchmentCream,
    onBackground = EspressoText,
    surface = ParchmentLight,
    onSurface = EspressoText,
    surfaceVariant = ParchmentDark,
    onSurfaceVariant = CharcoalMuted,
    outline = GoldLeaf,
    outlineVariant = AgedGold
)

private val VintageDarkColorScheme = darkColorScheme(
    primary = BurgundyLight,
    onPrimary = ParchmentCream,
    primaryContainer = BurgundyPrimary,
    onPrimaryContainer = ParchmentCream,
    secondary = LeatherLight,
    onSecondary = ParchmentCream,
    secondaryContainer = LeatherBrown,
    onSecondaryContainer = ParchmentCream,
    tertiary = AgedGold,
    onTertiary = LeatherDark,
    tertiaryContainer = GoldDark,
    onTertiaryContainer = ParchmentCream,
    background = LeatherDark,
    onBackground = ParchmentCream,
    surface = LeatherBrown,
    onSurface = ParchmentCream,
    surfaceVariant = BurgundyDark,
    onSurfaceVariant = ParchmentDark,
    outline = AgedGold,
    outlineVariant = GoldLeaf
)

@Composable
fun StampfolioTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color can be disabled for vintage theme consistency, or enabled if preferred.
    // By default for vintage passport aesthetics, we favor the custom vintage palette for authentic feel,
    // but allow dynamicColor opt-in if desired. Let's default dynamicColor to false for strict vintage look, or respect parameter.
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> VintageDarkColorScheme
        else -> VintageLightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        DisposableEffect(view, darkTheme) {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = !darkTheme
                controller.isAppearanceLightNavigationBars = !darkTheme
            }
            onDispose {}
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
