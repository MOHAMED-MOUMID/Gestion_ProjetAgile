package com.gestionprojetagile.ProjetAgile.web.dto;

import com.gestionprojetagile.projetpgile.web.DTO.SprintBacklogDTO;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class SprintBacklogDTOTest {

    @Test
    void testNoArgsConstructor() {
        SprintBacklogDTO dto = new SprintBacklogDTO();
        assertNotNull(dto);
    }

    @Test
    void testAllArgsConstructor() {
        Date startDate = new Date();
        Date endDate = new Date();

        SprintBacklogDTO dto =
                new SprintBacklogDTO(1L, "Sprint 1", startDate, endDate);

        assertEquals(1L, dto.getId());
        assertEquals("Sprint 1", dto.getName());
        assertEquals(startDate, dto.getStartDate());
        assertEquals(endDate, dto.getEndDate());
    }

    @Test
    void getId() {
        SprintBacklogDTO dto = new SprintBacklogDTO();
        dto.setId(10L);

        assertEquals(10L, dto.getId());
    }

    @Test
    void setId() {
        SprintBacklogDTO dto = new SprintBacklogDTO();
        dto.setId(5L);

        assertEquals(5L, dto.getId());
    }

    @Test
    void getName() {
        SprintBacklogDTO dto = new SprintBacklogDTO();
        dto.setName("Sprint Test");

        assertEquals("Sprint Test", dto.getName());
    }

    @Test
    void setName() {
        SprintBacklogDTO dto = new SprintBacklogDTO();
        dto.setName("Nouveau Sprint");

        assertEquals("Nouveau Sprint", dto.getName());
    }

    @Test
    void getStartDate() {
        Date date = new Date();
        SprintBacklogDTO dto = new SprintBacklogDTO();
        dto.setStartDate(date);

        assertEquals(date, dto.getStartDate());
    }

    @Test
    void setStartDate() {
        Date date = new Date();
        SprintBacklogDTO dto = new SprintBacklogDTO();
        dto.setStartDate(date);

        assertEquals(date, dto.getStartDate());
    }

    @Test
    void getEndDate() {
        Date date = new Date();
        SprintBacklogDTO dto = new SprintBacklogDTO();
        dto.setEndDate(date);

        assertEquals(date, dto.getEndDate());
    }

    @Test
    void setEndDate() {
        Date date = new Date();
        SprintBacklogDTO dto = new SprintBacklogDTO();
        dto.setEndDate(date);

        assertEquals(date, dto.getEndDate());
    }
}
