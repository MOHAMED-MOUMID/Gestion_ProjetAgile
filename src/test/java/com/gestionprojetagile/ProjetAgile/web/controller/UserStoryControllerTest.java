package com.gestionprojetagile.ProjetAgile.web.controller;

import com.gestionprojetagile.projetpgile.web.DTO.UserStoryDTO;
import com.gestionprojetagile.projetpgile.web.Enities.UserStory; // À corriger en "Entities" dans votre projet
import com.gestionprojetagile.projetpgile.web.controller.UserStoryController;
import com.gestionprojetagile.projetpgile.web.mapping.UserStoryMapper;
import com.gestionprojetagile.projetpgile.web.service.interfaceservice.IUserStory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserStoryControllerTest {

    @Mock
    private IUserStory userStoryService;

    @Mock
    private UserStoryMapper userStoryMapper;

    @InjectMocks
    private UserStoryController userStoryController;

    @Test
    void createUserStory() {
        UserStoryDTO userStoryDTO = new UserStoryDTO();
        UserStory userStory = new UserStory();
        UserStory createdUserStory = new UserStory();

        when(userStoryMapper.userStoryDtoToUserStory(any(UserStoryDTO.class))).thenReturn(userStory);
        when(userStoryService.createUserStory(any(UserStory.class))).thenReturn(createdUserStory);
        when(userStoryMapper.userStoryToUserStoryDto(any(UserStory.class))).thenReturn(userStoryDTO);

        ResponseEntity<UserStoryDTO> response = userStoryController.createUserStory(userStoryDTO);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(userStoryDTO, response.getBody());

        verify(userStoryMapper).userStoryDtoToUserStory(any(UserStoryDTO.class));
        verify(userStoryService).createUserStory(userStory);
        verify(userStoryMapper).userStoryToUserStoryDto(createdUserStory);
    }


    @Test
    void getUserStoryById() {
        // Given
        Long id = 1L;
        UserStory userStory = new UserStory();
        UserStoryDTO userStoryDTO = new UserStoryDTO();

        when(userStoryService.getUserStoryById(id)).thenReturn(userStory);
        when(userStoryMapper.userStoryToUserStoryDto(userStory)).thenReturn(userStoryDTO);

        // When
        ResponseEntity<UserStoryDTO> response = userStoryController.getUserStoryById(id);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(userStoryDTO, response.getBody());
        verify(userStoryService).getUserStoryById(id);
    }

    @Test
    void getAllUserStories() {
        // Given
        UserStory us1 = new UserStory();
        UserStory us2 = new UserStory();
        List<UserStory> userStories = Arrays.asList(us1, us2);

        UserStoryDTO dto1 = new UserStoryDTO();
        UserStoryDTO dto2 = new UserStoryDTO();

        when(userStoryService.getAllUserStories()).thenReturn(userStories);
        when(userStoryMapper.userStoryToUserStoryDto(us1)).thenReturn(dto1);
        when(userStoryMapper.userStoryToUserStoryDto(us2)).thenReturn(dto2);

        // When
        ResponseEntity<List<UserStoryDTO>> response = userStoryController.getAllUserStories();

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
        assertTrue(response.getBody().contains(dto1));
        assertTrue(response.getBody().contains(dto2));
    }

    @Test
    void updateUserStory() {
        // Given
        Long id = 1L;
        UserStoryDTO userStoryDTO = new UserStoryDTO();
        UserStory userStory = new UserStory();
        UserStory updatedUserStory = new UserStory();

        when(userStoryMapper.userStoryDtoToUserStory(userStoryDTO)).thenReturn(userStory);
        when(userStoryService.updateUserStory(id, userStory)).thenReturn(updatedUserStory);
        when(userStoryMapper.userStoryToUserStoryDto(updatedUserStory)).thenReturn(userStoryDTO);

        // When
        ResponseEntity<UserStoryDTO> response = userStoryController.updateUserStory(id, userStoryDTO);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(userStoryDTO, response.getBody());
        verify(userStoryService).updateUserStory(id, userStory);
    }

    @Test
    void deleteUserStory() {
        // Given
        Long id = 1L;
        doNothing().when(userStoryService).deleteUserStory(id);

        // When
        ResponseEntity<Void> response = userStoryController.deleteUserStory(id);

        // Then
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(userStoryService).deleteUserStory(id);
    }

    @Test
    void updateStatus() {
        // Given
        Long id = 1L;
        String newStatus = "DONE";
        UserStory updatedUserStory = new UserStory();
        UserStoryDTO userStoryDTO = new UserStoryDTO();

        when(userStoryService.updateUserStoryStatus(id, newStatus)).thenReturn(updatedUserStory);
        when(userStoryMapper.userStoryToUserStoryDto(updatedUserStory)).thenReturn(userStoryDTO);

        // When
        ResponseEntity<UserStoryDTO> response = userStoryController.updateStatus(id, newStatus);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(userStoryDTO, response.getBody());
        verify(userStoryService).updateUserStoryStatus(id, newStatus);
    }

    @Test
    void getByProductBacklog() {
        // Given
        Long productBacklogId = 10L;
        UserStory us1 = new UserStory();
        UserStory us2 = new UserStory();
        Collection<UserStory> userStories = Arrays.asList(us1, us2);

        UserStoryDTO dto1 = new UserStoryDTO();
        UserStoryDTO dto2 = new UserStoryDTO();

        when(userStoryService.getUserStoriesByProductBacklogId(productBacklogId)).thenReturn(userStories);
        when(userStoryMapper.userStoryToUserStoryDto(us1)).thenReturn(dto1);
        when(userStoryMapper.userStoryToUserStoryDto(us2)).thenReturn(dto2);

        // When
        ResponseEntity<List<UserStoryDTO>> response = userStoryController.getByProductBacklog(productBacklogId);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
        assertTrue(response.getBody().contains(dto1));
        assertTrue(response.getBody().contains(dto2));
    }

    @Test
    void getByEpic() {
        // Given
        Long epicId = 5L;
        UserStory us1 = new UserStory();
        UserStory us2 = new UserStory();
        Collection<UserStory> userStories = Arrays.asList(us1, us2);

        UserStoryDTO dto1 = new UserStoryDTO();
        UserStoryDTO dto2 = new UserStoryDTO();

        when(userStoryService.getUserStoriesByEpicId(epicId)).thenReturn(userStories);
        when(userStoryMapper.userStoryToUserStoryDto(us1)).thenReturn(dto1);
        when(userStoryMapper.userStoryToUserStoryDto(us2)).thenReturn(dto2);

        // When
        ResponseEntity<List<UserStoryDTO>> response = userStoryController.getByEpic(epicId);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
        assertTrue(response.getBody().contains(dto1));
        assertTrue(response.getBody().contains(dto2));
    }

    @Test
    void prioritizeProductBacklogStories() {
        // Given
        long productBacklogId = 10L;
        doNothing().when(userStoryService).prioritizeUserStoriesProdBl(productBacklogId);

        // When
        ResponseEntity<Void> response = userStoryController.prioritizeProductBacklogStories(productBacklogId);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(userStoryService).prioritizeUserStoriesProdBl(productBacklogId);
    }

    @Test
    void prioritizeSprintBacklogStories() {
        // Given
        long sprintBacklogId = 20L;
        doNothing().when(userStoryService).prioritizeUserStoriesSprintBl(sprintBacklogId);

        // When
        ResponseEntity<Void> response = userStoryController.prioritizeSprintBacklogStories(sprintBacklogId);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(userStoryService).prioritizeUserStoriesSprintBl(sprintBacklogId);
    }
}