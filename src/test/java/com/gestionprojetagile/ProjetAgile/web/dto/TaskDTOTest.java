package com.gestionprojetagile.ProjetAgile.web.dto;

import com.gestionprojetagile.projetpgile.web.DTO.TaskDTO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskDTOTest {

    @Test
    void testNoArgsConstructor() {
        TaskDTO dto = new TaskDTO();
        assertNotNull(dto);
    }

    @Test
    void testAllArgsConstructor() {
        TaskDTO dto = new TaskDTO(
                1L,
                "Task 1",
                "Description task",
                "TODO"
        );

        assertEquals(1L, dto.getId());
        assertEquals("Task 1", dto.getTitle());
        assertEquals("Description task", dto.getDescription());
        assertEquals("TODO", dto.getStatus());
    }

    @Test
    void testIdOnlyConstructor() {
        TaskDTO dto = new TaskDTO(5L);

        assertEquals(5L, dto.getId());
    }

    @Test
    void getId() {
        TaskDTO dto = new TaskDTO();
        dto.setId(10L);

        assertEquals(10L, dto.getId());
    }

    @Test
    void setId() {
        TaskDTO dto = new TaskDTO();
        dto.setId(3L);

        assertEquals(3L, dto.getId());
    }

    @Test
    void getTitle() {
        TaskDTO dto = new TaskDTO();
        dto.setTitle("Test Title");

        assertEquals("Test Title", dto.getTitle());
    }

    @Test
    void setTitle() {
        TaskDTO dto = new TaskDTO();
        dto.setTitle("New Title");

        assertEquals("New Title", dto.getTitle());
    }

    @Test
    void getDescription() {
        TaskDTO dto = new TaskDTO();
        dto.setDescription("Test Description");

        assertEquals("Test Description", dto.getDescription());
    }

    @Test
    void setDescription() {
        TaskDTO dto = new TaskDTO();
        dto.setDescription("Desc");

        assertEquals("Desc", dto.getDescription());
    }

    @Test
    void getStatus() {
        TaskDTO dto = new TaskDTO();
        dto.setStatus("DONE");

        assertEquals("DONE", dto.getStatus());
    }

    @Test
    void setStatus() {
        TaskDTO dto = new TaskDTO();
        dto.setStatus("IN_PROGRESS");

        assertEquals("IN_PROGRESS", dto.getStatus());
    }
}
