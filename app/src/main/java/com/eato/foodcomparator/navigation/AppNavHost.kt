package com.eato.foodcomparator.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.eato.foodcomparator.ui.screens.DetailScreen
import com.eato.foodcomparator.ui.screens.HomeScreen
import com.eato.foodcomparator.ui.screens.OrderConfirmationScreen
import com.eato.foodcomparator.ui.screens.PlaceholderScreen
import com.eato.foodcomparator.ui.screens.ResultsScreen
import com.eato.foodcomparator.ui.screens.AIRecommendationsScreen
import com.eato.foodcomparator.ui.screens.AnalyticsScreen
import com.eato.foodcomparator.ui.screens.auth.LoginScreen
import com.eato.foodcomparator.ui.screens.auth.SignUpScreen
import com.eato.foodcomparator.viewmodel.FoodViewModel
import com.eato.foodcomparator.viewmodel.AuthViewModel
import com.eato.foodcomparator.viewmodel.AIViewModel

object Routes {
    const val LOGIN = "login"
    const val SIGNUP = "signup"
    const val HOME = "home"
    const val RESULTS = "results"
    const val DETAIL = "detail/{foodId}"
    const val PLACEHOLDER = "placeholder"
    const val ORDER_CONFIRMATION = "order_confirmation/{platform}/{foodName}/{price}"
    const val AI_RECOMMENDATIONS = "ai_recommendations"
    const val ANALYTICS = "analytics"

    fun detailRoute(foodId: String) = "detail/$foodId"
    fun orderConfirmationRoute(platform: String, foodName: String, price: Double) = 
        "order_confirmation/$platform/${foodName.replace("/", "%2F")}/$price"
}

@Composable
fun AppNavHost(navController: NavHostController) {
    val foodViewModel: FoodViewModel = viewModel()
    val authViewModel: AuthViewModel = viewModel()
    val aiViewModel: AIViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = if (authViewModel.userSession.value.isLoggedIn) Routes.HOME else Routes.LOGIN
    ) {
        // Authentication Screens
        composable(Routes.LOGIN) {
            LoginScreen(
                authViewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToSignUp = {
                    navController.navigate(Routes.SIGNUP)
                }
            )
        }

        composable(Routes.SIGNUP) {
            SignUpScreen(
                authViewModel = authViewModel,
                onSignUpSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        // Main App Screens
        composable(Routes.HOME) {
            HomeScreen(
                viewModel = foodViewModel,
                authViewModel = authViewModel,
                onNavigateToResults = { navController.navigate(Routes.RESULTS) },
                onNavigateToPlaceholder = { navController.navigate(Routes.PLACEHOLDER) },
                onNavigateToAIRecommendations = { navController.navigate(Routes.AI_RECOMMENDATIONS) },
                onNavigateToAnalytics = { navController.navigate(Routes.ANALYTICS) }
            )
        }

        composable(Routes.RESULTS) {
            ResultsScreen(
                viewModel = foodViewModel,
                onNavigateToDetail = { foodId ->
                    navController.navigate(Routes.detailRoute(foodId))
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Routes.DETAIL) { backStackEntry ->
            val foodId = backStackEntry.arguments?.getString("foodId") ?: ""
            DetailScreen(
                foodId = foodId,
                viewModel = foodViewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToOrderConfirmation = { platform, foodName, price ->
                    navController.navigate(Routes.orderConfirmationRoute(platform, foodName, price))
                }
            )
        }

        composable(Routes.PLACEHOLDER) {
            PlaceholderScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToFoodDetail = { searchQuery ->
                    // Set search query and navigate to results
                    foodViewModel.onSearchQueryChanged(searchQuery.replace("_", " "))
                    foodViewModel.searchFoods()
                    navController.navigate(Routes.RESULTS) {
                        popUpTo(Routes.HOME)
                    }
                },
                onNavigateToOrderConfirmation = { platform, foodName, price ->
                    navController.navigate(Routes.orderConfirmationRoute(platform, foodName, price))
                }
            )
        }

        // AI & Analytics Screens
        composable(Routes.AI_RECOMMENDATIONS) {
            AIRecommendationsScreen(
                aiViewModel = aiViewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToFoodDetail = { foodId ->
                    navController.navigate(Routes.detailRoute(foodId))
                }
            )
        }

        composable(Routes.ANALYTICS) {
            AnalyticsScreen(
                aiViewModel = aiViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Routes.ORDER_CONFIRMATION) { backStackEntry ->
            val platform = backStackEntry.arguments?.getString("platform") ?: ""
            val foodName = backStackEntry.arguments?.getString("foodName")?.replace("%2F", "/") ?: ""
            val price = backStackEntry.arguments?.getString("price")?.toDoubleOrNull() ?: 0.0
            OrderConfirmationScreen(
                platform = platform,
                foodName = foodName,
                price = price,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToApp = { 
                    // In a real app, this would open the external app
                    // For now, just navigate back to home
                    navController.popBackStack(Routes.HOME, false)
                }
            )
        }
    }
}
