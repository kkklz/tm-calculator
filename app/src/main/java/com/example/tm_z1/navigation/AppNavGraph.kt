package com.example.tm_z1.navigation

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.tm_z1.domain.CalcMode
import com.example.tm_z1.ui.screens.AboutScreen
import com.example.tm_z1.ui.screens.CalculatorScreen
import com.example.tm_z1.ui.screens.StartScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val activity = LocalContext.current as? Activity

    NavHost(
        navController = navController,
        startDestination = Screen.Start.route
    ) {
        composable(Screen.Start.route) {
            StartScreen(
                onSimple = { navController.navigate(Screen.Calculator.buildRoute(CalcMode.SIMPLE)) },
                onAdvanced = { navController.navigate(Screen.Calculator.buildRoute(CalcMode.ADVANCED)) },
                onAbout = { navController.navigate(Screen.About.route) },
                onExit = { activity?.finish() }
            )
        }

        composable(
            route = Screen.Calculator.route,
            arguments = listOf(navArgument(Screen.Calculator.ARG_MODE) { type = NavType.StringType })
        ) { entry ->
            val modeText = entry.arguments?.getString(Screen.Calculator.ARG_MODE)
            val mode = if (modeText == "advanced") CalcMode.ADVANCED else CalcMode.SIMPLE

            CalculatorScreen(
                mode = mode,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.About.route) {
            AboutScreen(onBack = { navController.popBackStack() })
        }
    }
}