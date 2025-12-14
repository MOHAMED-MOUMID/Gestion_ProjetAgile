package com.gestionprojetagile.ProjetAgile.web.mapping;

import com.gestionprojetagile.projetpgile.web.DTO.ProjectDTO;
import com.gestionprojetagile.projetpgile.web.Enities.Project;
import com.gestionprojetagile.projetpgile.web.mapping.ProjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.*;

class ProjectMapperTest {

    private ProjectMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(ProjectMapper.class);
    }

    @Test
    void testProjectToProjectDto() {
        Project project = new Project();
        project.setId(1L);
        project.setName("Project Test");
        project.setDescription("Description Project Test");

        ProjectDTO dto = mapper.projectToProjectDto(project);

        assertNotNull(dto);
        assertEquals(project.getId(), dto.getId());
        assertEquals(project.getName(), dto.getName());
        assertEquals(project.getDescription(), dto.getDescription());
    }

    @Test
    void testProjectDtoToProject() {
        ProjectDTO dto = new ProjectDTO();
        dto.setId(2L);
        dto.setName("DTO Project");
        dto.setDescription("Description DTO Project");

        Project project = mapper.projectDtoToProject(dto);

        assertNotNull(project);
        assertEquals(dto.getId(), project.getId());
        assertEquals(dto.getName(), project.getName());
        assertEquals(dto.getDescription(), project.getDescription());
    }
}
