package com.roque.rueda.kmpgitdashboard.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorPalette = darkColorScheme(
    primary = Color(0xFF89B4FA), // Blue
    secondary = Color(0xFFF38BA8), // Red
    background = Color(0xFF1E1E2E), // Base
    surface = Color(0xFF18125), // Mantle
    onPrimary = Color(0xFFCDD6F4), // Text
    onSecondary = Color(0xFFCDD6F4), // Text
    onBackground = Color(0xFFCDD6F4), // Text
    onSurface = Color(0xFFCDD6F4), // Text
)

private val LightColorPalette = lightColorScheme(
    primary = Color(0xFF1E66F5), // Blue
    secondary = Color(0xFFD20F39), // Red
    background = Color(0xFFEFF1F5), // Base
    surface = Color(0xFFE6E9EF), // Mantle
    onPrimary = Color(0xFF4C4F69), // Text
    onSecondary = Color(0xFF4C4F69), // Text
    onBackground = Color(0xFF4C4F69), // Text
    onSurface = Color(0xFF4C4F69), // Text
)

@Composable
fun KmpGitDashboardTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorPalette
    } else {
        LightColorPalette
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = getTypography(),
        content = content
    )
}
