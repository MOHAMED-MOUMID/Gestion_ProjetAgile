package com.gestionprojetagile.ProjetAgile.web.exception;

import com.gestionprojetagile.projetpgile.web.exceptions.ProjectNotFoundException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProjectNotFoundExceptionTest {

    @Test
    void testProjectNotFoundExceptionMessage() {
        String expectedMessage = "Projet introuvable";

        ProjectNotFoundException exception = new ProjectNotFoundException(expectedMessage);

        assertEquals(expectedMessage, exception.getMessage());
    }
}
