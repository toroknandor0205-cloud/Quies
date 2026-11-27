package com.quies.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val QuiesDarkColorScheme = darkColorScheme(
    primary = Color(0xFF7DD3FC),
    onPrimary = Color(0xFF0A0A12),
    secondary = Color(0xFFA78BFA),
    onSecondary = Color(0xFF0A0A12),
    background = Color(0xFF0A0A12),
    onBackground = Color(0xFFF8FAFC),
    surface = Color(0xFF12121A),
    onSurface = Color(0xFFF8FAFC),
    surfaceVariant = Color(0xFF1E1E2A),
    onSurfaceVariant = Color(0xFFCBD5E1)
)

@Composable
fun QuiesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = QuiesDarkColorScheme,
        typography = QuiesTypography,
        content = content
    )
}
