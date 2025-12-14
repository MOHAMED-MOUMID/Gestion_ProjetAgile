package com.gestionprojetagile.ProjetAgile.web.mapping;

import com.gestionprojetagile.projetpgile.web.DTO.TaskDTO;
import com.gestionprojetagile.projetpgile.web.Enities.Task;
import com.gestionprojetagile.projetpgile.web.mapping.TaskMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.*;

class TaskMapperTest {

    private TaskMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(TaskMapper.class);
    }

    @Test
    void testTaskToTaskDto() {
        Task task = new Task();
        task.setId(1L);
        task.setTitle("Task Test");
        task.setDescription("Description Task Test");
        task.setStatus("TODO");

        TaskDTO dto = mapper.taskToTaskDto(task);

        assertNotNull(dto);
        assertEquals(task.getId(), dto.getId());
        assertEquals(task.getTitle(), dto.getTitle());
        assertEquals(task.getDescription(), dto.getDescription());
        assertEquals(task.getStatus(), dto.getStatus());
    }

    @Test
    void testTaskDtoToTask() {
        TaskDTO dto = new TaskDTO();
        dto.setId(2L);
        dto.setTitle("DTO Task");
        dto.setDescription("Description DTO Task");
        dto.setStatus("DONE");

        Task task = mapper.taskDtoToTask(dto);

        assertNotNull(task);
        assertEquals(dto.getId(), task.getId());
        assertEquals(dto.getTitle(), task.getTitle());
        assertEquals(dto.getDescription(), task.getDescription());
        assertEquals(dto.getStatus(), task.getStatus());
    }
}
