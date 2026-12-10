package com.example.tasklistscreen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.tasklistscreen.ui.theme.TaskListScreenTheme

/**
 * Main entry activity hosting the static [TaskListScreen] composable.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TaskListScreenTheme {
                TaskListScreen()
            }
        }
    }
}
