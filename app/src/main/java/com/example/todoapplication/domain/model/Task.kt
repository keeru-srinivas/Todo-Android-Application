package com.example.todoapplication.domain.model

/**
 * Core business object (Entity).
 * Represents a single task in the To-Do app.
 */
data class Task(
    val id: Long = 0,                      // unique ID
    val title: String,                     // short title
    val description: String? = "",         // optional details
    val isDone: Boolean = false,           // completed or not
    val createdAt: Long = System.currentTimeMillis(), // when task was created
    val deadline: Long? = null             // optional due date
)
