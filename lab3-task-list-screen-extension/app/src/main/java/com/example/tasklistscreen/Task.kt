package com.example.tasklistscreen

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

/**
 * Step A: State-aware data model representing a single task in the interactive Task List Screen.
 *
 * Unlike a purely static data class, [isDone] holds a Compose [MutableState] so toggling
 * `task.isDone.value` triggers automatic recomposition only for the affected composables
 * (such as [TaskItem] and [TaskSummaryHeader]).
 *
 * @property id Unique numeric identifier used as a stable key in `LazyColumn`.
 * @property title Description of the task.
 * @property dueDate Human-readable due date label.
 * @property isDone Observable completion state defaulting to `mutableStateOf(false)`.
 */
data class Task(
    val id: Int,
    val title: String,
    val dueDate: String,
    val isDone: MutableState<Boolean> = mutableStateOf(false)
)

/**
 * Creates a fresh list of 20 [Task] objects with distinct titles and varied due dates.
 *
 * Returning a new list from a factory function ensures each screen or `@Preview` instance
 * receives independent `MutableState` holders.
 */
fun createSampleTasks(): List<Task> = listOf(
    Task(id = 1, title = "Review Kotlin Cheat Sheet", dueDate = "Due: Today", isDone = mutableStateOf(true)),
    Task(id = 2, title = "Implement Digital Library Lab", dueDate = "Due: Today", isDone = mutableStateOf(true)),
    Task(id = 3, title = "Build Static Task List UI", dueDate = "Due: Yesterday", isDone = mutableStateOf(true)),
    Task(id = 4, title = "Add Dynamic Search Filter", dueDate = "Due: Today", isDone = mutableStateOf(true)),
    Task(id = 5, title = "Buy groceries", dueDate = "Due: Tomorrow"),
    Task(id = 6, title = "Prepare mobile app slides", dueDate = "Due: Tomorrow"),
    Task(id = 7, title = "Read Jetpack Compose State guide", dueDate = "Due: Tomorrow"),
    Task(id = 8, title = "Refactor TaskItem composable", dueDate = "Due: Wednesday"),
    Task(id = 9, title = "Test LazyColumn scroll behavior", dueDate = "Due: Wednesday"),
    Task(id = 10, title = "Verify Android Studio Previews", dueDate = "Due: Thursday"),
    Task(id = 11, title = "Commit lab changes to Git", dueDate = "Due: Thursday"),
    Task(id = 12, title = "Push repository to GitHub", dueDate = "Due: Friday"),
    Task(id = 13, title = "Send GitHub link to professor", dueDate = "Due: Friday"),
    Task(id = 14, title = "Update course study notes", dueDate = "Due: Saturday"),
    Task(id = 15, title = "Practice Kotlin lambda functions", dueDate = "Due: Saturday"),
    Task(id = 16, title = "Backup project workspace", dueDate = "Due: Sunday"),
    Task(id = 17, title = "Review Material 3 color palette", dueDate = "Due: Next Monday"),
    Task(id = 18, title = "Clean up unused resources", dueDate = "Due: Next Tuesday"),
    Task(id = 19, title = "Write unit tests for Task filtering", dueDate = "Due: Next Wednesday"),
    Task(id = 20, title = "Prepare for midterm lab quiz", dueDate = "Due: Next Friday")
)

/**
 * Filters [tasks] dynamically by checking whether each task's title contains
 * the trimmed [query] (case-insensitive).
 */
fun filterTasksByTitle(tasks: List<Task>, query: String): List<Task> {
    val trimmedQuery = query.trim()
    if (trimmedQuery.isEmpty()) return tasks
    return tasks.filter { task ->
        task.title.contains(trimmedQuery, ignoreCase = true)
    }
}
