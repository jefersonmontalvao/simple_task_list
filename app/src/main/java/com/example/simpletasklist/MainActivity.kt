package com.example.simpletasklist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.simpletasklist.data.Repository
import com.example.simpletasklist.ui.navigation.AppNavigation
import com.example.simpletasklist.ui.theme.SimpleTaskListTheme
import com.example.simpletasklist.ui.viewmodels.TaskListViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = Repository(this)
        val viewModel = TaskListViewModel(repository)

        setContent {
            SimpleTaskListTheme {
                AppNavigation(viewModel)
            }

        }
    }
}
