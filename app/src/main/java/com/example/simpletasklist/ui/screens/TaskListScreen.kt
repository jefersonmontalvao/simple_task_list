package com.example.simpletasklist.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.simpletasklist.ui.viewmodels.TaskListViewModel

@Composable
fun InitTaskScreen(viewModel: TaskListViewModel, navToDetail: (Int) -> Unit) {
    var taskInputText by remember { mutableStateOf("") }

    Scaffold(modifier = Modifier.padding(horizontal = 20.dp)) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            FieldAddTask(
                taskTitle = taskInputText,
                onTaskInputChange = { input ->
                    taskInputText = input
                },
                onAddButtonClick = {
                    viewModel.addTask(taskInputText.trim())
                    taskInputText = ""
                }
            )

            TasksAddedView(viewModel = viewModel, navToDetail = navToDetail)
        }
    }
}

@Composable
fun FieldAddTask (
    taskTitle: String,
    onTaskInputChange: (String) -> Unit,
    onAddButtonClick: () -> Unit
) {
    Column(modifier = Modifier.padding(top = 15.dp)) {
        TextField(
            value = taskTitle,
            onValueChange = onTaskInputChange,
            label = { Text(text = "Digite uma tarefa") },
            modifier = Modifier.fillMaxWidth()
        )


        Spacer(modifier = Modifier.height(14.dp))

        Button(
            onClick = onAddButtonClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Adicionar")
        }
    }
}

@Composable
fun TasksAddedView(viewModel: TaskListViewModel, navToDetail: (Int) -> Unit) {
    val tasksListState = viewModel.taskList.collectAsState()
    val taskList = tasksListState.value

    LazyColumn {
        items(taskList.tasks) { task ->
            TaskItemView(
                taskTitle = task,
                viewModel = viewModel,
                navToDetail = navToDetail
            )
        }
    }
}

@Composable
fun TaskItemView(
    taskTitle: String,
    viewModel: TaskListViewModel,
    navToDetail: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                val taskId = viewModel.taskList.value.tasks.indexOf(taskTitle)
                navToDetail(taskId)
            }
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = "-> $taskTitle",
            fontSize = 20.sp,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = "X",
            color = Color.Red,
            fontSize = 20.sp,
            modifier = Modifier
                .clickable{
                    viewModel.removeTask(taskTitle)
                }
        )

    }
}

