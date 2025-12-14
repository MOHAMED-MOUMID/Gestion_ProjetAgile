package com.gestionprojetagile.ProjetAgile.web.dto;

import com.gestionprojetagile.projetpgile.web.DTO.UserStoryDTO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserStoryDTOTest {

    @Test
    void testNoArgsConstructor() {
        UserStoryDTO dto = new UserStoryDTO();
        assertNotNull(dto);
    }

    @Test
    void testAllArgsConstructor() {
        UserStoryDTO dto = new UserStoryDTO(
                1L,
                "User Story 1",
                "Utilisateur",
                "Créer un compte",
                "Gagner du temps",
                "HIGH",
                "TODO"
        );

        assertEquals(1L, dto.getId());
        assertEquals("User Story 1", dto.getTitle());
        assertEquals("Utilisateur", dto.getEntanque());
        assertEquals("Créer un compte", dto.getJesouhaite());
        assertEquals("Gagner du temps", dto.getAfinde());
        assertEquals("HIGH", dto.getPriority());
        assertEquals("TODO", dto.getStatus());
    }

    @Test
    void getId() {
        UserStoryDTO dto = new UserStoryDTO();
        dto.setId(10L);

        assertEquals(10L, dto.getId());
    }

    @Test
    void setId() {
        UserStoryDTO dto = new UserStoryDTO();
        dto.setId(5L);

        assertEquals(5L, dto.getId());
    }

    @Test
    void getTitle() {
        UserStoryDTO dto = new UserStoryDTO();
        dto.setTitle("Titre Test");

        assertEquals("Titre Test", dto.getTitle());
    }

    @Test
    void setTitle() {
        UserStoryDTO dto = new UserStoryDTO();
        dto.setTitle("Nouveau Titre");

        assertEquals("Nouveau Titre", dto.getTitle());
    }

    @Test
    void getEntanque() {
        UserStoryDTO dto = new UserStoryDTO();
        dto.setEntanque("Admin");

        assertEquals("Admin", dto.getEntanque());
    }

    @Test
    void setEntanque() {
        UserStoryDTO dto = new UserStoryDTO();
        dto.setEntanque("Client");

        assertEquals("Client", dto.getEntanque());
    }

    @Test
    void getJesouhaite() {
        UserStoryDTO dto = new UserStoryDTO();
        dto.setJesouhaite("Voir les tâches");

        assertEquals("Voir les tâches", dto.getJesouhaite());
    }

    @Test
    void setJesouhaite() {
        UserStoryDTO dto = new UserStoryDTO();
        dto.setJesouhaite("Modifier une tâche");

        assertEquals("Modifier une tâche", dto.getJesouhaite());
    }

    @Test
    void getAfinde() {
        UserStoryDTO dto = new UserStoryDTO();
        dto.setAfinde("Être plus efficace");

        assertEquals("Être plus efficace", dto.getAfinde());
    }

    @Test
    void setAfinde() {
        UserStoryDTO dto = new UserStoryDTO();
        dto.setAfinde("Gagner du temps");

        assertEquals("Gagner du temps", dto.getAfinde());
    }

    @Test
    void getPriority() {
        UserStoryDTO dto = new UserStoryDTO();
        dto.setPriority("MEDIUM");

        assertEquals("MEDIUM", dto.getPriority());
    }

    @Test
    void setPriority() {
        UserStoryDTO dto = new UserStoryDTO();
        dto.setPriority("LOW");

        assertEquals("LOW", dto.getPriority());
    }

    @Test
    void getStatus() {
        UserStoryDTO dto = new UserStoryDTO();
        dto.setStatus("DONE");

        assertEquals("DONE", dto.getStatus());
    }

    @Test
    void setStatus() {
        UserStoryDTO dto = new UserStoryDTO();
        dto.setStatus("IN_PROGRESS");

        assertEquals("IN_PROGRESS", dto.getStatus());
    }
}
