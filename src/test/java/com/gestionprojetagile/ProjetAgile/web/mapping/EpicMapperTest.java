package com.gestionprojetagile.ProjetAgile.web.mapping;

import com.gestionprojetagile.projetpgile.web.DTO.EpicDTO;
import com.gestionprojetagile.projetpgile.web.Enities.Epic;
import com.gestionprojetagile.projetpgile.web.mapping.EpicMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.*;

class EpicMapperTest {

    private EpicMapper epicMapper;

    @BeforeEach
    void setUp() {
        epicMapper = Mappers.getMapper(EpicMapper.class);
    }

    @Test
    void testEpicToEpicDto() {
        Epic epic = new Epic();
        epic.setId(1L);
        epic.setName("Epic Test");
        epic.setDescription("Description Epic");

        EpicDTO dto = epicMapper.epicToEpicDto(epic);

        assertNotNull(dto);
        assertEquals(epic.getId(), dto.getId());
        assertEquals(epic.getName(), dto.getName());
        assertEquals(epic.getDescription(), dto.getDescription());
    }

    @Test
    void testEpicDtoToEpic() {
        EpicDTO dto = new EpicDTO();
        dto.setId(2L);
        dto.setName("Epic DTO Test");
        dto.setDescription("Description DTO");

        Epic epic = epicMapper.epicDtoToEpic(dto);

        assertNotNull(epic);
        assertEquals(dto.getId(), epic.getId());
        assertEquals(dto.getName(), epic.getName());
        assertEquals(dto.getDescription(), epic.getDescription());
    }
}
