package com.gestionprojetagile.ProjetAgile.web.mapping;

import com.gestionprojetagile.projetpgile.web.DTO.SprintBacklogDTO;
import com.gestionprojetagile.projetpgile.web.Enities.SprintBacklog;
import com.gestionprojetagile.projetpgile.web.mapping.SprintBacklogMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class SprintBacklogMapperTest {

    private SprintBacklogMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(SprintBacklogMapper.class);
    }

    @Test
    void testSprintBlToSpringBlDto() {
        SprintBacklog sprint = new SprintBacklog();
        sprint.setId(1L);
        sprint.setName("Sprint Test");
        sprint.setStartDate(new Date());
        sprint.setEndDate(new Date());

        SprintBacklogDTO dto = mapper.sprintBlToSpringBlDto(sprint);

        assertNotNull(dto);
        assertEquals(sprint.getId(), dto.getId());
        assertEquals(sprint.getName(), dto.getName());
        assertEquals(sprint.getStartDate(), dto.getStartDate());
        assertEquals(sprint.getEndDate(), dto.getEndDate());
    }

    @Test
    void testSprintBlDtoToSprintBl() {
        SprintBacklogDTO dto = new SprintBacklogDTO();
        dto.setId(2L);
        dto.setName("DTO Sprint");
        Date start = new Date();
        Date end = new Date();
        dto.setStartDate(start);
        dto.setEndDate(end);

        SprintBacklog sprint = mapper.sprintBlDtoToSprintBl(dto);

        assertNotNull(sprint);
        assertEquals(dto.getId(), sprint.getId());
        assertEquals(dto.getName(), sprint.getName());
        assertEquals(dto.getStartDate(), sprint.getStartDate());
        assertEquals(dto.getEndDate(), sprint.getEndDate());
    }
}
