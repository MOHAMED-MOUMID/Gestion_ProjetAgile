package com.gestionprojetagile.ProjetAgile.web.exception;

import com.gestionprojetagile.projetpgile.web.exceptions.TaskNotFoundException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskNotFoundExceptionTest {

    @Test
    void testTaskNotFoundExceptionMessage() {
        String expectedMessage = "Tâche introuvable";

        TaskNotFoundException exception = new TaskNotFoundException(expectedMessage);

        assertEquals(expectedMessage, exception.getMessage());
    }
}
