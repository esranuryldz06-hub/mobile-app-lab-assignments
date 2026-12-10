package com.example.tasklistscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tasklistscreen.ui.theme.TaskItemCardColor
import com.example.tasklistscreen.ui.theme.TaskListScreenTheme
import com.example.tasklistscreen.ui.theme.TaskSummaryHeaderColor

/**
 * Top summary header card displaying the category title, remaining task count,
 * completion percentage, and progress bar.
 *
 * Uses the second custom color ([TaskSummaryHeaderColor]) as its card background.
 *
 * @param title Category title (e.g., "Today").
 * @param remaining Number of tasks whose `isDone` state is currently `false`.
 * @param progress Dynamic completion fraction in `[0.0f, 1.0f]`.
 */
@Composable
fun TaskSummaryHeader(
    title: String,
    remaining: Int,
    progress: Float
) {
    val safeProgress = progress.coerceIn(0f, 1f)
    val percentage = (safeProgress * 100).toInt()
    val remainingLabel = if (remaining == 1) "1 task left" else "$remaining tasks left"

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = TaskSummaryHeaderColor
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = remainingLabel,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                    )
                }

                Text(
                    text = "$percentage%",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            LinearProgressIndicator(
                progress = safeProgress,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.background
            )
        }
    }
}

/**
 * Step B: Interactive task row backed by a [Task] state object.
 *
 * Features:
 * - Reads `title`, `dueDate`, and `isDone` directly from [task].
 * - Uses the first custom color ([TaskItemCardColor]) for every card's background.
 * - Tapping anywhere on the card (or on the checkbox) toggles `task.isDone.value`,
 *   immediately updating the checkbox state and applying [TextDecoration.LineThrough].
 *
 * @param task The [Task] instance whose properties and completion state are rendered.
 */
@Composable
fun TaskItem(task: Task) {
    // Reading MutableState.value inside a composable subscribes to updates and triggers recomposition
    val isCompleted = task.isDone.value

    val titleColor = if (isCompleted) {
        MaterialTheme.colorScheme.onSurfaceVariant
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    val titleDecoration = if (isCompleted) {
        TextDecoration.LineThrough
    } else {
        TextDecoration.None
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { task.isDone.value = !task.isDone.value },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = TaskItemCardColor
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isCompleted) 0.dp else 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = isCompleted,
                onCheckedChange = { checked -> task.isDone.value = checked },
                colors = CheckboxDefaults.colors(
                    checkedColor = MaterialTheme.colorScheme.primary,
                    uncheckedColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Medium,
                        textDecoration = titleDecoration
                    ),
                    color = titleColor
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = task.dueDate,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/**
 * Step C: Dynamic & interactive Task List Screen combining:
 * 1. Header row featuring `tasklist.png` beside the `'My Tasks'` title
 * 2. Live-updating [TaskSummaryHeader] reflecting `isDone` toggles across all 20 tasks
 * 3. Interactive `OutlinedTextField` search bar filtering tasks by title as the user types
 * 4. Performant `LazyColumn` rendering matching tasks using stable keys (`key = { it.id }`)
 *
 * Note: Per Compose scroll nesting rules, `LazyColumn` is NOT wrapped in `verticalScroll()`.
 */
@Composable
fun TaskListScreen() {
    // State-aware list retaining all 20 Task objects across recompositions
    val tasks = remember { createSampleTasks().toMutableStateList() }

    // rememberSaveable preserves the search query even across configuration changes
    var query by rememberSaveable { mutableStateOf("") }

    // Dynamically recompute visible items whenever query or tasks change
    val visibleTasks = filterTasksByTitle(tasks, query)

    // Summary metrics react automatically when any Task.isDone.value changes
    val completedCount = tasks.count { it.isDone.value }
    val remainingCount = tasks.size - completedCount
    val progress = if (tasks.isNotEmpty()) {
        completedCount.toFloat() / tasks.size
    } else {
        0f
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Top header section with tasklist.png image beside 'My Tasks'
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.tasklist),
                    contentDescription = "Task list icon",
                    modifier = Modifier.size(40.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "My Tasks",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            // Summary card using second custom background color
            TaskSummaryHeader(
                title = "Today",
                remaining = remainingCount,
                progress = progress
            )

            // Interactive search text field filtering tasks live by title
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Search tasks") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search tasks"
                    )
                },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = "" }) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Clear search"
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )

            // Performant scrollable LazyColumn rendering only visible matching items
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                if (visibleTasks.isEmpty()) {
                    item {
                        Text(
                            text = "No tasks match \"${query.trim()}\".",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 24.dp)
                        )
                    }
                } else {
                    items(
                        items = visibleTasks,
                        key = { task -> task.id }
                    ) { task ->
                        TaskItem(task = task)
                    }
                }
            }
        }
    }
}

// ============================================================================
// Step D: Android Studio Preview Composables
// ============================================================================

@Preview(showBackground = true)
@Composable
fun TaskSummaryHeaderPreview() {
    TaskListScreenTheme {
        Surface(modifier = Modifier.padding(16.dp)) {
            TaskSummaryHeader(
                title = "Today",
                remaining = 16,
                progress = 0.2f
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskItemPendingPreview() {
    TaskListScreenTheme {
        Surface(modifier = Modifier.padding(16.dp)) {
            TaskItem(
                task = Task(
                    id = 5,
                    title = "Buy groceries",
                    dueDate = "Due: Tomorrow",
                    isDone = mutableStateOf(false)
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskItemCompletedPreview() {
    TaskListScreenTheme {
        Surface(modifier = Modifier.padding(16.dp)) {
            TaskItem(
                task = Task(
                    id = 1,
                    title = "Review Kotlin Cheat Sheet",
                    dueDate = "Due: Today",
                    isDone = mutableStateOf(true)
                )
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TaskListScreenPreview() {
    TaskListScreenTheme {
        TaskListScreen()
    }
}
