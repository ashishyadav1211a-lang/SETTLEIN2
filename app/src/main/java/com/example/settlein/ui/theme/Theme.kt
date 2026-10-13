package com.example.settlein.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = SettleInBluePrimary,
    onPrimary = Color.White,
    primaryContainer = SettleInBlueContainer,
    onPrimaryContainer = SettleInBlueDark,
    secondary = SettleInPurplePrimary,
    onSecondary = Color.White,
    secondaryContainer = SettleInPurpleLight,
    background = SettleInBackground,
    onBackground = SettleInTextPrimary,
    surface = SettleInSurface,
    onSurface = SettleInTextPrimary,
    surfaceVariant = SettleInBlueLight,
    onSurfaceVariant = SettleInTextSecondary,
    outline = SettleInBorder
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF78A0FF),
    onPrimary = Color(0xFF002B73),
    primaryContainer = Color(0xFF0040A0),
    onPrimaryContainer = Color(0xFFD8E2FF),
    secondary = Color(0xFFC4C0FF),
    onSecondary = Color(0xFF2C2A78),
    background = Color(0xFF0F172A),
    onBackground = Color(0xFFF8FAFC),
    surface = Color(0xFF1E293B),
    onSurface = Color(0xFFF8FAFC),
    outline = Color(0xFF334155)
)

@Composable
fun SETTLEINTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
