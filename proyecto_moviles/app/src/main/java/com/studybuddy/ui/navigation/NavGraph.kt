package com.studybuddy.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.studybuddy.ui.screens.auth.LoginScreen
import com.studybuddy.ui.screens.auth.RegisterScreen
import com.studybuddy.ui.screens.calendar.CalendarScreen
import com.studybuddy.ui.screens.dashboard.DashboardScreen
import com.studybuddy.ui.screens.statistics.StatisticsScreen
import com.studybuddy.ui.screens.subjects.SubjectsScreen
import com.studybuddy.ui.screens.tasks.CreateTaskScreen
import com.studybuddy.ui.screens.tasks.TaskDetailScreen

/**
 * Configuración central de navegación de la aplicación.
 */
@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: String = Screen.Login.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        // Auth Flow
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }
        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route)
                }
            )
        }

        // Main App Flow (Bottom Nav targets)
        composable(Screen.Dashboard.route) {
            DashboardScreen()
        }
        composable(Screen.Subjects.route) {
            SubjectsScreen()
        }
        composable(Screen.Calendar.route) {
            CalendarScreen()
        }
        composable(Screen.Statistics.route) {
            StatisticsScreen()
        }

        // Details
        composable(Screen.CreateTask.route) {
            CreateTaskScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TaskDetail.route) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId")?.toIntOrNull() ?: 0
            TaskDetailScreen(taskId = taskId, onBack = { navController.popBackStack() })
        }
    }
}