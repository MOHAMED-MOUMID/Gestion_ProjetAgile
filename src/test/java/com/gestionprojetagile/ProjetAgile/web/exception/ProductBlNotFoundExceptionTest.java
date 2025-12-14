package com.gestionprojetagile.ProjetAgile.web.exception;

import com.gestionprojetagile.projetpgile.web.exceptions.ProductBlNotFoundException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductBlNotFoundExceptionTest {

    @Test
    void testProductBlNotFoundExceptionMessage() {
        String expectedMessage = "Product Backlog introuvable";

        ProductBlNotFoundException exception = new ProductBlNotFoundException(expectedMessage);

        assertEquals(expectedMessage, exception.getMessage());
    }
}
