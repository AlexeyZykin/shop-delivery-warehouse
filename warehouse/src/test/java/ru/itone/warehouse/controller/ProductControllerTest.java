package ru.itone.warehouse.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.itone.warehouse.product.controller.ProductController;
import ru.itone.warehouse.product.dto.ProductDto;
import ru.itone.warehouse.product.dto.ProductRequest;
import ru.itone.warehouse.product.service.ProductService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void addUpdateProduct_success() throws Exception {
        ProductRequest request = ProductRequest.builder()
                .name("Milk")
                .size(2)
                .count(5)
                .build();

        ProductDto response = ProductDto.builder()
                .name("Milk")
                .size(2)
                .count(5)
                .build();

        when(productService.addOrUpdateProduct(any(ProductRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/warehouse/v1/product")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Milk"))
                .andExpect(jsonPath("$.size").value(2))
                .andExpect(jsonPath("$.count").value(5));
    }

    @Test
    void getAllProducts_success() throws Exception {

        ProductDto productDto1 = ProductDto.builder()
                .name("Milk")
                .size(2)
                .count(5)
                .build();

        ProductDto productDto2 = ProductDto.builder()
                .name("Bread")
                .size(3)
                .count(31)
                .build();

        List<ProductDto> products = List.of(productDto1, productDto2);

        when(productService.getAllProducts()).thenReturn(products);

        mockMvc.perform(get("/api/warehouse/v1/products")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Milk"))
                .andExpect(jsonPath("$[0].size").value(2))
                .andExpect(jsonPath("$[0].count").value(5))
                .andExpect(jsonPath("$[1].name").value("Bread"))
                .andExpect(jsonPath("$[1].size").value(3))
                .andExpect(jsonPath("$[1].count").value(31));
    }
}