package com.gestionprojetagile.projetpgile.web.mapping;

import com.gestionprojetagile.projetpgile.web.DTO.TaskDTO;
import com.gestionprojetagile.projetpgile.web.Enities.Task;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    TaskDTO taskToTaskDto(Task task);

    Task taskDtoToTask(TaskDTO taskDTO);
}
