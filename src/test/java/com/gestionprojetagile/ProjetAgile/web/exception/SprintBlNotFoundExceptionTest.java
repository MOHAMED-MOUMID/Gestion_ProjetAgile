package com.gestionprojetagile.ProjetAgile.web.exception;

import com.gestionprojetagile.projetpgile.web.exceptions.SprintBlNotFoundException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SprintBlNotFoundExceptionTest {

    @Test
    void testSprintBlNotFoundExceptionMessage() {
        String expectedMessage = "Sprint introuvable";

        SprintBlNotFoundException exception = new SprintBlNotFoundException(expectedMessage);

        assertEquals(expectedMessage, exception.getMessage());
    }
}
