package com.example.simpletasklist.objects

data class TaskList(val tasks: List<String>) {
    fun newTaskListWith(taskTitle: String): TaskList {
        if (taskTitle in tasks) return this
        return TaskList(tasks + taskTitle)
    }

    fun newTaskListWithout(taskTitle: String): TaskList {
        if (taskTitle !in tasks) return this
        return TaskList(tasks - taskTitle)
    }
}