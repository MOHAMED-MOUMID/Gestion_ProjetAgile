package com.gestionprojetagile.projetpgile.web.service.implservice;

import com.gestionprojetagile.projetpgile.web.Enities.ProductBacklog;
import com.gestionprojetagile.projetpgile.web.exceptions.ProductBlNotFoundException;
import com.gestionprojetagile.projetpgile.web.repositories.ProdBacklogRepo;
import com.gestionprojetagile.projetpgile.web.service.interfaceservice.IProductBacklog;
import com.gestionprojetagile.projetpgile.web.exceptions.ProductBlCreationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductBacklogImpl implements IProductBacklog {

    private static final Logger logger = LoggerFactory.getLogger(ProductBacklogImpl.class);

    private final ProdBacklogRepo productBacklogRepo;

    public ProductBacklogImpl(ProdBacklogRepo productBacklogRepo) {
        this.productBacklogRepo = productBacklogRepo;
    }

    @Override
    public ProductBacklog createProductBacklog(ProductBacklog productBacklog) {
        try {
            return productBacklogRepo.save(productBacklog);
        } catch (DataAccessException e) {
            logger.error("Erreur lors de la création du Product Backlog", e);
            throw new ProductBlCreationException("Erreur lors de la création du Product Backlog.");
        }
    }

    @Override
    public ProductBacklog getProductBacklogById(Long id) {
        return productBacklogRepo.findById(id)
                .orElseThrow(() -> new ProductBlNotFoundException(
                        "Product Backlog non trouvé avec l'ID : " + id));
    }

    @Override
    public List<ProductBacklog> getAllProductBacklogs() {
        return productBacklogRepo.findAll();
    }

    @Override
    public ProductBacklog updateProductBacklog(Long id, ProductBacklog productBacklog) {
        ProductBacklog existing = getProductBacklogById(id);

        existing.setName(productBacklog.getName());

    return productBacklogRepo.save(existing);
    }

    @Override
    public void deleteProductBacklog(Long id) {
        if (!productBacklogRepo.existsById(id)) {
            throw new ProductBlNotFoundException("Impossible de supprimer, Product Backlog introuvable : " + id);
        }
        productBacklogRepo.deleteById(id);
    }
}
