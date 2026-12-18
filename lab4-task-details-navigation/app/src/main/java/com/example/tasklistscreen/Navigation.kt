package com.example.tasklistscreen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

/**
 * Route definitions and builders for [AppNavigation].
 */
object Routes {
    const val TASK_LIST = "task_list"
    const val TASK_ID_ARG = "taskId"
    const val TASK_DETAILS = "task_details/{$TASK_ID_ARG}"

    /** Builds a concrete details route such as `"task_details/3"`. */
    fun taskDetails(taskId: Int): String = "task_details/$taskId"
}

/**
 * Requirement 2: Top-level navigation graph connecting [TaskListScreen] and [TaskDetailsScreen].
 *
 * - Instantiates `navController` via `rememberNavController()`.
 * - Keeps `NavController` confined to `NavHost` and passes lambda callbacks
 *   (`onTaskClick`, `onBack`) to screens for clean separation of concerns.
 * - Uses `launchSingleTop = true` on detail navigation and checks `previousBackStackEntry`
 *   before popping to avoid duplicate stack entries or empty back stacks on rapid double-taps.
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val tasks = remember { createSampleTasks().toMutableStateList() }

    NavHost(
        navController = navController,
        startDestination = Routes.TASK_LIST
    ) {
        composable(route = Routes.TASK_LIST) {
            TaskListScreen(
                tasks = tasks,
                onTaskClick = { selectedTask ->
                    navController.navigate(Routes.taskDetails(selectedTask.id)) {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(
            route = Routes.TASK_DETAILS,
            arguments = listOf(
                navArgument(Routes.TASK_ID_ARG) {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getInt(Routes.TASK_ID_ARG)
            val selectedTask = tasks.firstOrNull { it.id == taskId }

            if (selectedTask != null) {
                TaskDetailsScreen(
                    task = selectedTask,
                    onBack = {
                        if (navController.previousBackStackEntry != null) {
                            navController.popBackStack()
                        }
                    }
                )
            }
        }
    }
}
