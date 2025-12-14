package com.gestionprojetagile.ProjetAgile.web.mapping;

import com.gestionprojetagile.projetpgile.web.DTO.ProductBacklogDTO;
import com.gestionprojetagile.projetpgile.web.Enities.ProductBacklog;
import com.gestionprojetagile.projetpgile.web.mapping.ProductBacklogMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.*;

class ProductBacklogMapperTest {

    private ProductBacklogMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(ProductBacklogMapper.class);
    }

    @Test
    void testProductBlToProductBlDto() {
        ProductBacklog entity = new ProductBacklog();
        entity.setId(1L);
        entity.setName("Product Backlog Test");

        ProductBacklogDTO dto = mapper.productBlToProductBlDto(entity);

        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getName(), dto.getName());
    }

    @Test
    void testProductBlDtoToProductBl() {
        ProductBacklogDTO dto = new ProductBacklogDTO();
        dto.setId(2L);
        dto.setName("DTO Product Backlog");

        ProductBacklog entity = mapper.productBlDtoToProductBl(dto);

        assertNotNull(entity);
        assertEquals(dto.getId(), entity.getId());
        assertEquals(dto.getName(), entity.getName());
    }
}
