package com.example.tasklistscreen

import com.example.tasklistscreen.ui.theme.TaskItemCompletedColor
import com.example.tasklistscreen.ui.theme.TaskItemIncompleteColor
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests verifying Lab 5 task dataset, distinct card colors for color transitions,
 * search filtering, and navigation route formatting.
 */
class TaskAnimationsModelTest {

    @Test
    fun customCardColors_areDistinctForIncompleteAndCompletedStates() {
        assertNotEquals(TaskItemIncompleteColor, TaskItemCompletedColor)
    }

    @Test
    fun sampleTasks_haveUniqueIdsForAnimateItemKeys() {
        val tasks = createSampleTasks()

        assertEquals(20, tasks.size)
        assertEquals(20, tasks.map { it.id }.distinct().size)
        assertEquals(20, tasks.map { it.title }.distinct().size)
    }

    @Test
    fun searchAndCompletionToggle_preserveStateAndNavigationRoutes() {
        val tasks = createSampleTasks()
        val matches = filterTasksByTitle(tasks, "dentist")

        assertEquals(1, matches.size)
        val task = matches.first()
        assertEquals("task_details/3", Routes.taskDetails(task.id))
        assertFalse(task.isDone.value)

        task.isDone.value = true
        assertTrue(tasks.first { it.id == 3 }.isDone.value)
    }
}
