package com.example.simpletasklist.ui.navigation

sealed class Screen(val route: String) {
    object TaskList : Screen("task_list")

    object TaskDetail : Screen("task_detail/{taskId}") {
        fun createRoute(taskId: Int): String = "task_detail/$taskId"
    }

}