package com.gestionprojetagile.projetpgile.web.mapping;


import com.gestionprojetagile.projetpgile.web.DTO.ProductBacklogDTO;
import com.gestionprojetagile.projetpgile.web.Enities.ProductBacklog;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductBacklogMapper {
    ProductBacklogDTO productBlToProductBlDto(ProductBacklog productBacklog);

    ProductBacklog productBlDtoToProductBl(ProductBacklogDTO productBacklogDTO);
}
