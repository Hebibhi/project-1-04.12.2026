package com.student;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskManagerTest {

    @Test
    void shouldAddTask() {
        TaskManager manager = new TaskManager();

        manager.addTask("Study Maven");

        assertEquals(1, manager.getTasks().size());
        assertEquals("Study Maven", manager.getTasks().get(0).getTitle());
    }

    @Test
    void shouldCompleteTask() {
        TaskManager manager = new TaskManager();
        manager.addTask("Build project");

        assertTrue(manager.completeTask(1));
        assertTrue(manager.getTasks().get(0).isCompleted());
    }

    @Test
    void shouldRejectInvalidTaskNumber() {
        TaskManager manager = new TaskManager();

        assertFalse(manager.completeTask(1));
    }

    @Test
    void shouldRejectBlankTaskTitle() {
        TaskManager manager = new TaskManager();

        assertThrows(IllegalArgumentException.class,
                () -> manager.addTask("   "));
    }
}
