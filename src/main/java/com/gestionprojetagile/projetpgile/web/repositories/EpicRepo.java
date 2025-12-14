package com.gestionprojetagile.projetpgile.web.repositories;

import com.gestionprojetagile.projetpgile.web.Enities.Epic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EpicRepo extends JpaRepository <Epic, Long> {
}
