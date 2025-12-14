package com.gestionprojetagile.projetpgile.web.service.implservice;

import com.gestionprojetagile.projetpgile.web.Enities.Project;
import com.gestionprojetagile.projetpgile.web.exceptions.ProjectCreationException;
import com.gestionprojetagile.projetpgile.web.exceptions.ProjectNotFoundException;
import com.gestionprojetagile.projetpgile.web.repositories.ProjectRepo;
import com.gestionprojetagile.projetpgile.web.service.interfaceservice.IProject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectImpl implements IProject {

    private static final Logger logger = LoggerFactory.getLogger(ProjectImpl.class);

    private final ProjectRepo projectRepo;

    public ProjectImpl(ProjectRepo projectRepo) {
        this.projectRepo = projectRepo;
    }

    @Override
    public Project createProject(Project project) {
        try {
            return projectRepo.save(project);
        } catch (DataAccessException e) {
            logger.error("Erreur lors de la création du projet", e);
            throw new ProjectCreationException("Erreur lors de la création du projet");
        }
    }

    @Override
    public Project getProjectById(Long id) {
        return projectRepo.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException(
                        "Projet avec l'ID " + id + " non trouvé"
                ));
    }

    @Override
    public List<Project> getAllProjects() {
        return projectRepo.findAll();
    }

    @Override
    public Project updateProject(Long id, Project project) {
        Project existing = getProjectById(id);

        existing.setName(project.getName());
        existing.setDescription(project.getDescription());

        return projectRepo.save(existing);
    }

    @Override
    public void deleteProject(Long id) {
        if (!projectRepo.existsById(id)) {
            throw new ProjectNotFoundException("Impossible de supprimer : projet " + id + " non trouvé");
        }

        projectRepo.deleteById(id);
    }
}
