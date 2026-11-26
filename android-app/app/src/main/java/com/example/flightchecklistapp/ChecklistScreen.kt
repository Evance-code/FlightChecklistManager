package com.example.flightchecklistapp

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Screen 2: shows the tasks of one checklist.
// The user can add tasks, tick them as done, delete them, and go back.
@Composable
fun ChecklistScreen(
    checklist: Checklist,
    onChecklistChange: (Checklist) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    // The text and priority for the task the user is about to add
    var newTask by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf("normal") }

    Column(modifier = modifier.padding(16.dp)) {
        TextButton(onClick = onBack) { Text("< Back") }
        Text(checklist.name, style = MaterialTheme.typography.headlineMedium)
        Text("Progress: ${checklist.progressPercent()}%")
        Spacer(modifier = Modifier.height(12.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = newTask,
                onValueChange = { newTask = it },
                label = { Text("New task") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            // Tapping this button cycles the priority: normal -> high -> low
            Button(onClick = {
                priority = when (priority) {
                    "normal" -> "high"
                    "high" -> "low"
                    else -> "normal"
                }
            }) {
                Text(priority)
            }
        }
        Button(onClick = {
            // Only add if the task text is not empty
            if (newTask.isNotBlank()) {
                val task = Task(newTask.trim(), false, priority)
                onChecklistChange(checklist.copy(tasks = checklist.tasks + task))
                newTask = ""
            }
        }) {
            Text("Add task")
        }
        Spacer(modifier = Modifier.height(12.dp))

        if (checklist.tasks.isEmpty()) {
            Text("No tasks yet. Add one above.")
        } else {
            LazyColumn {
                itemsIndexed(checklist.tasks) { index, task ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Ticking the box makes a copy of the task with isDone changed
                        Checkbox(
                            checked = task.isDone,
                            onCheckedChange = { checked ->
                                val updated = checklist.tasks.toMutableList()
                                updated[index] = task.copy(isDone = checked)
                                onChecklistChange(checklist.copy(tasks = updated))
                            }
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(task.description)
                            Text("Priority: ${task.priority}")
                        }
                        TextButton(onClick = {
                            val updated = checklist.tasks.toMutableList()
                            updated.removeAt(index)
                            onChecklistChange(checklist.copy(tasks = updated))
                        }) {
                            Text("Delete")
                        }
                    }
                }
            }
        }
    }
}