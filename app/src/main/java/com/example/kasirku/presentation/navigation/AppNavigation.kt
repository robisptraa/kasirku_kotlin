package com.example.kasirku.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.kasirku.presentation.screen.dashboard.DashboardScreen
import com.example.kasirku.presentation.screen.detail.TransactionDetailScreen
import com.example.kasirku.presentation.screen.history.TransactionHistoryScreen
import com.example.kasirku.presentation.screen.login.LoginScreen
import com.example.kasirku.presentation.screen.pos.PosScreen
import com.example.kasirku.presentation.screen.product.ProductListScreen
import com.example.kasirku.presentation.screen.splash.SplashScreen
import com.example.kasirku.presentation.screen.success.TransactionSuccessScreen
import com.example.kasirku.presentation.viewmodel.DashboardViewModel
import com.example.kasirku.presentation.viewmodel.DetailViewModel
import com.example.kasirku.presentation.viewmodel.HistoryViewModel
import com.example.kasirku.presentation.viewmodel.LoginViewModel
import com.example.kasirku.presentation.viewmodel.MenuViewModel
import com.example.kasirku.presentation.viewmodel.PosViewModel

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    // Shared ViewModels for navigation graph
    val loginViewModel: LoginViewModel = viewModel()
    val dashboardViewModel: DashboardViewModel = viewModel()
    val menuViewModel: MenuViewModel = viewModel()
    val posViewModel: PosViewModel = viewModel()
    val historyViewModel: HistoryViewModel = viewModel()
    val detailViewModel: DetailViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        // Splash Screen
        composable(Screen.Splash.route) {
            SplashScreen(
                onSplashFinished = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        // Login Screen
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = loginViewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // Dashboard Screen
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                viewModel = dashboardViewModel,
                onNavigateToPos = { navController.navigate(Screen.Pos.route) },
                onNavigateToMenu = { navController.navigate(Screen.Menu.route) },
                onNavigateToHistory = { navController.navigate(Screen.History.route) },
                onNavigateToDetail = { txId -> navController.navigate(Screen.Detail.createRoute(txId)) },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Dashboard.route) { inclusive = true }
                    }
                }
            )
        }

        // Product Menu Screen
        composable(Screen.Menu.route) {
            ProductListScreen(
                viewModel = menuViewModel,
                onNavigateBack = { navController.popBackStack() },
                onAddToCart = { product ->
                    posViewModel.addToCart(product)
                    navController.navigate(Screen.Pos.route)
                }
            )
        }

        // POS Transaction Screen
        composable(Screen.Pos.route) {
            PosScreen(
                viewModel = posViewModel,
                onNavigateBack = { navController.popBackStack() },
                onTransactionSuccess = { txId ->
                    dashboardViewModel.loadDashboardData()
                    navController.navigate(Screen.Success.createRoute(txId)) {
                        popUpTo(Screen.Pos.route) { inclusive = true }
                    }
                }
            )
        }

        // Transaction Success / Receipt Screen
        composable(
            route = Screen.Success.route,
            arguments = listOf(navArgument("transactionId") { type = NavType.StringType })
        ) {
            TransactionSuccessScreen(
                viewModel = posViewModel,
                onNewTransaction = {
                    navController.navigate(Screen.Pos.route) {
                        popUpTo(Screen.Dashboard.route)
                    }
                },
                onViewHistory = {
                    navController.navigate(Screen.History.route) {
                        popUpTo(Screen.Dashboard.route)
                    }
                },
                onBackToDashboard = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Dashboard.route) { inclusive = true }
                    }
                }
            )
        }

        // Transaction History Screen
        composable(Screen.History.route) {
            TransactionHistoryScreen(
                viewModel = historyViewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDetail = { txId ->
                    navController.navigate(Screen.Detail.createRoute(txId))
                }
            )
        }

        // Transaction Detail Screen
        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("transactionId") { type = NavType.StringType })
        ) { backStackEntry ->
            val txId = backStackEntry.arguments?.getString("transactionId") ?: ""
            TransactionDetailScreen(
                transactionId = txId,
                viewModel = detailViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
