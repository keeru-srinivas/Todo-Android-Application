package com.example.todoapplication.presentation.todo_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.todoapplication.domain.model.Task

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskScreen(
    viewModel: TaskViewModel = hiltViewModel()
) {
    val state = viewModel.state.collectAsState().value

    var showDialog by remember { mutableStateOf(false) }
    var newTaskTitle by remember { mutableStateOf("") }
    var newTaskDescription by remember { mutableStateOf("") }
    var newTaskReminder by remember { mutableStateOf("") }

    // 🎨 Pastel Theme colors
    val backgroundColor = Color(0xFFE6F0FA)   // soft blue
    val cardColor = Color(0xFFFDF6F0)        // warm beige/pink
    val accentPink = Color(0xFFFAA2C1)       // pastel pink
    val deleteRed = Color(0xFFD9534F)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "🌸 My To-Do List 🌸",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = Color(0xFF3B3B3B)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = accentPink)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showDialog = true },
                containerColor = accentPink,
                contentColor = Color.White,
                shape = RoundedCornerShape(20.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Task")
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundColor)
                .padding(padding)    // ✅ respect Scaffold
                .padding(16.dp)
        ) {
            if (state.tasks.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No tasks yet 💭", color = Color.Gray, style = MaterialTheme.typography.bodyLarge)
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(state.tasks) { task ->
                        TaskItem(
                            task = task,
                            cardColor = cardColor,
                            accentPink = accentPink,
                            deleteRed = deleteRed,
                            onToggle = { viewModel.onEvent(TaskEvent.ToggleTask(task)) },
                            onDelete = { viewModel.onEvent(TaskEvent.DeleteTask(task)) }
                        )
                    }
                }
            }
        }
    }

    // 🎨 Cute Add Task Dialog with Title, Description, Reminder
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            containerColor = cardColor,
            shape = RoundedCornerShape(24.dp),
            title = {
                Text("✨ Add a New Task ✨", fontWeight = FontWeight.Bold, color = accentPink)
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = newTaskTitle,
                        onValueChange = { newTaskTitle = it },
                        placeholder = { Text("Enter task title...") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = accentPink,
                            cursorColor = accentPink
                        )
                    )
                    OutlinedTextField(
                        value = newTaskDescription,
                        onValueChange = { newTaskDescription = it },
                        placeholder = { Text("Add some details or notes...") },
                        singleLine = false,
                        maxLines = 3,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = accentPink,
                            cursorColor = accentPink
                        )
                    )
                    OutlinedTextField(
                        value = newTaskReminder,
                        onValueChange = { newTaskReminder = it },
                        placeholder = { Text("Optional: Add reminder or deadline") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = accentPink,
                            cursorColor = accentPink
                        )
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newTaskTitle.isNotBlank()) {
                            viewModel.onEvent(
                                TaskEvent.AddTask(
                                    Task(
                                        title = newTaskTitle,
                                        description = newTaskDescription,
                                        deadline = newTaskReminder.toLongOrNull()
                                    )
                                )
                            )
                            newTaskTitle = ""
                            newTaskDescription = ""
                            newTaskReminder = ""
                            showDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = accentPink),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("Save", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancel", color = Color.Gray)
                }
            }
        )
    }
}

@Composable
fun TaskItem(
    task: Task,
    cardColor: Color,
    accentPink: Color,
    deleteRed: Color,
    onToggle: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = task.isDone,
                        onCheckedChange = { onToggle() },
                        colors = CheckboxDefaults.colors(
                            checkedColor = accentPink,
                            uncheckedColor = Color.Gray
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = task.title,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = if (task.isDone) FontWeight.Normal else FontWeight.SemiBold
                        ),
                        color = if (task.isDone) Color.Gray else Color.Black
                    )
                }
                IconButton(onClick = { onDelete() }) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = deleteRed)
                }
            }

            // Show description if available
            task.description?.takeIf { it.isNotBlank() }?.let {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.DarkGray
                )
            }

            // Show reminder if available
            task.deadline?.let {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "⏰ Reminder: $it",
                    style = MaterialTheme.typography.bodySmall,
                    color = accentPink
                )
            }
        }
    }
}
