package com.example.cafeshop.ui.theme.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.core.view.WindowCompat
import androidx.navigation.compose.rememberNavController
import com.example.cafeshop.navigation.AppNavHost
import com.example.cafeshop.ui.theme.CafeShopTheme
import com.google.accompanist.systemuicontroller.rememberSystemUiController


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Makes app edge-to-edge (status bar + navigation bar transparent)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent {
            CafeShopTheme {
                val navController = rememberNavController()
                val systemUiController = rememberSystemUiController()
                val darkTheme = isSystemInDarkTheme()

                // Customize status bar & navigation bar colors
                SideEffect {
                    systemUiController.setSystemBarsColor(
                        color = if (darkTheme) Color(0xFF2C1810) else Color(0xFF4B2E05),
                        darkIcons = !darkTheme
                    )
                }

                Surface(
                    modifier = Modifier,
                    color = Color.Transparent // background handled by each screen
                ) {
                    AppNavHost(navController = navController)
                }
            }
        }
    }
}
