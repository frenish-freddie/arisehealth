package com.mrprince.arise.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val AriseColorScheme = lightColorScheme(
    primary = AriseCardDark,
    onPrimary = AriseWhite,
    primaryContainer = AriseAccentLime,
    onPrimaryContainer = AriseCardDark,
    secondary = AriseAccentLime,
    onSecondary = AriseCardDark,
    background = AriseBackground,
    onBackground = AriseCardDark,
    surface = AriseWhite,
    onSurface = AriseCardDark,
    surfaceVariant = AriseSurfaceMuted,
    onSurfaceVariant = AriseTextSecondary,
    outline = AriseBorderSubtle
)

@Composable
fun AriseTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AriseColorScheme,
        typography = Typography,
        content = content
    )
}
