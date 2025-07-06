package ru.itone.jun2middle.shop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import ru.itone.jun2middle.shop.model.dto.ProductDto;
import ru.itone.jun2middle.shop.model.entity.Product;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {


    Product toEntity(ProductDto dto);

    ProductDto toDto(Product entity);

}
