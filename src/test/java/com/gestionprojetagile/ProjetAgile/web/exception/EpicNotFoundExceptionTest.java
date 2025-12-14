package com.gestionprojetagile.ProjetAgile.web.exception;

import com.gestionprojetagile.projetpgile.web.exceptions.EpicNotFoundException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EpicNotFoundExceptionTest {

    @Test
    void testEpicNotFoundExceptionMessage() {
        String expectedMessage = "Epic introuvable";

        EpicNotFoundException exception = new EpicNotFoundException(expectedMessage);

        assertEquals(expectedMessage, exception.getMessage());
    }
}
