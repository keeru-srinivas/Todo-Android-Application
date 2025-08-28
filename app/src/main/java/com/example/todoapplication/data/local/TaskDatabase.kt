package com.example.todoapplication.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.todoapplication.data.local.dao.TaskDao
import com.example.todoapplication.data.local.entity.TaskEntity

/**
 * Room Database that holds the tasks table.
 */
@Database(
    entities = [TaskEntity::class],
    version = 1,
    exportSchema = false
)
abstract class TaskDatabase : RoomDatabase() {
    abstract val taskDao: TaskDao
}
