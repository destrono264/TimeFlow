package com.personal.timeflow.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColors = darkColorScheme(
    primary = Violet,
    onPrimary = Black,
    primaryContainer = DeepViolet,
    onPrimaryContainer = White,
    secondaryContainer = DeepViolet,
    onSecondaryContainer = White,
    background = Black,
    onBackground = White,
    surface = Black,
    onSurface = White,
    surfaceVariant = MidGray,
    onSurfaceVariant = LightGray,
    surfaceContainer = DarkGray,
)

/** La app usa siempre el tema oscuro, sin colores dinámicos. */
@Composable
fun TimeFlowTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = DarkColors, typography = TimeFlowTypography, content = content)
}
