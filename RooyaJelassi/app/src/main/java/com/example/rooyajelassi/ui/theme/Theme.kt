package com.example.rooyajelassi.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme


private val LightColors = lightColorScheme(
    primary = MediterraneanBlue,
    onPrimary = Pearl,
    secondary = Clay,
    onSecondary = Pearl,
    background = Sand,
    onBackground = MediterraneanBlue,
    surface = Pearl,
    onSurface = MediterraneanBlue,
    surfaceVariant = Sand,
    onSurfaceVariant = Stone,
    error = ErrorRed
)

private val DarkColors = darkColorScheme(
    primary = MediterraneanBlueLight,
    onPrimary = Pearl,
    secondary = Clay,
    onSecondary = Pearl,
    background = MediterraneanBlue,
    onBackground = Pearl,
    surface = MediterraneanBlueLight,
    onSurface = Pearl,
    surfaceVariant = MediterraneanBlue,
    onSurfaceVariant = Pearl,
    error = ErrorRed
)




@Composable
fun YourAppTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        typography = AppTypography,
        content = content
    )
}