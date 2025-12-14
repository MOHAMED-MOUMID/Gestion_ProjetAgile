package com.gestionprojetagile.projetpgile.web.service.interfaceservice;



import com.gestionprojetagile.projetpgile.web.Enities.ProductBacklog;

import java.util.List;

public interface IProductBacklog {

    //Gestion des ProductBacklog
    ProductBacklog createProductBacklog(ProductBacklog productBacklog);
    ProductBacklog getProductBacklogById(Long id);
    List<ProductBacklog> getAllProductBacklogs();
    ProductBacklog updateProductBacklog(Long id, ProductBacklog productBacklog);
    void deleteProductBacklog(Long id);














}
