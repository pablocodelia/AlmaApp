package com.example.almaapp.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = CopperTerracotta,
    onPrimary = DesertDarkBg,
    primaryContainer = CopperContainer,
    onPrimaryContainer = TextPrimary,
    secondary = SolarGold,
    onSecondary = DesertDarkBg,
    background = DesertDarkBg,
    onBackground = TextPrimary,
    surface = DesertSurfaceCard,
    onSurface = TextPrimary,
    surfaceVariant = DesertSurfaceVariant,
    onSurfaceVariant = TextSecondary,
    error = AccentError,
    onError = TextPrimary
)

@Composable
fun AlmaAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = DarkColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
