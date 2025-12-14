package com.gestionprojetagile.projetpgile.web.repositories;


import com.gestionprojetagile.projetpgile.web.Enities.ProductBacklog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdBacklogRepo extends JpaRepository <ProductBacklog,Long> {



}
