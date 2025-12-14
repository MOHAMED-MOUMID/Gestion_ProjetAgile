package com.gestionprojetagile.ProjetAgile.web.dto;

import com.gestionprojetagile.projetpgile.web.DTO.ProjectDTO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProjectDTOTest {

    @Test
    void testNoArgsConstructor() {
        ProjectDTO dto = new ProjectDTO();
        assertNotNull(dto);
    }

    @Test
    void testAllArgsConstructor() {
        ProjectDTO dto = new ProjectDTO(1L, "Projet Agile", "Description du projet");

        assertEquals(1L, dto.getId());
        assertEquals("Projet Agile", dto.getName());
        assertEquals("Description du projet", dto.getDescription());
    }

    @Test
    void getId() {
        ProjectDTO dto = new ProjectDTO();
        dto.setId(10L);

        assertEquals(10L, dto.getId());
    }

    @Test
    void setId() {
        ProjectDTO dto = new ProjectDTO();
        dto.setId(5L);

        assertEquals(5L, dto.getId());
    }

    @Test
    void getName() {
        ProjectDTO dto = new ProjectDTO();
        dto.setName("Nom Projet");

        assertEquals("Nom Projet", dto.getName());
    }

    @Test
    void setName() {
        ProjectDTO dto = new ProjectDTO();
        dto.setName("Nouveau Projet");

        assertEquals("Nouveau Projet", dto.getName());
    }

    @Test
    void getDescription() {
        ProjectDTO dto = new ProjectDTO();
        dto.setDescription("Description Test");

        assertEquals("Description Test", dto.getDescription());
    }

    @Test
    void setDescription() {
        ProjectDTO dto = new ProjectDTO();
        dto.setDescription("Desc Projet");

        assertEquals("Desc Projet", dto.getDescription());
    }
}
