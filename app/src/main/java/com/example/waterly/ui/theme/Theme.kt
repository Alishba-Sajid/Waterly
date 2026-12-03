package com.example.waterly.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = PrimaryBlue,
    onPrimary = White,

    secondary = DarkBlue,
    onSecondary = White,

    tertiary = LightBlue,
    onTertiary = DarkBlue,

    background = BackgroundBlue,
    onBackground = TextPrimary,

    surface = White,
    onSurface = TextPrimary,

    surfaceVariant = LightBlue,
    onSurfaceVariant = TextSecondary,

    outline = BorderBlue
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkBackground,

    secondary = LightBlue,
    onSecondary = DarkBackground,

    tertiary = PrimaryBlue,
    onTertiary = White,

    background = DarkBackground,
    onBackground = DarkText,

    surface = DarkSurface,
    onSurface = DarkText,

    surfaceVariant = DarkBackground,
    onSurfaceVariant = LightBlue,

    outline = TextSecondary
)

@Composable
fun WaterlyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
