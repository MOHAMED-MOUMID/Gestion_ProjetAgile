package com.gestionprojetagile.ProjetAgile.web.controller;

import com.gestionprojetagile.projetpgile.web.DTO.ProjectDTO;
import com.gestionprojetagile.projetpgile.web.Enities.Project;
import com.gestionprojetagile.projetpgile.web.controller.ProjetController;
import com.gestionprojetagile.projetpgile.web.mapping.ProjectMapper;
import com.gestionprojetagile.projetpgile.web.service.interfaceservice.IProject;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProject projectService;

    @Mock
    private ProjectMapper projectMapper;

    @InjectMocks
    private ProjetController projetController;

    private MockMvc mockMvc;

    // Objets de test réutilisables
    private final Project project = new Project();
    private final ProjectDTO projectDTO = new ProjectDTO();
    private final List<Project> projectList = Arrays.asList(project, project);

    @Test
    void createProject() throws Exception {
        when(projectMapper.projectDtoToProject(any(ProjectDTO.class))).thenReturn(project);
        when(projectService.createProject(any(Project.class))).thenReturn(project);
        when(projectMapper.projectToProjectDto(any(Project.class))).thenReturn(projectDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(projetController).build();

        mockMvc.perform(post("/api/projects/createProject")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        verify(projectMapper).projectDtoToProject(any(ProjectDTO.class));
        verify(projectService).createProject(any(Project.class));
        verify(projectMapper).projectToProjectDto(any(Project.class));
    }


    @Test
    void getProjectById() throws Exception {
        Long id = 1L;
        when(projectService.getProjectById(id)).thenReturn(project);
        when(projectMapper.projectToProjectDto(project)).thenReturn(projectDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(projetController).build();

        mockMvc.perform(get("/api/projects/getProject/{id}", id))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        verify(projectService).getProjectById(id);
        verify(projectMapper).projectToProjectDto(project);
    }

    @Test
    void getAllProjects() throws Exception {
        when(projectService.getAllProjects()).thenReturn(projectList);
        when(projectMapper.projectToProjectDto(any(Project.class))).thenReturn(projectDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(projetController).build();

        mockMvc.perform(get("/api/projects/getProjects"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(2));

        verify(projectService).getAllProjects();
        verify(projectMapper, times(2)).projectToProjectDto(any(Project.class));
    }

    @Test
    void updateProject() throws Exception {
        Long id = 1L;

        when(projectMapper.projectDtoToProject(any(ProjectDTO.class))).thenReturn(project);
        when(projectService.updateProject(eq(id), eq(project))).thenReturn(project);
        when(projectMapper.projectToProjectDto(any(Project.class))).thenReturn(projectDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(projetController).build();

        mockMvc.perform(put("/api/projects/updateProject/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        verify(projectMapper).projectDtoToProject(any(ProjectDTO.class));
        verify(projectService).updateProject(id, project);
        verify(projectMapper).projectToProjectDto(any(Project.class));
    }


    @Test
    void deleteProject() throws Exception {
        Long id = 1L;
        doNothing().when(projectService).deleteProject(id);

        mockMvc = MockMvcBuilders.standaloneSetup(projetController).build();

        mockMvc.perform(delete("/api/projects/deleteProject/{id}", id))
                .andExpect(status().isNoContent());

        verify(projectService).deleteProject(id);
    }
}