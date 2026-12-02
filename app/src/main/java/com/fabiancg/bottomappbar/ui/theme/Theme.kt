package com.fabiancg.bottomappbar.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkScheme = darkColorScheme(
    primary = MpazNavy,
    onPrimary = Color.Black,
    primaryContainer = Color(0xFF3B0764),
    onPrimaryContainer = Color(0xFFE9D5FF),
    secondary = MpazGold,
    onSecondary = Color.Black,
    secondaryContainer = MpazGoldLight,
    onSecondaryContainer = Color(0xFF86EFAC),
    tertiary = MpazNavyLight,
    background = Color(0xFF0D0A14),
    onBackground = Color(0xFFEDE9F5),
    surface = Color(0xFF0D0A14),
    onSurface = Color(0xFFEDE9F5),
    surfaceVariant = SurfaceSoft,
    onSurfaceVariant = Color(0xFFA9A1BD),
    surfaceContainer = SurfaceSofter,
    surfaceContainerHigh = SurfaceSoft,
    outline = Outline,
    outlineVariant = Color(0xFF332A4A),
    error = Color(0xFFEF4444),
    onError = Color.White,
    errorContainer = DangerBg,
    onErrorContainer = DangerFg
)

@Composable
fun BottomAppBarTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkScheme,
        typography = Typography,
        content = content
    )
}