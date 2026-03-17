package com.elara.luxury.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Cream = Color(0xFFF5F0E8)
val CreamLight = Color(0xFFFAF7F2)
val CreamDark = Color(0xFFEDE5D5)
val Gold = Color(0xFFC9A96E)
val GoldLight = Color(0xFFD4B896)
val GoldDark = Color(0xFF8B6914)
val CharcoalBlack = Color(0xFF1A1A1A)
val DarkGray = Color(0xFF333333)
val MediumGray = Color(0xFF666666)
val LightGray = Color(0xFF999999)
val BorderGray = Color(0xFFE0D8CC)
val White = Color(0xFFFFFFFF)
val SuccessGreen = Color(0xFF4CAF50)
val ErrorRed = Color(0xFFE53935)
val StarYellow = Color(0xFFFFC107)

private val ElaraColorScheme = lightColorScheme(
    primary = Gold,
    onPrimary = White,
    primaryContainer = CreamDark,
    onPrimaryContainer = CharcoalBlack,
    secondary = CharcoalBlack,
    onSecondary = White,
    background = CreamLight,
    onBackground = CharcoalBlack,
    surface = White,
    onSurface = CharcoalBlack,
    surfaceVariant = Cream,
    onSurfaceVariant = MediumGray,
    outline = BorderGray,
    error = ErrorRed,
    onError = White
)

@Composable
fun ElaraTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ElaraColorScheme,
        typography = ElaraTypography,
        content = content
    )
}
