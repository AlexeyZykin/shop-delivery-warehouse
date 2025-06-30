package ru.itone.warehouse.product.mapper;

import ru.itone.warehouse.product.dto.ProductRequest;
import ru.itone.warehouse.product.dto.ProductDto;
import ru.itone.warehouse.product.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Product toEntity(ProductRequest productRequest);

    ProductDto toResponse(Product product);

    void updateProduct(ProductRequest productRequest, @MappingTarget Product product);
}