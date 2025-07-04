package ru.itone.warehouse.mapper;

import ru.itone.warehouse.model.dto.ProductRequest;
import ru.itone.warehouse.model.dto.ProductDto;
import ru.itone.warehouse.model.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Product toEntity(ProductRequest productRequest);

    ProductDto toResponse(Product product);
}