package ru.itone.jun2middle.shop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ru.itone.jun2middle.shop.model.dto.OrderDto;
import ru.itone.jun2middle.shop.model.dto.OrderStatusDto;
import ru.itone.jun2middle.shop.model.dto.ReserveOrderRequest;
import ru.itone.jun2middle.shop.model.dto.SendOrderToDeliveryRequest;
import ru.itone.jun2middle.shop.model.entity.Order;
import ru.itone.jun2middle.shop.model.entity.OrderStatus;
import ru.itone.jun2middle.shop.model.entity.Product;
import ru.itone.jun2middle.shop.model.entity.User;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {

    @Mapping(target = "orderStatus", source = "status")
    OrderDto toDto(Order order);

    @Mapping(target = "id", ignore = true)
    Order toEntity(OrderDto orderDto);

    @Mapping(target = "shopOrderId", source = "order.id")
    @Mapping(target = "size", source = "product.size")
    @Mapping(target = "locationX", source = "user.locationX")
    @Mapping(target = "locationY", source = "user.locationY")
    SendOrderToDeliveryRequest toSendOrderToDeliveryRequest(Order order, Product product, User user);

    @Mapping(target = "shopOrderId", source = "order.id")
    @Mapping(target = "productId", source = "order.productId")
    ReserveOrderRequest toReserveOrderRequest(Order order);

    OrderStatusDto toDtoStatus(OrderStatus entityStatus);

    OrderStatus toEntityStatus(OrderStatusDto dtoStatus);


}
