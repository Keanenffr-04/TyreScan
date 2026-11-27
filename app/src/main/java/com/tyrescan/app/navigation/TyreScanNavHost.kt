package com.tyrescan.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tyrescan.app.ui.screens.ConsumerDashboardScreen
import com.tyrescan.app.ui.screens.ModeSelectionScreen
import com.tyrescan.app.ui.screens.ProfessionalDashboardScreen
import com.tyrescan.app.ui.screens.WelcomeScreen

@Composable
fun TyreScanNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.WELCOME) {
        composable(Routes.WELCOME) {
            WelcomeScreen(onGetStarted = { navController.navigate(Routes.MODE_SELECTION) })
        }
        composable(Routes.MODE_SELECTION) {
            ModeSelectionScreen(onModeSelected = { mode -> navController.navigate(mode.route) })
        }
        composable(AppMode.Consumer.route) {
            ConsumerDashboardScreen(onChangeMode = { navController.popBackStack() })
        }
        composable(AppMode.Professional.route) {
            ProfessionalDashboardScreen(onChangeMode = { navController.popBackStack() })
        }
    }
}
