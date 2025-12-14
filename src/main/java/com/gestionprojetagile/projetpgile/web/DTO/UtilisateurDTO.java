package com.gestionprojetagile.projetpgile.web.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class UtilisateurDTO {

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String password;
    private String role;
}
