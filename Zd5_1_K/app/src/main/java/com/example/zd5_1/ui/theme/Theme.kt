package com.example.zd5_1.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = CollegeBlue,
    onPrimary = Color.White,
    background = CollegeBackground,
    onBackground = CollegeInk,
    surface = CollegeSurface,
    onSurface = CollegeInk,
    onSurfaceVariant = CollegeGray
)

private val DarkColors = darkColorScheme(
    primary = CollegeBlue,
    onPrimary = Color.White,
    background = CollegeBackgroundNight,
    onBackground = CollegeInkNight,
    surface = CollegeSurfaceNight,
    onSurface = CollegeInkNight,
    onSurfaceVariant = CollegeGrayNight
)

// Прямые углы: приложение без скруглений.
private val SquareShapes = Shapes(
    extraSmall = RoundedCornerShape(0.dp),
    small = RoundedCornerShape(0.dp),
    medium = RoundedCornerShape(0.dp),
    large = RoundedCornerShape(0.dp),
    extraLarge = RoundedCornerShape(0.dp)
)

@Composable
fun CollegeCatalogTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        shapes = SquareShapes,
        content = content
    )
}
