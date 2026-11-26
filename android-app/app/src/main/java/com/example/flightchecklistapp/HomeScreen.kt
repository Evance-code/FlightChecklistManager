package com.example.flightchecklistapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Screen 1: shows all checklists and lets the user create a new one.
@Composable
fun HomeScreen(
    checklists: List<Checklist>,
    onAddChecklist: (String) -> Unit,
    onOpenChecklist: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    // The text the user types in the "new checklist" box
    var newName by remember { mutableStateOf("") }

    Column(modifier = modifier.padding(16.dp)) {
        Text("Flight Checklists", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(12.dp))

        // Row with a text box and an Add button
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = newName,
                onValueChange = { newName = it },
                label = { Text("New checklist name") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                // Only add if the name is not empty
                if (newName.isNotBlank()) {
                    onAddChecklist(newName.trim())
                    newName = ""
                }
            }) {
                Text("Add")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        if (checklists.isEmpty()) {
            Text("No checklists yet. Add one above.")
        } else {
            // A scrolling list with one card for each checklist
            LazyColumn {
                itemsIndexed(checklists) { index, checklist ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable { onOpenChecklist(index) }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(checklist.name, style = MaterialTheme.typography.titleMedium)
                            Text("${checklist.tasks.size} tasks, ${checklist.progressPercent()}% done")
                        }
                    }
                }
            }
        }
    }
}