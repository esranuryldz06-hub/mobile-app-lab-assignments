package com.example.tasklistscreen.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * Custom Component Color Theme:
 * 1. [TaskItemCardColor]: First custom background color applied to every `TaskItem` card.
 * 2. [TaskSummaryHeaderColor]: Second custom background color applied to `TaskSummaryHeader`.
 */
val TaskItemCardColor = Color(0xFFEEF6FA)
val TaskSummaryHeaderColor = Color(0xFFCDE9F6)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF0284C7),
    onPrimary = Color.White,
    primaryContainer = TaskSummaryHeaderColor,
    onPrimaryContainer = Color(0xFF0C4A6E),
    secondary = Color(0xFF475569),
    background = Color(0xFFF8FAFC),
    surface = TaskItemCardColor,
    surfaceVariant = TaskItemCardColor,
    onBackground = Color(0xFF0F172A),
    onSurface = Color(0xFF0F172A),
    onSurfaceVariant = Color(0xFF64748B)
)

/**
 * Application Material 3 theme configuring custom colors for the Task List and Details screens.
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
