package com.example.cafeshop.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.cafeshop.ui.about.AboutUsScreen
import com.example.cafeshop.ui.checkout.CheckoutScreen
import com.example.cafeshop.ui.contact.ContactUsScreen
import com.example.cafeshop.ui.dashboard.DashboardScreen
import com.example.cafeshop.ui.deliverypage.DeliveryScreen
import com.example.cafeshop.ui.menu.MenuScreen
import com.example.cafeshop.ui.orderpage.OrderScreen
import com.example.cafeshop.ui.profilepage.ProfileScreen
import com.example.cafeshop.ui.theme.screens.SplashScreen

@Composable
fun AppNavHost(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        // 🟤 Splash Screen
        composable(Routes.SPLASH) {
            SplashScreen(
                onStartClick = {
                    // Navigate to dashboard and clear splash from back stack
                    navController.navigate(Routes.DASHBOARD) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        // 🟤 Dashboard
        composable(Routes.DASHBOARD) {
            DashboardScreen(navController = navController)
        }

        // 🟤 Contact Us
        composable(Routes.CONTACT) {
            ContactUsScreen(navController = navController)
        }

        // 🟤 About Us
        composable(Routes.ABOUT) {
            AboutUsScreen(navController = navController)
        }

        // 🟤 Profile
        composable(Routes.PROFILE) {
            ProfileScreen(navController = navController)
        }

        // 🟤 Orders
        composable(Routes.ORDER) {
            OrderScreen(navController = navController)
        }

        // 🟤 Checkout
        composable(Routes.CHECKOUT) {
            CheckoutScreen(navController = navController)
        }

        // 🟤 Delivery
        composable(Routes.DELIVERY) {
            DeliveryScreen(navController = navController)
        }

        // 🟤 Menu
        composable(Routes.MENU) {
            MenuScreen(navController = navController)
        }
    }
}
