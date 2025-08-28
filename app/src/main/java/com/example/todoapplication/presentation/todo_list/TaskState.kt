package com.example.todoapplication.presentation.todo_list

import com.example.todoapplication.domain.model.Task

data class TaskState(
    val tasks: List<Task> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
