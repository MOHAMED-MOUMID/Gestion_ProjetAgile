package com.gestionprojetagile.ProjetAgile.web.controller;

import com.gestionprojetagile.projetpgile.web.DTO.UtilisateurDTO;
import com.gestionprojetagile.projetpgile.web.Enities.Utilisateur;
import com.gestionprojetagile.projetpgile.web.controller.UtilisateurController;
import com.gestionprojetagile.projetpgile.web.mapping.UtilisateurMapper;
import com.gestionprojetagile.projetpgile.web.service.interfaceservice.IUtilisateur;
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
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UtilisateurControllerTest {

    @Mock
    private IUtilisateur userService;

    @Mock
    private UtilisateurMapper mapper;

    @InjectMocks
    private UtilisateurController utilisateurController;

    @Test
    void createUser() {
        UtilisateurDTO dto = new UtilisateurDTO();
        Utilisateur utilisateur = new Utilisateur();
        Utilisateur createdUtilisateur = new Utilisateur();

        when(mapper.utilisateurDtoToUtilisateur(any(UtilisateurDTO.class))).thenReturn(utilisateur);
        when(userService.createUser(any(Utilisateur.class))).thenReturn(createdUtilisateur);
        when(mapper.utilisateurToUtilisateurDto(any(Utilisateur.class))).thenReturn(dto);

        ResponseEntity<UtilisateurDTO> response = utilisateurController.createUser(dto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(dto, response.getBody());

        verify(mapper).utilisateurDtoToUtilisateur(any(UtilisateurDTO.class));
        verify(userService).createUser(utilisateur);
        verify(mapper).utilisateurToUtilisateurDto(createdUtilisateur);
    }


    @Test
    void getUser() {
        // Given
        Long id = 1L;
        Utilisateur utilisateur = new Utilisateur();
        UtilisateurDTO dto = new UtilisateurDTO();

        when(userService.getUserById(id)).thenReturn(utilisateur);
        when(mapper.utilisateurToUtilisateurDto(utilisateur)).thenReturn(dto);

        // When
        ResponseEntity<UtilisateurDTO> response =
                utilisateurController.getUser(id);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(dto, response.getBody());

        verify(userService).getUserById(id);
    }

    @Test
    void getUser_NotFound() {
        // Given
        Long id = 1L;
        when(userService.getUserById(id)).thenReturn(null);

        // When
        ResponseEntity<UtilisateurDTO> response =
                utilisateurController.getUser(id);

        // Then
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void getAllUser() {
        // Given
        Utilisateur u1 = new Utilisateur();
        Utilisateur u2 = new Utilisateur();
        List<Utilisateur> users = Arrays.asList(u1, u2);

        UtilisateurDTO dto1 = new UtilisateurDTO();
        UtilisateurDTO dto2 = new UtilisateurDTO();

        when(userService.getAllUsers()).thenReturn(users);
        when(mapper.utilisateurToUtilisateurDto(u1)).thenReturn(dto1);
        when(mapper.utilisateurToUtilisateurDto(u2)).thenReturn(dto2);

        // When
        ResponseEntity<List<UtilisateurDTO>> response =
                utilisateurController.getAllUser();

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
        assertTrue(response.getBody().contains(dto1));
        assertTrue(response.getBody().contains(dto2));
    }

    @Test
    void modifierUser() {
        // Given
        long id = 1L;
        UtilisateurDTO dto = new UtilisateurDTO();
        Utilisateur utilisateur = new Utilisateur();
        Utilisateur updatedUtilisateur = new Utilisateur();

        when(mapper.utilisateurDtoToUtilisateur(dto)).thenReturn(utilisateur);
        when(userService.updateUser(id, utilisateur)).thenReturn(updatedUtilisateur);
        when(mapper.utilisateurToUtilisateurDto(updatedUtilisateur)).thenReturn(dto);

        // When
        ResponseEntity<UtilisateurDTO> response =
                utilisateurController.modifierUser(id, dto);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(dto, response.getBody());

        verify(userService).updateUser(id, utilisateur);
    }

    @Test
    void supprimerUser() {
        // Given
        long id = 1L;
        doNothing().when(userService).deleteUser(id);

        // When
        ResponseEntity<Void> response =
                utilisateurController.supprimerUser(id);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(userService).deleteUser(id);
    }
}
