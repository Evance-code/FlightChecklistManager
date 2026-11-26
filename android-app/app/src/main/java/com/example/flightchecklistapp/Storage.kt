package com.example.flightchecklistapp

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

// Saves and loads the checklists on the phone using SharedPreferences.
// The checklists are stored as one JSON text, so they stay after the app closes.

private const val PREFS_NAME = "flight_checklists"
private const val KEY_DATA = "data"

// Turns the list of checklists into JSON text and saves it on the phone
fun saveChecklists(context: Context, checklists: List<Checklist>) {
    val array = JSONArray()
    for (checklist in checklists) {
        val taskArray = JSONArray()
        for (task in checklist.tasks) {
            val taskObject = JSONObject()
            taskObject.put("description", task.description)
            taskObject.put("isDone", task.isDone)
            taskObject.put("priority", task.priority)
            taskArray.put(taskObject)
        }
        val checklistObject = JSONObject()
        checklistObject.put("name", checklist.name)
        checklistObject.put("tasks", taskArray)
        array.put(checklistObject)
    }
    context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        .edit()
        .putString(KEY_DATA, array.toString())
        .apply()
}

// Reads the saved JSON text and turns it back into a list of checklists.
// If nothing is saved yet, or the saved text is damaged, it returns an empty list.
fun loadChecklists(context: Context): List<Checklist> {
    val text = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        .getString(KEY_DATA, null) ?: return emptyList()
    val result = mutableListOf<Checklist>()
    try {
        val array = JSONArray(text)
        for (i in 0 until array.length()) {
            val checklistObject = array.getJSONObject(i)
            val taskArray = checklistObject.getJSONArray("tasks")
            val tasks = mutableListOf<Task>()
            for (j in 0 until taskArray.length()) {
                val t = taskArray.getJSONObject(j)
                tasks.add(
                    Task(
                        t.getString("description"),
                        t.getBoolean("isDone"),
                        t.getString("priority")
                    )
                )
            }
            result.add(Checklist(checklistObject.getString("name"), tasks))
        }
    } catch (e: Exception) {
        return emptyList()
    }
    return result
}