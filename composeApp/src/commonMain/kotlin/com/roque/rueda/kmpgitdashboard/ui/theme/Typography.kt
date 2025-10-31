package com.roque.rueda.kmpgitdashboard.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily

@Composable
expect fun appFontFamily(): FontFamily

@Composable
fun getTypography(): Typography {
    val fontFamily = appFontFamily()
    return Typography(
        displayLarge = androidx.compose.ui.text.TextStyle(fontFamily = fontFamily),
        displayMedium = androidx.compose.ui.text.TextStyle(fontFamily = fontFamily),
        displaySmall = androidx.compose.ui.text.TextStyle(fontFamily = fontFamily),
        headlineLarge = androidx.compose.ui.text.TextStyle(fontFamily = fontFamily),
        headlineMedium = androidx.compose.ui.text.TextStyle(fontFamily = fontFamily),
        headlineSmall = androidx.compose.ui.text.TextStyle(fontFamily = fontFamily),
        titleLarge = androidx.compose.ui.text.TextStyle(fontFamily = fontFamily),
        titleMedium = androidx.compose.ui.text.TextStyle(fontFamily = fontFamily),
        titleSmall = androidx.compose.ui.text.TextStyle(fontFamily = fontFamily),
        bodyLarge = androidx.compose.ui.text.TextStyle(fontFamily = fontFamily),
        bodyMedium = androidx.compose.ui.text.TextStyle(fontFamily = fontFamily),
        bodySmall = androidx.compose.ui.text.TextStyle(fontFamily = fontFamily),
        labelLarge = androidx.compose.ui.text.TextStyle(fontFamily = fontFamily),
        labelMedium = androidx.compose.ui.text.TextStyle(fontFamily = fontFamily),
        labelSmall = androidx.compose.ui.text.TextStyle(fontFamily = fontFamily)
    )
}
