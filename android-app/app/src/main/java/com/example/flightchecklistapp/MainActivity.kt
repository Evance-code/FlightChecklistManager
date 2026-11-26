package com.example.flightchecklistapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.flightchecklistapp.ui.theme.FlightChecklistAppTheme

// The main activity decides which screen to show:
// the home screen (list of checklists) or the checklist screen (tasks of one list).
// It also loads the saved checklists at start and saves them after every change.
class MainActivity : ComponentActivity() {
    // Runs when the app starts and shows the screens.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FlightChecklistAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val context = LocalContext.current

                    // Load the saved checklists once, when the app starts
                    var checklists by remember { mutableStateOf(loadChecklists(context)) }
                    // The number of the open checklist (null = none open)
                    var selected by remember { mutableStateOf<Int?>(null) }

                    // Changes the list and saves it on the phone at the same time
                    val update: (List<Checklist>) -> Unit = { newList ->
                        checklists = newList
                        saveChecklists(context, newList)
                    }

                    val index = selected
                    if (index == null) {
                        // Screen 1: the home screen
                        HomeScreen(
                            checklists = checklists,
                            onAddChecklist = { name -> update(checklists + Checklist(name)) },
                            onOpenChecklist = { selected = it },
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        // Screen 2: the tasks of the selected checklist
                        ChecklistScreen(
                            checklist = checklists[index],
                            onChecklistChange = { updated ->
                                val copy = checklists.toMutableList()
                                copy[index] = updated
                                update(copy)
                            },
                            onBack = { selected = null },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}