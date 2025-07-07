package ru.itone.jun2middle.shop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ru.itone.jun2middle.shop.model.dto.CreateProductRequest;
import ru.itone.jun2middle.shop.model.dto.ProductDto;
import ru.itone.jun2middle.shop.model.entity.Product;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {

    @Mapping(target = "price", ignore = true)
    Product toEntityFromRequest(CreateProductRequest request);

    Product toEntity(ProductDto dto);


    //todo(Убрать игнорирование, когда в бд появится price)
    @Mapping(target = "price", ignore = true)
    ProductDto toDto(Product entity);

}
