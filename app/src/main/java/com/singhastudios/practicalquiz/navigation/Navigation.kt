package com.singhastudios.practicalquiz.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.singhastudios.practicalquiz.screens.HomeScreen
import com.singhastudios.practicalquiz.screens.LoginScreen
import com.singhastudios.practicalquiz.screens.RegisterScreen

@Composable
fun Navigation(modifier: Modifier = Modifier) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(navController)
        }

        composable("register") {
            RegisterScreen(navController)
        }

        composable(
            route = "home/{username}",
            arguments = listOf(
                navArgument("username") {
                    type = NavType.StringType
                }
            )
        ) {

            val username =
                it.arguments?.getString("username") ?: ""

            HomeScreen(
                navController = navController,
                username = username
            )
        }
    }
}