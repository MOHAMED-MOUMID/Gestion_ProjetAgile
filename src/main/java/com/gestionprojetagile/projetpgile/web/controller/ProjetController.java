package com.gestionprojetagile.projetpgile.web.controller;


import com.gestionprojetagile.projetpgile.web.DTO.ProjectDTO;
import com.gestionprojetagile.projetpgile.web.Enities.Project;
import com.gestionprojetagile.projetpgile.web.mapping.ProjectMapper;
import com.gestionprojetagile.projetpgile.web.service.interfaceservice.IProject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjetController {
    private ProjectMapper projectMapper;
    private IProject projectService;
    public ProjetController(IProject projectService, ProjectMapper projectMapper)
    {
        this.projectMapper=projectMapper;
        this.projectService=projectService;
    }
    @PostMapping("/createProject")
    public ResponseEntity<ProjectDTO> createProject(@RequestBody ProjectDTO projectDTO) {
        Project project = projectMapper.projectDtoToProject(projectDTO);
        Project createdProject = projectService.createProject(project);
        return new ResponseEntity<>(projectMapper.projectToProjectDto(createdProject), HttpStatus.CREATED);
    }

    @GetMapping("/getProject/{id}")
    public ResponseEntity<ProjectDTO> getProjectById(@PathVariable Long id) {
        Project project = projectService.getProjectById(id);
        return ResponseEntity.ok(projectMapper.projectToProjectDto(project));
    }

    @GetMapping("/getProjects")
    public ResponseEntity<List<ProjectDTO>> getAllProjects() {
        List<Project> projects = projectService.getAllProjects();
        List<ProjectDTO> projectDTOs = new ArrayList<>();
        for(Project project : projects){
            projectDTOs.add(projectMapper.projectToProjectDto(project));
        }
        return ResponseEntity.ok(projectDTOs);
    }

    @PutMapping("/updateProject/{id}")
    public ResponseEntity<ProjectDTO> updateProject(
            @PathVariable Long id,
            @RequestBody ProjectDTO projectDTO) {
        Project project = projectMapper.projectDtoToProject(projectDTO);
        Project updatedProject = projectService.updateProject(id, project);
        return ResponseEntity.ok(projectMapper.projectToProjectDto(updatedProject));
    }

    @DeleteMapping("/deleteProject/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }


}