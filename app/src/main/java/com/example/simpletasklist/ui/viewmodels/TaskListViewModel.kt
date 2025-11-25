package com.example.simpletasklist.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.simpletasklist.data.Repository
import com.example.simpletasklist.objects.TaskList
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskListViewModel @Inject constructor(
    private val repository: Repository
): ViewModel() {
    private val _taskListPreferencesKey = repository.getKey("todo_list")

    private val _taskListMutableStateFlow: MutableStateFlow<TaskList> =
        MutableStateFlow(TaskList(emptyList()))
    val taskList: StateFlow<TaskList> = _taskListMutableStateFlow.asStateFlow()

    init {
        viewModelScope.launch {
            _taskListMutableStateFlow.value = getRepositoryTasks()
        }
    }

    private suspend fun getRepositoryTasks(): TaskList {
        val repositoryTaskList = repository.readList(_taskListPreferencesKey).first()
        return TaskList(repositoryTaskList)
    }

    fun removeTask(taskTitle: String) {
        if (taskTitle in taskList.value.tasks) {
            _taskListMutableStateFlow.update { it.newTaskListWithout(taskTitle) }
        }
        viewModelScope.launch { saveTasks() }
    }

    fun addTask(taskTitle: String) {
        if (taskTitle.isBlank()) return
        _taskListMutableStateFlow.update { it.newTaskListWith(taskTitle) }
        viewModelScope.launch { saveTasks() }
    }

    private suspend fun saveTasks() {
            repository.writeList(
                stringList = taskList.value.tasks,
                key = _taskListPreferencesKey
            )
    }

}