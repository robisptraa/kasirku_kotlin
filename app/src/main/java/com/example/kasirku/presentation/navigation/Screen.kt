package com.example.kasirku.presentation.navigation

/**
 * Sealed class defining application navigation routes.
 * Demonstrates OOP sealed hierarchy pattern.
 */
sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Dashboard : Screen("dashboard")
    object Menu : Screen("menu")
    object Pos : Screen("pos")
    object Success : Screen("success/{transactionId}") {
        fun createRoute(transactionId: String) = "success/$transactionId"
    }
    object History : Screen("history")
    object Detail : Screen("detail/{transactionId}") {
        fun createRoute(transactionId: String) = "detail/$transactionId"
    }
}
