package com.example.todoapplication.data.mapper

import com.example.todoapplication.data.local.entity.TaskEntity
import com.example.todoapplication.domain.model.Task

/**
 * Mapper functions to convert between Entity (DB) and Domain (business model).
 */

fun TaskEntity.toDomain(): Task = Task(
    id = id,
    title = title,
    description = description,
    isDone = isDone,
    createdAt = createdAt,
    deadline = deadline
)

fun Task.toEntity(): TaskEntity = TaskEntity(
    id = id,
    title = title,
    description = description,
    isDone = isDone,
    createdAt = createdAt,
    deadline = deadline
)
