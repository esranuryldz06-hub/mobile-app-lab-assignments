package com.example.tasklistscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tasklistscreen.ui.theme.TaskListScreenTheme

/**
 * Immutable data model representing a single static task entry on the screen.
 *
 * @property title Short description of the task (e.g., "Buy groceries").
 * @property dueDate Human-readable due label (e.g., "Due: Tomorrow").
 * @property isCompleted Whether the task has been completed.
 */
data class Task(
    val title: String,
    val dueDate: String,
    val isCompleted: Boolean
)

/**
 * Step A: Summary header card rendered at the top of the Task List Screen.
 *
 * Displays:
 * - Category title (e.g., "Today")
 * - Remaining task count label (e.g., "2 tasks left")
 * - Completion percentage and a horizontal progress bar ([LinearProgressIndicator])
 *
 * @param title Category heading shown in the header card.
 * @param remaining Number of incomplete tasks remaining.
 * @param progress Completion fraction expected in the range `0.0f..1.0f`.
 */
@Composable
fun TaskSummaryHeader(
    title: String,
    remaining: Int,
    progress: Float
) {
    // Clamp progress so unexpected caller values stay within [0.0f, 1.0f]
    val safeProgress = progress.coerceIn(0f, 1f)
    val percentage = (safeProgress * 100).toInt()
    val remainingLabel = if (remaining == 1) "1 task left" else "$remaining tasks left"

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        // Column stacks the header row, progress bar, and percentage vertically
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            // Row places the title + remaining count on the left and percentage on the right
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
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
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
                trackColor = MaterialTheme.colorScheme.surface
            )
        }
    }
}

/**
 * Step B: Individual task row displaying completion status, task title, and due date.
 *
 * When [isCompleted] is `true`, the checkbox is checked and the task title uses
 * [TextDecoration.LineThrough] with muted colors to visually distinguish finished items.
 * Because this assignment specifies a static layout, the checkbox uses `onCheckedChange = null`.
 *
 * @param title Task description text (e.g., "Buy groceries").
 * @param dueDate Due date label (e.g., "Due: Tomorrow").
 * @param isCompleted Static completion state controlling checkbox and strikethrough styling.
 */
@Composable
fun TaskItem(
    title: String,
    dueDate: String,
    isCompleted: Boolean
) {
    val containerColor = if (isCompleted) {
        MaterialTheme.colorScheme.surfaceVariant
    } else {
        MaterialTheme.colorScheme.surface
    }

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
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isCompleted) 0.dp else 1.dp)
    ) {
        // Row places the checkbox indicator side by side with the task text column
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = isCompleted,
                onCheckedChange = null, // Static screen: state changes are not required
                colors = CheckboxDefaults.colors(
                    checkedColor = MaterialTheme.colorScheme.primary,
                    uncheckedColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Column stacks the task title above its due date
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Medium,
                        textDecoration = titleDecoration
                    ),
                    color = titleColor
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = dueDate,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/**
 * Step C: Top-level static screen composable integrating [TaskSummaryHeader]
 * and multiple [TaskItem] rows inside a vertically scrollable [Column].
 *
 * Uses static sample data (3 completed tasks, 2 remaining tasks -> 60% progress)
 * matching the specification examples ("Today", "2 tasks left", "Buy groceries", "Due: Tomorrow").
 */
@Composable
fun TaskListScreen() {
    val staticTasks = listOf(
        Task(title = "Review Kotlin Cheat Sheet", dueDate = "Due: Today", isCompleted = true),
        Task(title = "Implement Digital Library Lab", dueDate = "Due: Today", isCompleted = true),
        Task(title = "Push assignments to GitHub", dueDate = "Due: Today", isCompleted = true),
        Task(title = "Buy groceries", dueDate = "Due: Tomorrow", isCompleted = false),
        Task(title = "Prepare presentation slides", dueDate = "Due: Friday", isCompleted = false)
    )

    val completedCount = staticTasks.count { it.isCompleted }
    val remainingCount = staticTasks.size - completedCount
    val progress = if (staticTasks.isNotEmpty()) {
        completedCount.toFloat() / staticTasks.size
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
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Top summary header card
            TaskSummaryHeader(
                title = "Today",
                remaining = remainingCount,
                progress = progress
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Tasks",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )

            // Static list of task rows
            staticTasks.forEach { task ->
                TaskItem(
                    title = task.title,
                    dueDate = task.dueDate,
                    isCompleted = task.isCompleted
                )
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
                remaining = 2,
                progress = 0.6f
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
                title = "Buy groceries",
                dueDate = "Due: Tomorrow",
                isCompleted = false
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
                title = "Review Kotlin Cheat Sheet",
                dueDate = "Due: Today",
                isCompleted = true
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
