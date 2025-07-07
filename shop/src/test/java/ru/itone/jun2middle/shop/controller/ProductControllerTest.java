package ru.itone.jun2middle.shop.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import ru.itone.jun2middle.shop.mapper.ProductMapper;
import ru.itone.jun2middle.shop.model.dto.CreateProductRequest;
import ru.itone.jun2middle.shop.model.dto.ProductDto;
import ru.itone.jun2middle.shop.model.entity.Product;
import ru.itone.jun2middle.shop.service.ProductService;

import java.util.UUID;

import static org.hamcrest.Matchers.notNullValue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = ProductController.class)
class ProductControllerTest {

    @Autowired
    MockMvc mvc;

    @MockBean
    ProductService productService;

    @MockBean
    ProductMapper productMapper;

    @Test
    public void addProduct_ValidRequest() throws Exception {
        var productDto = ProductDto.builder()
                .id(UUID.fromString("c1a7025a-3f61-4542-a9a5-2968d406ccab"))
                .name("Телефон sony ericsson")
                .size(1)
                .price(null)
                .build();

        when(productMapper.toEntityFromRequest(any(CreateProductRequest.class))).thenReturn(new Product());
        when(productMapper.toDto(any(Product.class))).thenReturn(productDto);
        when(productService.addProductIfNotExists(any(Product.class))).thenReturn(new Product());

        mvc.perform(MockMvcRequestBuilders.post("/api/shop/v1/product")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "id": "c1a7025a-3f61-4542-a9a5-2968d406ccab",
                            "name": "Телефон sony ericsson",
                            "size": 1
                        }
                        """))
                .andExpect(status().is2xxSuccessful())
                .andExpect(jsonPath("$.id").value("c1a7025a-3f61-4542-a9a5-2968d406ccab"))
                .andExpect(jsonPath("$.name").value("Телефон sony ericsson"))
                .andExpect(jsonPath("$.size").value(1));
    }

    @Test
    public void addProduct_InvalidRequest() throws Exception {
        var productDto = ProductDto.builder()
                .id(UUID.fromString("c1a7025a-3f61-4542-a9a5-2968d406ccab"))
                .name("Телефон sony ericsson")
                .size(1)
                .price(null)
                .build();

        when(productMapper.toEntityFromRequest(any(CreateProductRequest.class))).thenReturn(new Product());
        when(productMapper.toDto(any(Product.class))).thenReturn(productDto);
        when(productService.addProductIfNotExists(any(Product.class))).thenReturn(new Product());

        mvc.perform(MockMvcRequestBuilders.post("/api/shop/v1/product")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "id": "",
                            "name": "Телефон sony ericsson",
                            "size": 1
                        }
                        """))
                .andExpect(status().is4xxClientError())
                .andExpect(jsonPath("$.status").value("BAD_REQUEST"))
                .andExpect(jsonPath("$.message").exists())
                .andExpect(jsonPath("$.message").value(notNullValue()))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.timestamp").value(notNullValue()));
    }

}