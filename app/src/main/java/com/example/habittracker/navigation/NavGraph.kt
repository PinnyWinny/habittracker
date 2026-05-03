package com.example.habittracker.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.habittracker.models.HabitViewModel
import com.example.habittracker.screens.AddHabitScreen
import com.example.habittracker.screens.HomeScreen
import com.example.habittracker.screens.Screen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val viewModel: HabitViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController, viewModel)
        }

        composable(Screen.AddHabit.route) {
            AddHabitScreen(navController, viewModel)
        }
    }
}