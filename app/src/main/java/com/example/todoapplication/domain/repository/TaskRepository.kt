package com.example.todoapplication.domain.repository

import com.example.todoapplication.domain.model.Task
import kotlinx.coroutines.flow.Flow

/**
 * Contract that defines how we interact with tasks.
 * Presentation layer will use this, without caring about DB or API.
 */
interface TaskRepository {
    fun getTasks(): Flow<List<Task>>
    fun getTaskById(id: Long): Flow<Task?>
    suspend fun insertTask(task: Task)
    suspend fun updateTask(task: Task)
    suspend fun deleteTask(task: Task)
}
