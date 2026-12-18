package com.example.tasklistscreen

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests verifying Lab 4 navigation route generation, task dataset integrity,
 * and search filtering behavior.
 */
class NavigationAndTaskTest {

    @Test
    fun routes_taskDetailsFormatsTaskIdRoute() {
        assertEquals("task_details/3", Routes.taskDetails(3))
        assertEquals("task_details/20", Routes.taskDetails(20))
    }

    @Test
    fun sampleTasks_contains20DistinctTasksIncludingReferenceTaskId3() {
        val tasks = createSampleTasks()

        assertEquals(20, tasks.size)
        assertEquals(20, tasks.map { it.id }.distinct().size)
        assertEquals(20, tasks.map { it.title }.distinct().size)

        val dentistTask = tasks.first { it.id == 3 }
        assertEquals("Call the dentist", dentistTask.title)
        assertEquals("Due: Next week", dentistTask.dueDate)
        assertFalse(dentistTask.isDone.value)
    }

    @Test
    fun filterTasksByTitle_findsTaskAndTracksDoneToggle() {
        val tasks = createSampleTasks()
        val matches = filterTasksByTitle(tasks, "dentist")

        assertEquals(1, matches.size)
        val task = matches.first()
        assertFalse(task.isDone.value)

        task.isDone.value = true
        assertTrue(tasks.first { it.id == 3 }.isDone.value)
    }
}
