package com.bibekbidari.bizora.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val BizoraLightColors = lightColorScheme(
    primary = Brand600,
    onPrimary = Color.White,
    primaryContainer = Brand50,
    onPrimaryContainer = Brand900,
    secondary = Portal900,
    onSecondary = Color.White,
    secondaryContainer = Slate100,
    onSecondaryContainer = Portal900,
    tertiary = Brand500,
    onTertiary = Color.White,
    background = Slate50,
    onBackground = Portal900,
    surface = Color.White,
    onSurface = Portal900,
    surfaceVariant = Slate100,
    onSurfaceVariant = Slate600,
    outline = Slate200,
    error = ErrorRed,
    onError = Color.White,
    errorContainer = ErrorRedBg,
    onErrorContainer = ErrorRed,
)

private val BizoraDarkColors = darkColorScheme(
    primary = Brand500,
    onPrimary = Color.White,
    primaryContainer = Brand900,
    onPrimaryContainer = Brand100,
    secondary = Brand200,
    onSecondary = Portal950,
    background = Portal950,
    onBackground = Slate50,
    surface = Portal900,
    onSurface = Slate50,
    surfaceVariant = Color(0xFF1E293B),
    onSurfaceVariant = Color(0xFFCBD5E1),
    outline = Color(0xFF334155),
    error = ErrorRed,
    onError = Color.White,
)

@Composable
fun BizoraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) BizoraDarkColors else BizoraLightColors
    MaterialTheme(
        colorScheme = colorScheme,
        typography = BizoraTypography,
        shapes = BizoraShapes,
        content = content,
    )
}
