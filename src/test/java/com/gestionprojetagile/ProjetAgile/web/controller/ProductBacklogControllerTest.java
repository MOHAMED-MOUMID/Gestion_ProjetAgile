package com.gestionprojetagile.ProjetAgile.web.controller;

import com.gestionprojetagile.projetpgile.web.DTO.ProductBacklogDTO;
import com.gestionprojetagile.projetpgile.web.Enities.ProductBacklog;
import com.gestionprojetagile.projetpgile.web.controller.ProductBacklogController;
import com.gestionprojetagile.projetpgile.web.mapping.ProductBacklogMapper;
import com.gestionprojetagile.projetpgile.web.service.interfaceservice.IProductBacklog;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProductBacklogControllerTest {

    @Mock
    private IProductBacklog productBacklogService;

    @Mock
    private ProductBacklogMapper productBacklogMapper;

    @InjectMocks
    private ProductBacklogController productBacklogController;

    private MockMvc mockMvc;

    // Objets de test réutilisables
    private final ProductBacklog productBacklog = new ProductBacklog();
    private final ProductBacklogDTO productBacklogDTO = new ProductBacklogDTO();
    private final List<ProductBacklog> backlogList = Arrays.asList(productBacklog, productBacklog);

    @Test
    void createProductBacklog() throws Exception {
        // Given
        when(productBacklogMapper.productBlDtoToProductBl(any(ProductBacklogDTO.class))).thenReturn(productBacklog);
        when(productBacklogService.createProductBacklog(any(ProductBacklog.class))).thenReturn(productBacklog);
        when(productBacklogMapper.productBlToProductBlDto(any(ProductBacklog.class))).thenReturn(productBacklogDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(productBacklogController).build();

        // When & Then
        mockMvc.perform(post("/api/product-backlogs/createProductBacklog")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        verify(productBacklogMapper).productBlDtoToProductBl(any(ProductBacklogDTO.class));
        verify(productBacklogService).createProductBacklog(any(ProductBacklog.class));
        verify(productBacklogMapper).productBlToProductBlDto(any(ProductBacklog.class));
    }


    @Test
    void getProductBacklogById() throws Exception {
        Long id = 1L;
        when(productBacklogService.getProductBacklogById(id)).thenReturn(productBacklog);
        when(productBacklogMapper.productBlToProductBlDto(productBacklog)).thenReturn(productBacklogDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(productBacklogController).build();

        mockMvc.perform(get("/api/product-backlogs/getProductBacklog/{id}", id))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        verify(productBacklogService).getProductBacklogById(id);
        verify(productBacklogMapper).productBlToProductBlDto(productBacklog);
    }

    @Test
    void getAllProductBacklogs() throws Exception {
        when(productBacklogService.getAllProductBacklogs()).thenReturn(backlogList);
        when(productBacklogMapper.productBlToProductBlDto(any(ProductBacklog.class))).thenReturn(productBacklogDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(productBacklogController).build();

        mockMvc.perform(get("/api/product-backlogs/getProductBacklogs"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(2));

        verify(productBacklogService).getAllProductBacklogs();
        verify(productBacklogMapper, times(2)).productBlToProductBlDto(any(ProductBacklog.class));
    }

    @Test
    void updateProductBacklog() throws Exception {
        Long id = 1L;

        when(productBacklogMapper.productBlDtoToProductBl(any(ProductBacklogDTO.class))).thenReturn(productBacklog);
        when(productBacklogService.updateProductBacklog(eq(id), eq(productBacklog))).thenReturn(productBacklog);
        when(productBacklogMapper.productBlToProductBlDto(any(ProductBacklog.class))).thenReturn(productBacklogDTO);

        mockMvc = MockMvcBuilders.standaloneSetup(productBacklogController).build();

        mockMvc.perform(put("/api/product-backlogs/modifyProductBacklog/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        verify(productBacklogMapper).productBlDtoToProductBl(any(ProductBacklogDTO.class));
        verify(productBacklogService).updateProductBacklog(id, productBacklog);
        verify(productBacklogMapper).productBlToProductBlDto(any(ProductBacklog.class));
    }


    @Test
    void deleteProductBacklog() throws Exception {
        Long id = 1L;
        doNothing().when(productBacklogService).deleteProductBacklog(id);

        mockMvc = MockMvcBuilders.standaloneSetup(productBacklogController).build();

        mockMvc.perform(delete("/api/product-backlogs/deleteProductBacklog/{id}", id))
                .andExpect(status().isNoContent());

        verify(productBacklogService).deleteProductBacklog(id);
    }
}