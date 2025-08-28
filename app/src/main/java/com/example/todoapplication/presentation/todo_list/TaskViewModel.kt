package com.example.todoapplication.presentation.todo_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapplication.domain.usecases.TaskUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val useCases: TaskUseCases
) : ViewModel() {

    private val _state = MutableStateFlow(TaskState())
    val state: StateFlow<TaskState> = _state

    init {
        onEvent(TaskEvent.LoadTasks)
    }

    fun onEvent(event: TaskEvent) {
        when (event) {
            is TaskEvent.LoadTasks -> {
                viewModelScope.launch {
                    useCases.getTasks().collectLatest { tasks ->
                        _state.value = _state.value.copy(tasks = tasks, isLoading = false)
                    }
                }
            }
            is TaskEvent.AddTask -> {
                viewModelScope.launch { useCases.addTask(event.task) }
            }
            is TaskEvent.UpdateTask -> {
                viewModelScope.launch { useCases.updateTask(event.task) }
            }
            is TaskEvent.DeleteTask -> {
                viewModelScope.launch { useCases.deleteTask(event.task) }
            }
            is TaskEvent.ToggleTask -> {
                viewModelScope.launch {
                    val updated = event.task.copy(isDone = !event.task.isDone)
                    useCases.updateTask(updated)
                }
            }
        }
    }
}
