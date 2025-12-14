package com.gestionprojetagile.ProjetAgile.web.dto;

import com.gestionprojetagile.projetpgile.web.DTO.UtilisateurDTO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UtilisateurDTOTest {

    @Test
    void testNoArgsConstructor() {
        UtilisateurDTO dto = new UtilisateurDTO();
        assertNotNull(dto);
    }

    @Test
    void testAllArgsConstructor() {
        UtilisateurDTO dto = new UtilisateurDTO(
                1L,
                "Dupont",
                "Jean",
                "jean.dupont@test.com",
                "password123",
                "ADMIN"
        );

        assertEquals(1L, dto.getId());
        assertEquals("Dupont", dto.getNom());
        assertEquals("Jean", dto.getPrenom());
        assertEquals("jean.dupont@test.com", dto.getEmail());
        assertEquals("password123", dto.getPassword());
        assertEquals("ADMIN", dto.getRole());
    }

    @Test
    void getId() {
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setId(10L);

        assertEquals(10L, dto.getId());
    }

    @Test
    void setId() {
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setId(5L);

        assertEquals(5L, dto.getId());
    }

    @Test
    void getNom() {
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setNom("Martin");

        assertEquals("Martin", dto.getNom());
    }

    @Test
    void setNom() {
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setNom("Durand");

        assertEquals("Durand", dto.getNom());
    }

    @Test
    void getPrenom() {
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setPrenom("Alice");

        assertEquals("Alice", dto.getPrenom());
    }

    @Test
    void setPrenom() {
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setPrenom("Bob");

        assertEquals("Bob", dto.getPrenom());
    }

    @Test
    void getEmail() {
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setEmail("email@test.com");

        assertEquals("email@test.com", dto.getEmail());
    }

    @Test
    void setEmail() {
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setEmail("new@test.com");

        assertEquals("new@test.com", dto.getEmail());
    }

    @Test
    void getPassword() {
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setPassword("secret");

        assertEquals("secret", dto.getPassword());
    }

    @Test
    void setPassword() {
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setPassword("newSecret");

        assertEquals("newSecret", dto.getPassword());
    }

    @Test
    void getRole() {
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setRole("USER");

        assertEquals("USER", dto.getRole());
    }

    @Test
    void setRole() {
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setRole("ADMIN");

        assertEquals("ADMIN", dto.getRole());
    }
}
