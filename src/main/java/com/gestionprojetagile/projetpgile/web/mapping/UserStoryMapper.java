package com.gestionprojetagile.projetpgile.web.mapping;

import com.gestionprojetagile.projetpgile.web.DTO.UserStoryDTO;
import com.gestionprojetagile.projetpgile.web.Enities.UserStory;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface UserStoryMapper {

    UserStory userStoryDtoToUserStory(UserStoryDTO dto);

    UserStoryDTO userStoryToUserStoryDto(UserStory entity);
}
