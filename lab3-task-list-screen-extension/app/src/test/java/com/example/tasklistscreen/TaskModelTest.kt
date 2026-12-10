package com.example.tasklistscreen

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests verifying the Lab 3 [Task] dataset, `isDone` state toggling,
 * and live title search filtering behavior.
 */
class TaskModelTest {

    @Test
    fun createSampleTasks_returns20DistinctTasks() {
        val tasks = createSampleTasks()

        assertEquals(20, tasks.size)
        assertEquals(20, tasks.map { it.id }.distinct().size)
        assertEquals(20, tasks.map { it.title }.distinct().size)
        assertTrue(tasks.map { it.dueDate }.distinct().size > 1)
    }

    @Test
    fun task_defaultsIsDoneToFalseAndTogglesState() {
        val task = Task(id = 99, title = "Sample task", dueDate = "Due: Today")

        assertFalse(task.isDone.value)
        task.isDone.value = !task.isDone.value
        assertTrue(task.isDone.value)
    }

    @Test
    fun filterTasksByTitle_filtersCaseInsensitivelyAndTrimsQuery() {
        val tasks = createSampleTasks()

        assertEquals(20, filterTasksByTitle(tasks, "").size)
        assertEquals(20, filterTasksByTitle(tasks, "   ").size)

        val groceryMatches = filterTasksByTitle(tasks, "groceries")
        assertEquals(listOf("Buy groceries"), groceryMatches.map { it.title })

        val githubMatches = filterTasksByTitle(tasks, "  GITHUB  ")
        assertEquals(2, githubMatches.size)

        assertTrue(filterTasksByTitle(tasks, "nonexistent-xyz").isEmpty())
    }
}
