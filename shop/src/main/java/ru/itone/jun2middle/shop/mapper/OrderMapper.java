package ru.itone.jun2middle.shop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ru.itone.jun2middle.shop.model.dto.OrderDto;
import ru.itone.jun2middle.shop.model.entity.Order;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {

    OrderDto toDto(Order order);

    @Mapping(target = "id", ignore = true)
    Order toEntity(OrderDto orderDto);

}
