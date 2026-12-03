package com.fjnu.test04.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Secondary = Color(0xFF4A6365)

private val LightColors = lightColorScheme(
    primary = Teal,
    onPrimary = SurfaceWhite,
    primaryContainer = TealContainer,
    onPrimaryContainer = OnTealContainer,
    secondary = Secondary,
    onSecondary = SurfaceWhite,
    secondaryContainer = TealContainer,
    onSecondaryContainer = OnTealContainer,
    tertiary = Teal,
    onTertiary = SurfaceWhite,
    tertiaryContainer = TealContainer,
    onTertiaryContainer = OnTealContainer,
    background = Canvas,
    onBackground = Ink,
    surface = SurfaceWhite,
    onSurface = Ink,
    surfaceVariant = Color(0xFFE7F1F1),
    onSurfaceVariant = Muted,
    outline = Outline,
    outlineVariant = OutlineVariant,
    error = Color(0xFFB3261E),
    onError = SurfaceWhite
)

private val DarkColors = darkColorScheme(
    primary = TealDeep,
    onPrimary = SurfaceWhite,
    primaryContainer = Color(0xFF00363A),
    onPrimaryContainer = Color(0xFFB8ECEF),
    secondary = TealLight,
    onSecondary = Color(0xFF002022),
    secondaryContainer = Color(0xFF00363A),
    onSecondaryContainer = Color(0xFFB8ECEF),
    tertiary = TealLight,
    onTertiary = Color(0xFF002022),
    tertiaryContainer = Color(0xFF00363A),
    onTertiaryContainer = Color(0xFFB8ECEF),
    background = CanvasDark,
    onBackground = OnSurfaceDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = Color(0xFF223435),
    onSurfaceVariant = Color(0xFFB6C9C9),
    outline = Color(0xFF6F8485),
    outlineVariant = OutlineDark,
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005)
)

@Composable
fun Test04Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}
