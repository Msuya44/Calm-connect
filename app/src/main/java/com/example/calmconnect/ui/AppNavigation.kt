package com.example.calmconnect.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.calmconnect.ui.screens.LandingPage
import com.example.calmconnect.ui.screens.LoginPage
import com.example.calmconnect.ui.screens.RegisterPage

sealed class Screen(val route: String) {
    object Landing : Screen("landing")
    object Login : Screen("login")
    object Register : Screen("register")
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Landing.route) {
        composable(Screen.Landing.route) { LandingPage(navController) }
        composable(Screen.Login.route) { LoginPage(navController) }
        composable(Screen.Register.route) { RegisterPage(navController) }
    }
}
