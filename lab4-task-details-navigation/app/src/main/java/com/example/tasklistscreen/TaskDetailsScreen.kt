package com.example.tasklistscreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tasklistscreen.ui.theme.TaskListScreenTheme

/**
 * Requirement 1: Displays detailed information about a selected [Task] and provides a single
 * full-width "Back" button anchored at the bottom of the screen to return to the task list.
 *
 * Follows Jetpack Compose Navigation separation of concerns by accepting an [onBack] lambda
 * instead of a `NavController` reference.
 *
 * @param task The selected [Task] whose details are displayed.
 * @param onBack Callback invoked when the user taps the "Back" button.
 */
@Composable
fun TaskDetailsScreen(
    task: Task,
    onBack: () -> Unit
) {
    val statusText = if (task.isDone.value) "Status: Done" else "Status: Not done"

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            // Screen Heading
            Text(
                text = "Task Details",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Task Title
            Text(
                text = task.title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Due Date
            Text(
                text = task.dueDate,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Completion Status
            Text(
                text = statusText,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Task Identifier
            Text(
                text = "Task ID: ${task.id}",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Push the Back button to the bottom edge of the screen
            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Back")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TaskDetailsScreenPreview() {
    TaskListScreenTheme {
        TaskDetailsScreen(
            task = Task(
                id = 3,
                title = "Call the dentist",
                dueDate = "Due: Next week",
                isDone = mutableStateOf(false)
            ),
            onBack = {}
        )
    }
}
