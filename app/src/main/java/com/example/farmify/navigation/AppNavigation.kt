package com.example.farmify.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.farmify.ui.screens.AiAssistantScreen
import com.example.farmify.ui.screens.DashboardScreen
import com.example.farmify.ui.screens.ForumScreen
import com.example.farmify.ui.screens.GuideDetailScreen
import com.example.farmify.ui.screens.LoginScreen
import com.example.farmify.ui.screens.MarketplaceScreen
import com.example.farmify.ui.screens.NutrientPlannerScreen
import com.example.farmify.ui.screens.PlantingGuideScreen
import com.example.farmify.ui.screens.RegisterScreen
import com.example.farmify.ui.screens.SpaceCalculatorScreen
import com.example.farmify.ui.screens.WeatherScreen

object AppRoutes {
    const val LOGIN_SCREEN = "login"
    const val REGISTER_SCREEN = "register"
    const val DASHBOARD_SCREEN = "dashboard"
    const val NUTRIENT_PLANNER_SCREEN = "nutrient_planner"
    const val WEATHER_SCREEN = "weather_screen"
    const val AI_ASSISTANT_SCREEN = "ai_assistant_screen"
    const val SPACE_CALCULATOR_SCREEN = "space_calculator_screen"
    const val PLANTING_GUIDE_SCREEN = "planting_guide_screen"
    const val GUIDE_DETAIL_BASE = "guide_detail_screen"
    const val GUIDE_DETAIL_SCREEN = "$GUIDE_DETAIL_BASE/{topic}"
    const val FORUM_SCREEN = "forum_screen"
    const val MARKETPLACE_SCREEN = "marketplace_screen"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppRoutes.LOGIN_SCREEN) {
        composable(AppRoutes.LOGIN_SCREEN) {
            LoginScreen(navController = navController)
        }
        composable(AppRoutes.REGISTER_SCREEN) {
            RegisterScreen(navController = navController)
        }
        composable(AppRoutes.DASHBOARD_SCREEN) {
            DashboardScreen(navController = navController)
        }
        composable(AppRoutes.NUTRIENT_PLANNER_SCREEN) {
            NutrientPlannerScreen(navController = navController)
        }
        composable(AppRoutes.WEATHER_SCREEN) {
            WeatherScreen(navController = navController)
        }
        composable(AppRoutes.AI_ASSISTANT_SCREEN) {
            AiAssistantScreen(navController = navController)
        }
        composable(AppRoutes.SPACE_CALCULATOR_SCREEN) {
            SpaceCalculatorScreen(navController = navController)
        }

        composable(AppRoutes.PLANTING_GUIDE_SCREEN) {
            PlantingGuideScreen(navController = navController)
        }

        composable(
            route = AppRoutes.GUIDE_DETAIL_SCREEN,
            arguments = listOf(navArgument("topic") {
                type = NavType.StringType
                defaultValue = "Unknown"
            })
        ) { backStackEntry ->
            val topic = backStackEntry.arguments?.getString("topic") ?: "Unknown"
            GuideDetailScreen(navController = navController, topic = topic)
        }
        composable(AppRoutes.FORUM_SCREEN) {
            ForumScreen(navController = navController)
        }
        composable(AppRoutes.MARKETPLACE_SCREEN) {
            MarketplaceScreen(navController = navController)
        }
    }
}