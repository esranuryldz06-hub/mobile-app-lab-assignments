package com.example.tasklistscreen.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * Custom Component Color Palette:
 * - [TaskItemIncompleteColor]: Distinct, bright sky-blue tint for active/incomplete task cards.
 * - [TaskItemCompletedColor]: Softer, muted slate-gray shade for completed task cards.
 * - [TaskSummaryHeaderColor]: Distinct header card background color.
 */
val TaskItemIncompleteColor = Color(0xFFE3F2FD)
val TaskItemCompletedColor = Color(0xFFE2E8F0)
val TaskSummaryHeaderColor = Color(0xFFCDE9F6)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF0284C7),
    onPrimary = Color.White,
    primaryContainer = TaskSummaryHeaderColor,
    onPrimaryContainer = Color(0xFF0C4A6E),
    secondary = Color(0xFF475569),
    background = Color(0xFFF8FAFC),
    surface = TaskItemIncompleteColor,
    surfaceVariant = TaskItemCompletedColor,
    onBackground = Color(0xFF0F172A),
    onSurface = Color(0xFF0F172A),
    onSurfaceVariant = Color(0xFF64748B)
)

/**
 * Application Material 3 theme configuring custom colors for the animated Task List & Details app.
 */
@Composable
fun TaskListScreenTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}
