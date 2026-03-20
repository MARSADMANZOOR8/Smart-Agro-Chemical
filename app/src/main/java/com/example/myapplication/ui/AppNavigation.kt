package com.example.myapplication.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.ui.screens.CEODashboard
import com.example.myapplication.ui.screens.CEOLoginScreen
import com.example.myapplication.ui.screens.LoginChoiceScreen
import com.example.myapplication.ui.screens.SODashboard
import com.example.myapplication.ui.screens.SOLoginScreen
import com.example.myapplication.ui.screens.SplashScreen
import com.example.myapplication.ui.screens.CEOApprovalScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(onSplashFinished = { role ->
                if (role == null) {
                    navController.navigate("login_choice") {
                        popUpTo("splash") { inclusive = true }
                    }
                } else {
                    val dest = if (role == "CEO") "ceo_dashboard" else "so_dashboard"
                    navController.navigate(dest) {
                        popUpTo("splash") { inclusive = true }
                    }
                }
            })
        }
        composable("login_choice") {
            LoginChoiceScreen(
                onCEOClick = { navController.navigate("ceo_login") },
                onSOClick = { navController.navigate("so_login") }
            )
        }
        composable("ceo_login") {
            CEOLoginScreen(onLoginSuccess = {
                navController.navigate("ceo_dashboard") {
                    popUpTo("login_choice") { inclusive = true }
                }
            })
        }
        composable("so_login") {
            SOLoginScreen(onLoginSuccess = {
                navController.navigate("so_dashboard") {
                    popUpTo("login_choice") { inclusive = true }
                }
            })
        }
        composable("ceo_dashboard") {
            CEODashboard(
                onViewApprovals = { navController.navigate("ceo_approvals") }
            )
        }
        composable("so_dashboard") {
            SODashboard()
        }
        composable("ceo_approvals") {
            CEOApprovalScreen(onBack = { navController.popBackStack() })
        }
    }
}
