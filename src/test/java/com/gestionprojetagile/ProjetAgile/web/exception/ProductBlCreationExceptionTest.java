package com.gestionprojetagile.ProjetAgile.web.exception;

import com.gestionprojetagile.projetpgile.web.exceptions.ProductBlCreationException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductBlCreationExceptionTest {

    @Test
    void testProductBlCreationExceptionMessage() {
        String expectedMessage = "Erreur lors de la création du Product Backlog";

        ProductBlCreationException exception = new ProductBlCreationException(expectedMessage);

        assertEquals(expectedMessage, exception.getMessage());
    }
}
