package ru.itone.warehouse.product.service;

import ru.itone.warehouse.product.dto.ProductRequest;
import ru.itone.warehouse.product.dto.ProductDto;

import java.util.List;

public interface ProductService {
    ProductDto addOrUpdateProduct(ProductRequest productRequest);

    List<ProductDto> getAllProducts();
}