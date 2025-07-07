package ru.itone.jun2middle.shop.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.itone.jun2middle.shop.mapper.ProductMapper;
import ru.itone.jun2middle.shop.model.dto.CreateProductRequest;
import ru.itone.jun2middle.shop.service.ProductService;

@AllArgsConstructor
@RestController
@RequestMapping("/api/shop/v1")
public class ProductController {

    private final ProductService productService;
    private final ProductMapper productMapper;

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(
            @Valid @RequestBody CreateProductRequest createProductRequest) {
        var response = productMapper.toDto(
                productService.addProductIfNotExists(productMapper.toEntityFromRequest(createProductRequest))
        );
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }




}
