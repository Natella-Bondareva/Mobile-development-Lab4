package com.example.myapplicationlab1.ui.screens.main

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplicationlab1.ui.screens.subScreens.PredictionDetailsScreen
import com.example.myapplicationlab1.ui.screens.subScreens.PredictionMainScreen

@Composable
fun FirstScreen() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "prediction_main"
    ) {
        composable("prediction_main") {
            PredictionMainScreen(
                onNext = { navController.navigate("prediction_details") }
            )
        }

        composable("prediction_details") {
            PredictionDetailsScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}

