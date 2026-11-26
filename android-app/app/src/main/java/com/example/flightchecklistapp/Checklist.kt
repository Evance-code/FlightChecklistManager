package com.example.flightchecklistapp

// A checklist has a name and a list of tasks.
// It is a data class, so we change a checklist by making a copy with new tasks.
data class Checklist(
    val name: String,
    val tasks: List<Task> = emptyList()
) {
    // Calculates the percentage of tasks that are done (0 if there are no tasks)
    fun progressPercent(): Int {
        if (tasks.isEmpty()) {
            return 0
        }
        val doneCount = tasks.count { it.isDone }
        return doneCount * 100 / tasks.size
    }
}
