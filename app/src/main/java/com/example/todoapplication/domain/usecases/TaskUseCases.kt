package com.example.todoapplication.domain.usecases

import com.example.todoapplication.domain.model.Task
import com.example.todoapplication.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow

// Use Case: Get all tasks
class GetTasksUseCase(private val repository: TaskRepository) {
    operator fun invoke(): Flow<List<Task>> = repository.getTasks()
}

// Use Case: Get one task by ID
class GetTaskByIdUseCase(private val repository: TaskRepository) {
    operator fun invoke(id: Long): Flow<Task?> = repository.getTaskById(id)
}

// Use Case: Add a new task
class AddTaskUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(task: Task) = repository.insertTask(task)
}

// Use Case: Update an existing task
class UpdateTaskUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(task: Task) = repository.updateTask(task)
}

// Use Case: Delete a task
class DeleteTaskUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(task: Task) = repository.deleteTask(task)
}

// Container to group all use cases together
data class TaskUseCases(
    val getTasks: GetTasksUseCase,
    val getTaskById: GetTaskByIdUseCase,
    val addTask: AddTaskUseCase,
    val updateTask: UpdateTaskUseCase,
    val deleteTask: DeleteTaskUseCase
)
