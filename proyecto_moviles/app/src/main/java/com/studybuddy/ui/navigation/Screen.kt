package com.studybuddy.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Representa las rutas de navegación de la aplicación.
 */
sealed class Screen(val route: String, val title: String? = null, val icon: ImageVector? = null) {
    // Pantallas principales (Bottom Navigation)
    object Dashboard : Screen("dashboard", "Dashboard", Icons.Default.Dashboard)
    object Subjects : Screen("subjects", "Materias", Icons.Default.List)
    object Calendar : Screen("calendar", "Calendario", Icons.Default.CalendarMonth)
    object Statistics : Screen("statistics", "Estadísticas", Icons.Default.PieChart)

    // Pantallas de Auth
    object Login : Screen("login")
    object Register : Screen("register")

    // Pantallas de detalle/acción
    object CreateTask : Screen("create_task")
    object TaskDetail : Screen("task_detail/{taskId}") {
        fun createRoute(taskId: Int) = "task_detail/$taskId"
    }
}