package com.gestionprojetagile.ProjetAgile.web.controller;

import com.gestionprojetagile.projetpgile.web.DTO.EpicDTO;
import com.gestionprojetagile.projetpgile.web.Enities.Epic;
import com.gestionprojetagile.projetpgile.web.Enities.UserStory;
import com.gestionprojetagile.projetpgile.web.controller.EpicController;
import com.gestionprojetagile.projetpgile.web.mapping.EpicMapper;
import com.gestionprojetagile.projetpgile.web.service.interfaceservice.IEpic;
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
class EpicControllerTest {

    @Mock(lenient = true)
    private IEpic epicService;

    @Mock
    private EpicMapper epicMapper;

    @InjectMocks
    private EpicController epicController;

    private MockMvc mockMvc;

    // Objets de test réutilisables
    private final Epic epic = new Epic();
    private final EpicDTO epicDTO = new EpicDTO();
    private final List<Epic> epicList = Arrays.asList(epic, epic);
    private final List<UserStory> userStories = Arrays.asList(new UserStory(), new UserStory());

    @Test
    void createEpic() throws Exception {
        // Stub avec any() pour matcher n'importe quel DTO
        when(epicMapper.epicDtoToEpic(any(EpicDTO.class))).thenReturn(epic);
        when(epicService.createEpic(any(Epic.class))).thenReturn(epic);
        when(epicMapper.epicToEpicDto(any(Epic.class))).thenReturn(epicDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(epicController).build();

        mockMvc.perform(post("/api/epics/createEpic")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(epicDTO.getId()));

        verify(epicMapper).epicDtoToEpic(any(EpicDTO.class));
        verify(epicService).createEpic(any(Epic.class));
        verify(epicMapper).epicToEpicDto(any(Epic.class));
    }


    @Test
    void getEpicById() throws Exception {
        Long id = 1L;
        when(epicService.getEpicById(id)).thenReturn(epic);
        when(epicMapper.epicToEpicDto(epic)).thenReturn(epicDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(epicController).build();

        mockMvc.perform(get("/api/epics/getEpic/{id}", id))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        verify(epicService).getEpicById(id);
        verify(epicMapper).epicToEpicDto(epic);
    }

    @Test
    void getAllEpics() throws Exception {
        when(epicService.getAllEpics()).thenReturn(epicList);
        when(epicMapper.epicToEpicDto(any(Epic.class))).thenReturn(epicDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(epicController).build();

        mockMvc.perform(get("/api/epics/getEpics"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(2));

        verify(epicService).getAllEpics();
        verify(epicMapper, times(2)).epicToEpicDto(any(Epic.class));
    }

    @Test
    void updateEpic() throws Exception {
        Long id = 1L;

        when(epicMapper.epicDtoToEpic(any(EpicDTO.class))).thenReturn(epic);
        when(epicService.updateEpic(eq(id), eq(epic))).thenReturn(epic);
        when(epicMapper.epicToEpicDto(any(Epic.class))).thenReturn(epicDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(epicController).build();

        mockMvc.perform(put("/api/epics/modifyEpic/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk());

        verify(epicMapper).epicDtoToEpic(any(EpicDTO.class));
        verify(epicService).updateEpic(id, epic);
        verify(epicMapper).epicToEpicDto(any(Epic.class));
    }


    @Test
    void deleteEpic() throws Exception {
        Long id = 1L;
        doNothing().when(epicService).deleteEpic(id);

        mockMvc = MockMvcBuilders.standaloneSetup(epicController).build();

        mockMvc.perform(delete("/api/epics/deleteEpic/{id}", id))
                .andExpect(status().isNoContent());

        verify(epicService).deleteEpic(id);
    }

    @Test
    void getUserStoriesByEpicId() throws Exception {
        Long id = 1L;
        when(epicService.getUserStoriesByEpicId(id)).thenReturn(userStories);

        mockMvc = MockMvcBuilders.standaloneSetup(epicController).build();

        mockMvc.perform(get("/api/epics/{id}/user-stories", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

        verify(epicService).getUserStoriesByEpicId(id);
    }

    @Test
    void decomposeEpic() throws Exception {
        Long id = 1L;
        when(epicService.decouperEpic(eq(id), eq(userStories))).thenReturn(userStories);

        mockMvc = MockMvcBuilders.standaloneSetup(epicController).build();

        mockMvc.perform(post("/api/epics/{id}/decompose", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("[]")) // liste vide pour simplifier
                .andExpect(status().isOk());

        verify(epicService).decouperEpic(eq(id), anyList());
    }

    @Test
    void removeUserStoryFromEpic() throws Exception {
        Long epicId = 1L;
        Long userStoryId = 2L;
        doNothing().when(epicService).deleteUserStoryEpic(epicId, userStoryId);

        mockMvc = MockMvcBuilders.standaloneSetup(epicController).build();

        mockMvc.perform(delete("/api/epics/{epicId}/user-stories/{userStoryId}", epicId, userStoryId))
                .andExpect(status().isNoContent());

        verify(epicService).deleteUserStoryEpic(epicId, userStoryId);
    }
}