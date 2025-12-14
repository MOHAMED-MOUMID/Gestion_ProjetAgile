package com.gestionprojetagile.ProjetAgile.web.controller;

import com.gestionprojetagile.projetpgile.web.DTO.TaskDTO;
import com.gestionprojetagile.projetpgile.web.Enities.Task; // Attention : probablement une faute de frappe, devrait être Entities
import com.gestionprojetagile.projetpgile.web.controller.TaskController;
import com.gestionprojetagile.projetpgile.web.mapping.TaskMapper;
import com.gestionprojetagile.projetpgile.web.service.interfaceservice.ITask;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskControllerTest {

    @Mock
    private ITask taskService;

    @Mock
    private TaskMapper taskMapper;

    @InjectMocks
    private TaskController taskController;

    @Test
    void createTask() {
        Long userStoryId = 1L;
        TaskDTO taskDTO = new TaskDTO();
        Task task = new Task();
        Task createdTask = new Task();

        when(taskMapper.taskDtoToTask(any(TaskDTO.class))).thenReturn(task);
        when(taskService.createTask(eq(userStoryId), eq(task))).thenReturn(createdTask);
        when(taskMapper.taskToTaskDto(any(Task.class))).thenReturn(taskDTO);

        ResponseEntity<TaskDTO> response = taskController.createTask(userStoryId, taskDTO);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(taskDTO, response.getBody());

        verify(taskMapper).taskDtoToTask(any(TaskDTO.class));
        verify(taskService).createTask(userStoryId, task);
        verify(taskMapper).taskToTaskDto(createdTask);
    }


    @Test
    void getTaskById() {
        // Given
        Long id = 1L;
        Task task = new Task();
        TaskDTO taskDTO = new TaskDTO();

        when(taskService.getTaskById(id)).thenReturn(task);
        when(taskMapper.taskToTaskDto(task)).thenReturn(taskDTO);

        // When
        ResponseEntity<TaskDTO> response = taskController.getTaskById(id);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(taskDTO, response.getBody());
        verify(taskService).getTaskById(id);
    }

    @Test
    void getTasksByUserStory() {
        // Given
        Long userStoryId = 1L;
        Task task1 = new Task();
        Task task2 = new Task();
        List<Task> tasks = Arrays.asList(task1, task2);

        TaskDTO dto1 = new TaskDTO();
        TaskDTO dto2 = new TaskDTO();
        List<TaskDTO> expectedDtos = Arrays.asList(dto1, dto2);

        when(taskService.getTasksByUserStoryId(userStoryId)).thenReturn(tasks);
        when(taskMapper.taskToTaskDto(task1)).thenReturn(dto1);
        when(taskMapper.taskToTaskDto(task2)).thenReturn(dto2);

        // When
        ResponseEntity<List<TaskDTO>> response = taskController.getTasksByUserStory(userStoryId);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(expectedDtos, response.getBody());
        assertEquals(2, response.getBody().size());
    }

    @Test
    void updateTask() {
        // Given
        Long id = 1L;
        TaskDTO taskDTO = new TaskDTO();
        Task task = new Task();
        Task updatedTask = new Task();

        when(taskMapper.taskDtoToTask(taskDTO)).thenReturn(task);
        when(taskService.updateTask(id, task)).thenReturn(updatedTask);
        when(taskMapper.taskToTaskDto(updatedTask)).thenReturn(taskDTO);

        // When
        ResponseEntity<TaskDTO> response = taskController.updateTask(id, taskDTO);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(taskDTO, response.getBody());
        verify(taskService).updateTask(id, task);
    }

    @Test
    void deleteTask() {
        // Given
        Long id = 1L;
        doNothing().when(taskService).deleteTask(id);

        // When
        ResponseEntity<Void> response = taskController.deleteTask(id);

        // Then
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(taskService).deleteTask(id);
    }

    @Test
    void updateTaskStatus() {
        // Given
        Long id = 1L;
        String newStatus = "DONE";
        Task updatedTask = new Task();
        TaskDTO taskDTO = new TaskDTO();

        when(taskService.updateTaskStatus(id, newStatus)).thenReturn(updatedTask);
        when(taskMapper.taskToTaskDto(updatedTask)).thenReturn(taskDTO);

        // When
        ResponseEntity<TaskDTO> response = taskController.updateTaskStatus(id, newStatus);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(taskDTO, response.getBody());
        verify(taskService).updateTaskStatus(id, newStatus);
    }

    @Test
    void getTasksByAssignee() {
        // Given
        Long userId = 5L;
        Task task1 = new Task();
        Task task2 = new Task();
        List<Task> tasks = Arrays.asList(task1, task2);

        TaskDTO dto1 = new TaskDTO();
        TaskDTO dto2 = new TaskDTO();

        when(taskService.getTasksByAssignedUserId(userId)).thenReturn(tasks);
        when(taskMapper.taskToTaskDto(task1)).thenReturn(dto1);
        when(taskMapper.taskToTaskDto(task2)).thenReturn(dto2);

        // When
        ResponseEntity<List<TaskDTO>> response = taskController.getTasksByAssignee(userId);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
        assertTrue(response.getBody().contains(dto1));
        assertTrue(response.getBody().contains(dto2));
    }
}