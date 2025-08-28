package com.example.todoapplication.presentation.todo_list

import com.example.todoapplication.domain.model.Task

sealed class TaskEvent {
    object LoadTasks : TaskEvent()
    data class AddTask(val task: Task) : TaskEvent()
    data class UpdateTask(val task: Task) : TaskEvent()
    data class DeleteTask(val task: Task) : TaskEvent()
    data class ToggleTask(val task: Task) : TaskEvent()
}
