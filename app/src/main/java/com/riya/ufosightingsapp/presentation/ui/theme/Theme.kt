package com.riya.ufosightingsapp.presentation.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = ThemeGreen,
    background = BackgroundGray,
    surface = Color.White,
    onPrimary = Color.White,
    onBackground = LabelBlack,
)

@Composable
fun UfoSightingsAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        content = content
    )
}