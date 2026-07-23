package com.example.hydrationtracker.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val OnAccent = Color(0xFF00332E)

private val DarkHydrationColorScheme = darkColorScheme(
    primary = Turquoise,
    onPrimary = OnAccent,
    primaryContainer = TurquoiseDark,
    onPrimaryContainer = TurquoiseLight,

    secondary = TurquoiseLight,
    onSecondary = OnAccent,

    background = BackgroundDark,
    onBackground = TextPrimary,

    surface = SurfaceDark,
    onSurface = TextPrimary,

    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = TextSecondary,

    outline = TrackColor
)

@Composable
fun HydrationTrackerTheme(
    // L'app est pensée "dark first" avec accents turquoise,
    // mais on respecte quand même la préférence système si besoin.
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = DarkHydrationColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}
