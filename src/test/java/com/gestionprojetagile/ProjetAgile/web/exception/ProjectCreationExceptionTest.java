package com.gestionprojetagile.ProjetAgile.web.exception;

import com.gestionprojetagile.projetpgile.web.exceptions.ProjectCreationException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProjectCreationExceptionTest {

    @Test
    void testProjectCreationExceptionMessage() {
        String expectedMessage = "Erreur lors de la création du projet";

        ProjectCreationException exception = new ProjectCreationException(expectedMessage);

        assertEquals(expectedMessage, exception.getMessage());
    }
}
