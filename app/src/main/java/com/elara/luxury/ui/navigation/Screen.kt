package com.elara.luxury.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Home : Screen("home")
    object ProductDetail : Screen("product_detail/{productId}") {
        fun createRoute(productId: Int) = "product_detail/$productId"
    }
    object Search : Screen("search")
    object Categories : Screen("categories")
    object Cart : Screen("cart")
    object Checkout : Screen("checkout")
    object Payment : Screen("payment")
    object OrderSuccess : Screen("order_success")
    object Wishlist : Screen("wishlist")
    object Profile : Screen("profile")
    object OrderHistory : Screen("order_history")
    object Settings : Screen("settings")
}

val bottomNavScreens = listOf(
    Screen.Home,
    Screen.Search,
    Screen.Wishlist,
    Screen.Cart,
    Screen.Profile
)
