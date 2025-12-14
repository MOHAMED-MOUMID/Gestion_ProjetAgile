package com.gestionprojetagile.projetpgile.web.service.interfaceservice;


import com.gestionprojetagile.projetpgile.web.Enities.Utilisateur;

import java.util.List;

public interface IUtilisateur {
        Utilisateur createUser(Utilisateur utilisateur);
        Utilisateur getUserById(Long id);
        List<Utilisateur> getAllUsers();
        Utilisateur updateUser(Long id, Utilisateur utilisateur);
        void deleteUser(Long id);
        Utilisateur findByUsername(String username);
        Utilisateur findByEmail(String email);
}
