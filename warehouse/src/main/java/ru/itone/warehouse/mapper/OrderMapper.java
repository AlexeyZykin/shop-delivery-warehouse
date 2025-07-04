package ru.itone.warehouse.mapper;

import org.mapstruct.Mapper;
import ru.itone.warehouse.model.dto.OrderDto;
import ru.itone.warehouse.model.dto.ReserveOrderRequest;
import ru.itone.warehouse.model.entity.Order;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderDto toDto(Order order);

    Order toEntity(ReserveOrderRequest reserveOrderRequest);
}