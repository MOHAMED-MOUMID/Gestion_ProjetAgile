package com.gestionprojetagile.ProjetAgile.web.exception;

import com.gestionprojetagile.projetpgile.web.exceptions.UserStoryNotFoundException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserStoryNotFoundExceptionTest {

    @Test
    void testUserStoryNotFoundExceptionMessage() {
        String expectedMessage = "User Story introuvable";

        UserStoryNotFoundException exception = new UserStoryNotFoundException(expectedMessage);

        assertEquals(expectedMessage, exception.getMessage());
    }
}
