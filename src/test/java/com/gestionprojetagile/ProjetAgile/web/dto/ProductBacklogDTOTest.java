package com.gestionprojetagile.ProjetAgile.web.dto;

import com.gestionprojetagile.projetpgile.web.DTO.ProductBacklogDTO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductBacklogDTOTest {

    @Test
    void testNoArgsConstructor() {
        ProductBacklogDTO dto = new ProductBacklogDTO();
        assertNotNull(dto);
    }

    @Test
    void testAllArgsConstructor() {
        ProductBacklogDTO dto = new ProductBacklogDTO(1L, "Product Backlog");

        assertEquals(1L, dto.getId());
        assertEquals("Product Backlog", dto.getName());
    }

    @Test
    void getId() {
        ProductBacklogDTO dto = new ProductBacklogDTO();
        dto.setId(10L);

        assertEquals(10L, dto.getId());
    }

    @Test
    void setId() {
        ProductBacklogDTO dto = new ProductBacklogDTO();
        dto.setId(5L);

        assertEquals(5L, dto.getId());
    }

    @Test
    void getName() {
        ProductBacklogDTO dto = new ProductBacklogDTO();
        dto.setName("PB Test");

        assertEquals("PB Test", dto.getName());
    }

    @Test
    void setName() {
        ProductBacklogDTO dto = new ProductBacklogDTO();
        dto.setName("Nouveau PB");

        assertEquals("Nouveau PB", dto.getName());
    }
}
