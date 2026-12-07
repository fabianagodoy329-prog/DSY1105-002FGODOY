package com.example.fabiana_godoy_modoguardian.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = InsercodePrimary,
    secondary = InsercodeSecondary,
    background = InsercodeBackground,
    surface = InsercodeSurface,
    surfaceVariant = InsercodeSurfaceVariant,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = InsercodeTextPrimary,
    onSurface = InsercodeTextPrimary,
    error = InsercodeCritical
)

@Composable
fun Fabiana_Godoy_modoguardianTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
