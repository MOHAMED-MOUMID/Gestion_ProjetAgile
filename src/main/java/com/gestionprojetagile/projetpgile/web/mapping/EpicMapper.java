package com.gestionprojetagile.projetpgile.web.mapping;

import com.gestionprojetagile.projetpgile.web.DTO.EpicDTO;
import com.gestionprojetagile.projetpgile.web.Enities.Epic;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EpicMapper {
    EpicDTO epicToEpicDto(Epic epic);
    Epic epicDtoToEpic(EpicDTO epicDTO);
}
