package com.gestionprojetagile.ProjetAgile.web.dto;

import com.gestionprojetagile.projetpgile.web.DTO.EpicDTO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EpicDTOTest {

    @Test
    void testNoArgsConstructor() {
        EpicDTO epicDTO = new EpicDTO();
        assertNotNull(epicDTO);
    }

    @Test
    void testAllArgsConstructor() {
        EpicDTO epicDTO = new EpicDTO(1L, "Epic 1", "Description epic");

        assertEquals(1L, epicDTO.getId());
        assertEquals("Epic 1", epicDTO.getName());
        assertEquals("Description epic", epicDTO.getDescription());
    }

    @Test
    void getId() {
        EpicDTO epicDTO = new EpicDTO();
        epicDTO.setId(10L);

        assertEquals(10L, epicDTO.getId());
    }

    @Test
    void setId() {
        EpicDTO epicDTO = new EpicDTO();
        epicDTO.setId(5L);

        assertEquals(5L, epicDTO.getId());
    }

    @Test
    void getName() {
        EpicDTO epicDTO = new EpicDTO();
        epicDTO.setName("Epic Test");

        assertEquals("Epic Test", epicDTO.getName());
    }

    @Test
    void setName() {
        EpicDTO epicDTO = new EpicDTO();
        epicDTO.setName("Nouvel Epic");

        assertEquals("Nouvel Epic", epicDTO.getName());
    }

    @Test
    void getDescription() {
        EpicDTO epicDTO = new EpicDTO();
        epicDTO.setDescription("Description Test");

        assertEquals("Description Test", epicDTO.getDescription());
    }

    @Test
    void setDescription() {
        EpicDTO epicDTO = new EpicDTO();
        epicDTO.setDescription("Desc");

        assertEquals("Desc", epicDTO.getDescription());
    }
}
