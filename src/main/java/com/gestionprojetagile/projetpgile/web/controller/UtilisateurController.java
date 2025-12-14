package com.gestionprojetagile.projetpgile.web.controller;

import com.gestionprojetagile.projetpgile.web.DTO.UtilisateurDTO;
import com.gestionprojetagile.projetpgile.web.Enities.Utilisateur;
import com.gestionprojetagile.projetpgile.web.mapping.UtilisateurMapper;
import com.gestionprojetagile.projetpgile.web.service.interfaceservice.IUtilisateur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/utilisateur")
public class UtilisateurController {

    private final UtilisateurMapper mapper;
    private final IUtilisateur userService;

    @Autowired
    public UtilisateurController(IUtilisateur utilisateur,
                                 @Qualifier("utilisateurMapperImpl") UtilisateurMapper mapper) {
        this.mapper = mapper;
        this.userService = utilisateur;
    }

    @PostMapping("/createUser")
    public ResponseEntity<UtilisateurDTO> createUser(@RequestBody UtilisateurDTO userDto) {
        Utilisateur utilisateur = mapper.utilisateurDtoToUtilisateur(userDto);
        Utilisateur createdUtilisateur = userService.createUser(utilisateur);
        UtilisateurDTO createdUserDto = mapper.utilisateurToUtilisateurDto(createdUtilisateur);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUserDto);
    }

    @GetMapping("/getUser/{id}")
    public ResponseEntity<UtilisateurDTO> getUser(@PathVariable Long id) {
        Utilisateur utilisateur = userService.getUserById(id);
        if (utilisateur == null) {
            return ResponseEntity.notFound().build();
        }
        UtilisateurDTO userDTO = mapper.utilisateurToUtilisateurDto(utilisateur);
        return ResponseEntity.ok(userDTO);
    }

    @GetMapping("/getUsers")
    public ResponseEntity<List<UtilisateurDTO>> getAllUser() {
        List<Utilisateur> utilisateurs = userService.getAllUsers();
        List<UtilisateurDTO> userDtos = utilisateurs.stream()
                .map(mapper::utilisateurToUtilisateurDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(userDtos);
    }

    @PutMapping("/modifierUser/{id}")
    public ResponseEntity<UtilisateurDTO> modifierUser(@PathVariable long id,
                                                       @RequestBody UtilisateurDTO utilisateurDTO) {
        Utilisateur utilisateur = mapper.utilisateurDtoToUtilisateur(utilisateurDTO);
        Utilisateur utilisateurModified = userService.updateUser(id, utilisateur);
        UtilisateurDTO utilisateurDTO1 = mapper.utilisateurToUtilisateurDto(utilisateurModified);
        return ResponseEntity.ok(utilisateurDTO1);
    }

    @DeleteMapping("/supprimerUser/{id}")
    public ResponseEntity<Void> supprimerUser(@PathVariable long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok().build();

    }
}
