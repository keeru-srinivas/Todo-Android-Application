package com.example.todoapplication.data.repository

import com.example.todoapplication.data.local.dao.TaskDao
import com.example.todoapplication.data.mapper.toDomain
import com.example.todoapplication.data.mapper.toEntity
import com.example.todoapplication.domain.model.Task
import com.example.todoapplication.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Implementation of the repository contract from the Domain layer.
 * Uses Room (TaskDao) as the data source.
 */
class TaskRepositoryImpl(
    private val dao: TaskDao
) : TaskRepository {

    override fun getTasks(): Flow<List<Task>> =
        dao.getTasks().map { entities -> entities.map { it.toDomain() } }

    override fun getTaskById(id: Long): Flow<Task?> =
        dao.getTaskById(id).map { it?.toDomain() }

    override suspend fun insertTask(task: Task) =
        dao.insertTask(task.toEntity())

    override suspend fun updateTask(task: Task) =
        dao.updateTask(task.toEntity())

    override suspend fun deleteTask(task: Task) =
        dao.deleteTask(task.toEntity())
}
