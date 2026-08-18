package com.thomas.shopnova.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.thomas.shopnova.ui.screens.Home.HomeScreen
import com.thomas.shopnova.ui.screens.auth.LoginScreen
import com.thomas.shopnova.ui.screens.auth.RegisterScreen
import com.thomas.shopnova.ui.screens.intent.intentscreen
import com.thomas.shopnova.ui.screens.onboarding.OnboardingScreen
import com.thomas.shopnova.ui.screens.admin.AdminDashboardScreen
import com.thomas.shopnova.ui.screens.order.UploadOrderScreen
import com.thomas.shopnova.ui.screens.order.ViewOrdersScreen
import com.thomas.shopnova.ui.screens.product.AddProductScreen
import com.thomas.shopnova.ui.screens.product.UpdateProductScreen
import com.thomas.shopnova.ui.screens.product.ViewProductScreen


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_ONBOARDING
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUTE_HOME) {
            HomeScreen(navController)
        }
        composable(ROUTE_LOGIN) {
            LoginScreen(navController)
        }
        composable(ROUTE_REGISTER) {
            RegisterScreen(navController)
        }
        composable(ROUTE_ONBOARDING) {
            OnboardingScreen(navController)
        }
        composable(ROUTE_INTENT) {
            intentscreen(navController)
        }

        composable(ROUTE_ADMIN_DASHBOARD) {
            AdminDashboardScreen(navController)
        }

        composable(ROUTE_UPLOAD_ORDER) {
            UploadOrderScreen(navController)
        }

        composable(ROUTE_VIEW_ORDER) {
            ViewOrdersScreen(navController)
        }

        composable(ROUTE_ADD_PRODUCT) { AddProductScreen(navController) }

        composable(ROUTE_VIEW_PRODUCTS) { ViewProductScreen(navController) }

        composable(
            ROUTE_UPDATE_PRODUCT,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId")!!
            UpdateProductScreen(navController, productId)
        }
    }
}
