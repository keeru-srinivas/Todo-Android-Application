package com.example.todoapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Database representation of a Task.
 * This is how tasks are stored inside Room.
 */
@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String?,
    val isDone: Boolean,
    val createdAt: Long,
    val deadline: Long?
)
