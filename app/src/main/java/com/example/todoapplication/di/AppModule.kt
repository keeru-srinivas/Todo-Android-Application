package com.example.todoapplication.di

import android.app.Application
import androidx.room.Room
import com.example.todoapplication.data.local.TaskDatabase
import com.example.todoapplication.data.repository.TaskRepositoryImpl
import com.example.todoapplication.domain.repository.TaskRepository
import com.example.todoapplication.domain.usecases.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * This module provides dependencies like:
 * - Database
 * - Repository
 * - UseCases
 */
@Module
@InstallIn(SingletonComponent::class) // Lives as long as app
object AppModule {

    // Provide Room Database
    @Provides
    @Singleton
    fun provideDatabase(app: Application): TaskDatabase =
        Room.databaseBuilder(
            app,
            TaskDatabase::class.java,
            "task_db"
        ).build()

    // Provide Repository
    @Provides
    @Singleton
    fun provideTaskRepository(db: TaskDatabase): TaskRepository =
        TaskRepositoryImpl(db.taskDao)

    // Provide UseCases (all bundled in one container)
    @Provides
    @Singleton
    fun provideTaskUseCases(repository: TaskRepository): TaskUseCases =
        TaskUseCases(
            getTasks = GetTasksUseCase(repository),
            getTaskById = GetTaskByIdUseCase(repository),
            addTask = AddTaskUseCase(repository),
            updateTask = UpdateTaskUseCase(repository),
            deleteTask = DeleteTaskUseCase(repository)
        )
}
