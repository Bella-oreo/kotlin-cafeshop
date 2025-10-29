package com.example.cafeshop.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// 🌙 Dark Mode
private val DarkColorScheme = darkColorScheme(
    primary = CoffeeBrown,
    secondary = LatteBeige,
    background = EspressoDark,
    surface = EspressoDark,
    onPrimary = Color.White,
    onSecondary = Color.Black
)

// ☀️ Light Mode
private val LightColorScheme = lightColorScheme(
    primary = CoffeeBrown,
    secondary = LatteBeige,
    background = LatteBeige,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = CoffeeBrown
)

@Composable
fun CafeShopTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
