package com.example.delivery.order.mapper;

import com.example.delivery.order.dto.CreateOrderDto;
import com.example.delivery.order.dto.OrderDto;
import com.example.delivery.order.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createDate", ignore = true)
    Order toEntity(CreateOrderDto orderDto);

    @Mapping(target = "createDate", ignore = true)
    Order toEntity(OrderDto orderDto);

    OrderDto toDto(Order order);
}
