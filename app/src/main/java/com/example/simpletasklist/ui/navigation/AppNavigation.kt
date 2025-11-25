package com.example.simpletasklist.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.simpletasklist.ui.screens.InitTaskScreen
import com.example.simpletasklist.ui.screens.TaskDetailScreen
import com.example.simpletasklist.ui.viewmodels.TaskListViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.TaskList.route
    ) {
        composable(route = Screen.TaskList.route) {
        val viewModel: TaskListViewModel = hiltViewModel()

            InitTaskScreen(
                viewModel = viewModel,
                navToDetail = { taskId ->
                    navController.navigate(Screen.TaskDetail.createRoute(taskId))
                }
            )
        }

        composable(route = Screen.TaskDetail.route) { backStackEntry ->
            val taskId: Int = backStackEntry.arguments?.getString("taskId")?.toInt() ?: -1

            TaskDetailScreen(taskId)
        }
    }
}