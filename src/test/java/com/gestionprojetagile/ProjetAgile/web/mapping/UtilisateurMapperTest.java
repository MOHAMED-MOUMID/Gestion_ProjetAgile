package com.gestionprojetagile.ProjetAgile.web.mapping;

import com.gestionprojetagile.projetpgile.web.DTO.UtilisateurDTO;
import com.gestionprojetagile.projetpgile.web.Enities.Utilisateur;
import com.gestionprojetagile.projetpgile.web.mapping.UtilisateurMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.*;

class UtilisateurMapperTest {

    private UtilisateurMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(UtilisateurMapper.class);
    }

    @Test
    void testUtilisateurToUtilisateurDto() {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setId(1L);
        utilisateur.setNom("NomTest");
        utilisateur.setPrenom("PrenomTest");
        utilisateur.setEmail("test@example.com");
        utilisateur.setPassword("password123");
        utilisateur.setRole("ADMIN");

        UtilisateurDTO dto = mapper.utilisateurToUtilisateurDto(utilisateur);

        assertNotNull(dto);
        assertEquals(utilisateur.getId(), dto.getId());
        assertEquals(utilisateur.getNom(), dto.getNom());
        assertEquals(utilisateur.getPrenom(), dto.getPrenom());
        assertEquals(utilisateur.getEmail(), dto.getEmail());
        assertEquals(utilisateur.getPassword(), dto.getPassword());
        assertEquals(utilisateur.getRole(), dto.getRole());
    }

    @Test
    void testUtilisateurDtoToUtilisateur() {
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setId(2L);
        dto.setNom("NomDTO");
        dto.setPrenom("PrenomDTO");
        dto.setEmail("dto@example.com");
        dto.setPassword("dtoPass123");
        dto.setRole("USER");

        Utilisateur utilisateur = mapper.utilisateurDtoToUtilisateur(dto);

        assertNotNull(utilisateur);
        assertEquals(dto.getId(), utilisateur.getId());
        assertEquals(dto.getNom(), utilisateur.getNom());
        assertEquals(dto.getPrenom(), utilisateur.getPrenom());
        assertEquals(dto.getEmail(), utilisateur.getEmail());
        assertEquals(dto.getPassword(), utilisateur.getPassword());
        assertEquals(dto.getRole(), utilisateur.getRole());
    }
}
