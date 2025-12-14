package com.gestionprojetagile.ProjetAgile.web.controller;

import com.gestionprojetagile.projetpgile.web.DTO.SprintBacklogDTO;
import com.gestionprojetagile.projetpgile.web.DTO.TaskDTO;
import com.gestionprojetagile.projetpgile.web.DTO.UserStoryDTO;
import com.gestionprojetagile.projetpgile.web.Enities.SprintBacklog;
import com.gestionprojetagile.projetpgile.web.Enities.Task;
import com.gestionprojetagile.projetpgile.web.Enities.UserStory;
import com.gestionprojetagile.projetpgile.web.controller.SprintBacklogController;
import com.gestionprojetagile.projetpgile.web.mapping.SprintBacklogMapper;
import com.gestionprojetagile.projetpgile.web.mapping.TaskMapper;
import com.gestionprojetagile.projetpgile.web.mapping.UserStoryMapper;
import com.gestionprojetagile.projetpgile.web.service.interfaceservice.ISprintBacklog;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class SprintBacklogControllerTest {

    @Mock
    private ISprintBacklog sprintBacklogService;

    @Mock
    private SprintBacklogMapper sprintBacklogMapper;

    @Mock
    private UserStoryMapper userStoryMapper;

    @Mock
    private TaskMapper taskMapper;

    @InjectMocks
    private SprintBacklogController sprintBacklogController;

    private MockMvc mockMvc;

    // Objets de test
    private final SprintBacklog sprintBacklog = new SprintBacklog();
    private final SprintBacklogDTO sprintBacklogDTO = new SprintBacklogDTO();
    private final UserStory userStory = new UserStory();
    private final Task task = new Task();
    private final TaskDTO taskDTO = new TaskDTO();

    @Test
    void createSprintBacklog() throws Exception {
        when(sprintBacklogMapper.sprintBlDtoToSprintBl(any(SprintBacklogDTO.class))).thenReturn(sprintBacklog);
        when(sprintBacklogService.createSprintBacklog(any(SprintBacklog.class))).thenReturn(sprintBacklog);
        when(sprintBacklogMapper.sprintBlToSpringBlDto(any(SprintBacklog.class))).thenReturn(sprintBacklogDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(sprintBacklogController).build();

        mockMvc.perform(post("/api/sprint-backlogs/createSpringBacklog")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        verify(sprintBacklogMapper).sprintBlDtoToSprintBl(any(SprintBacklogDTO.class));
        verify(sprintBacklogService).createSprintBacklog(any(SprintBacklog.class));
        verify(sprintBacklogMapper).sprintBlToSpringBlDto(any(SprintBacklog.class));
    }


    @Test
    void getSprintBacklogById() throws Exception {
        Long id = 1L;
        when(sprintBacklogService.getSprintBacklogById(id)).thenReturn(sprintBacklog);
        when(sprintBacklogMapper.sprintBlToSpringBlDto(sprintBacklog)).thenReturn(sprintBacklogDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(sprintBacklogController).build();

        mockMvc.perform(get("/api/sprint-backlogs/getSprintBacklog/{id}", id))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        verify(sprintBacklogService).getSprintBacklogById(id);
        verify(sprintBacklogMapper).sprintBlToSpringBlDto(sprintBacklog);
    }

    @Test
    void updateSprintBacklog() throws Exception {
        Long id = 1L;

        when(sprintBacklogMapper.sprintBlDtoToSprintBl(any(SprintBacklogDTO.class))).thenReturn(sprintBacklog);
        when(sprintBacklogService.updateSprintBacklog(eq(id), eq(sprintBacklog))).thenReturn(sprintBacklog);
        when(sprintBacklogMapper.sprintBlToSpringBlDto(any(SprintBacklog.class))).thenReturn(sprintBacklogDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(sprintBacklogController).build();

        mockMvc.perform(put("/api/sprint-backlogs/modifySprintBacklog/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        verify(sprintBacklogMapper).sprintBlDtoToSprintBl(any(SprintBacklogDTO.class));
        verify(sprintBacklogService).updateSprintBacklog(id, sprintBacklog);
        verify(sprintBacklogMapper).sprintBlToSpringBlDto(any(SprintBacklog.class));
    }


    @Test
    void deleteSprintBacklog() throws Exception {
        Long id = 1L;
        doNothing().when(sprintBacklogService).deleteSprintBacklog(id);

        mockMvc = MockMvcBuilders.standaloneSetup(sprintBacklogController).build();

        mockMvc.perform(delete("/api/sprint-backlogs/deleteSprintBacklog/{id}", id))
                .andExpect(status().isNoContent());

        verify(sprintBacklogService).deleteSprintBacklog(id);
    }

    @Test
    void addUserStoryToSprint() throws Exception {
        Long sprintId = 1L;

        when(userStoryMapper.userStoryDtoToUserStory(any(UserStoryDTO.class))).thenReturn(userStory);
        doNothing().when(sprintBacklogService).addUserStoriesToSprintBl(eq(sprintId), eq(userStory));

        mockMvc = MockMvcBuilders.standaloneSetup(sprintBacklogController).build();

        mockMvc.perform(post("/api/sprint-backlogs/{id}/user-stories", sprintId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk());

        verify(userStoryMapper).userStoryDtoToUserStory(any(UserStoryDTO.class));
        verify(sprintBacklogService).addUserStoriesToSprintBl(sprintId, userStory);
    }


    @Test
    void removeUserStoryFromSprint() throws Exception {
        Long sprintId = 1L;
        Long userStoryId = 2L;
        doNothing().when(sprintBacklogService).removeUserStoryFromSprintBacklog(sprintId, userStoryId);

        mockMvc = MockMvcBuilders.standaloneSetup(sprintBacklogController).build();

        mockMvc.perform(delete("/api/sprint-backlogs/{sprintId}/user-stories/{userStoryId}", sprintId, userStoryId))
                .andExpect(status().isNoContent());

        verify(sprintBacklogService).removeUserStoryFromSprintBacklog(sprintId, userStoryId);
    }

    @Test
    void addTaskToUserStory() throws Exception {
        Long userStoryId = 1L;

        when(taskMapper.taskDtoToTask(any(TaskDTO.class))).thenReturn(task);
        when(sprintBacklogService.addTaskToUserStoryInSprintBacklog(eq(userStoryId), eq(task))).thenReturn(task);
        when(taskMapper.taskToTaskDto(any(Task.class))).thenReturn(taskDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(sprintBacklogController).build();

        mockMvc.perform(post("/api/sprint-backlogs/user-stories/{userStoryId}/tasks", userStoryId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        verify(taskMapper).taskDtoToTask(any(TaskDTO.class));
        verify(sprintBacklogService).addTaskToUserStoryInSprintBacklog(userStoryId, task);
        verify(taskMapper).taskToTaskDto(any(Task.class));
    }


    @Test
    void deleteTaskFromSprint() throws Exception {
        Long sprintId = 1L;
        Long taskId = 2L;
        doNothing().when(sprintBacklogService).deleteTasksFromUserStory(sprintId, taskId);

        mockMvc = MockMvcBuilders.standaloneSetup(sprintBacklogController).build();

        mockMvc.perform(delete("/api/sprint-backlogs/{sprintId}/tasks/{taskId}", sprintId, taskId))
                .andExpect(status().isNoContent());

        verify(sprintBacklogService).deleteTasksFromUserStory(sprintId, taskId);
    }
}