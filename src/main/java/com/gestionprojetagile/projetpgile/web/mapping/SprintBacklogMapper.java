package com.gestionprojetagile.projetpgile.web.mapping;

import com.gestionprojetagile.projetpgile.web.DTO.SprintBacklogDTO;
import com.gestionprojetagile.projetpgile.web.Enities.SprintBacklog;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SprintBacklogMapper {
    SprintBacklogDTO sprintBlToSpringBlDto(SprintBacklog sprintBacklogDTO);

    SprintBacklog sprintBlDtoToSprintBl(SprintBacklogDTO sprintBacklogDTO);
}
