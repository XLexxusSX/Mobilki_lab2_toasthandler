package com.example.toasthandler.ui.compose

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun ToastHandlerApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "menu"
    ) {
        composable("menu") {
            MenuScreen(
                onToastClick = { navController.navigate("toast") },
                onLoggingClick = { navController.navigate("logging") },
                onAttributesClick = { navController.navigate("attributes") }
            )
        }

        composable("toast") {
            ToastHandlerScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable("logging") {
            LoggingScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable("attributes") {
            AttributesScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}