package com.gestionprojetagile.projetpgile.web.mapping;


import com.gestionprojetagile.projetpgile.web.DTO.ProjectDTO;
import com.gestionprojetagile.projetpgile.web.Enities.Project;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectDTO projectToProjectDto(Project project);

    Project projectDtoToProject(ProjectDTO projectDTO);
}
