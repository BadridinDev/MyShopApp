package com.elara.luxury.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.elara.luxury.ui.splash.SplashScreen
import com.elara.luxury.ui.onboarding.OnboardingScreen
import com.elara.luxury.ui.login.LoginScreen
import com.elara.luxury.ui.home.HomeScreen
import com.elara.luxury.ui.productdetail.ProductDetailScreen
import com.elara.luxury.ui.search.SearchScreen
import com.elara.luxury.ui.categories.CategoriesScreen
import com.elara.luxury.ui.cart.CartScreen
import com.elara.luxury.ui.checkout.CheckoutScreen
import com.elara.luxury.ui.payment.PaymentScreen
import com.elara.luxury.ui.ordersuccess.OrderSuccessScreen
import com.elara.luxury.ui.wishlist.WishlistScreen
import com.elara.luxury.ui.profile.ProfileScreen
import com.elara.luxury.ui.orderhistory.OrderHistoryScreen
import com.elara.luxury.ui.settings.SettingsScreen

@Composable
fun ElaraNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(onNavigate = {
                navController.navigate(Screen.Onboarding.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onGetStarted = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onSignUp = {}
            )
        }
        composable(Screen.Home.route) {
            HomeScreen(
                navController = navController,
                onProductClick = { productId ->
                    navController.navigate(Screen.ProductDetail.createRoute(productId))
                },
                onSearchClick = { navController.navigate(Screen.Search.route) },
                onCartClick = { navController.navigate(Screen.Cart.route) },
                onProfileClick = { navController.navigate(Screen.Profile.route) },
                onWishlistClick = { navController.navigate(Screen.Wishlist.route) },
                onCategoriesClick = { navController.navigate(Screen.Categories.route) }
            )
        }
        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: 0
            ProductDetailScreen(
                productId = productId,
                onBack = { navController.popBackStack() },
                onAddToCart = { navController.navigate(Screen.Cart.route) },
                onBuyNow = { navController.navigate(Screen.Checkout.route) }
            )
        }
        composable(Screen.Search.route) {
            SearchScreen(
                navController = navController,
                onBack = { navController.popBackStack() },
                onProductClick = { productId ->
                    navController.navigate(Screen.ProductDetail.createRoute(productId))
                }
            )
        }
        composable(Screen.Categories.route) {
            CategoriesScreen(
                navController = navController,
                onBack = { navController.popBackStack() },
                onProductClick = { productId ->
                    navController.navigate(Screen.ProductDetail.createRoute(productId))
                }
            )
        }
        composable(Screen.Cart.route) {
            CartScreen(
                navController = navController,
                onBack = { navController.popBackStack() },
                onCheckout = { navController.navigate(Screen.Checkout.route) }
            )
        }
        composable(Screen.Checkout.route) {
            CheckoutScreen(
                onBack = { navController.popBackStack() },
                onPlaceOrder = { navController.navigate(Screen.Payment.route) }
            )
        }
        composable(Screen.Payment.route) {
            PaymentScreen(
                onBack = { navController.popBackStack() },
                onPay = {
                    navController.navigate(Screen.OrderSuccess.route) {
                        popUpTo(Screen.Cart.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.OrderSuccess.route) {
            OrderSuccessScreen(
                onTrackOrder = { navController.navigate(Screen.OrderHistory.route) },
                onContinueShopping = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Wishlist.route) {
            WishlistScreen(
                navController = navController,
                onBack = { navController.popBackStack() },
                onProductClick = { productId ->
                    navController.navigate(Screen.ProductDetail.createRoute(productId))
                }
            )
        }
        composable(Screen.Profile.route) {
            ProfileScreen(
                navController = navController,
                onBack = { navController.popBackStack() },
                onOrderHistory = { navController.navigate(Screen.OrderHistory.route) },
                onSettings = { navController.navigate(Screen.Settings.route) },
                onPlaceOrder = {navController.navigate(Screen.Payment.route)},
                onWishlistClick = {navController.navigate(Screen.Wishlist.route)},
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.OrderHistory.route) {
            OrderHistoryScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Settings.route) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}
