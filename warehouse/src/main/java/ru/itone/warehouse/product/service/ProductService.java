package ru.itone.warehouse.product.service;

import ru.itone.warehouse.product.dto.ProductRequest;
import ru.itone.warehouse.product.dto.ProductDto;

public interface ProductService {
    ProductDto addOrUpdateProduct(ProductRequest productRequest);
}