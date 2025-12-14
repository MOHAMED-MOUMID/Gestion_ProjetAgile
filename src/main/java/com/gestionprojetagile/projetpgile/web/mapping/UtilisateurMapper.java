package com.gestionprojetagile.projetpgile.web.mapping;



import com.gestionprojetagile.projetpgile.web.DTO.UtilisateurDTO;
import com.gestionprojetagile.projetpgile.web.Enities.Utilisateur;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UtilisateurMapper {
    UtilisateurDTO utilisateurToUtilisateurDto(Utilisateur utilisateur);
    Utilisateur utilisateurDtoToUtilisateur(UtilisateurDTO utilisateurDTO);
}
