package com.example.zd5_k.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = MarketplaceColors.Orange,
    onPrimary = Color.White,
    background = MarketplaceColors.Background,
    onBackground = MarketplaceColors.Ink,
    surface = MarketplaceColors.Surface,
    onSurface = MarketplaceColors.Ink,
    onSurfaceVariant = MarketplaceColors.Gray
)

private val DarkColors = darkColorScheme(
    primary = MarketplaceColors.Orange,
    onPrimary = Color.White,
    background = MarketplaceColors.BackgroundNight,
    onBackground = MarketplaceColors.InkNight,
    surface = MarketplaceColors.SurfaceNight,
    onSurface = MarketplaceColors.InkNight,
    onSurfaceVariant = MarketplaceColors.GrayNight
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
fun MarketplaceTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        shapes = SquareShapes,
        content = content
    )
}
