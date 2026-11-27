package com.tyrescan.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val TyreScanColorScheme = darkColorScheme(
    primary = AccentOrange,
    onPrimary = Charcoal,
    background = Charcoal,
    onBackground = TextWhite,
    surface = CharcoalSurface,
    onSurface = TextWhite,
    surfaceVariant = CharcoalSurfaceHigh,
    onSurfaceVariant = TextMuted,
    error = StatusRed,
)

@Composable
fun TyreScanTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TyreScanColorScheme,
        typography = TyreScanTypography,
        content = content,
    )
}
