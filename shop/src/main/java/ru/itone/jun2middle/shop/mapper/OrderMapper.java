package ru.itone.jun2middle.shop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ru.itone.jun2middle.shop.model.dto.OrderDto;
import ru.itone.jun2middle.shop.model.dto.ReserveOrderRequest;
import ru.itone.jun2middle.shop.model.dto.SendOrderToDeliveryRequest;
import ru.itone.jun2middle.shop.model.entity.Order;
import ru.itone.jun2middle.shop.model.entity.Product;
import ru.itone.jun2middle.shop.model.entity.User;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {

    OrderDto toDto(Order order);

    @Mapping(target = "id", ignore = true)
    Order toEntity(OrderDto orderDto);


    @Mapping(source = "order.id", target = "shopOrderId")
    @Mapping(source = "product.size", target = "size")
    @Mapping(source = "user.locationX", target = "locationX")
    @Mapping(source = "user.locationY", target = "locationY")
    SendOrderToDeliveryRequest toRequest(Order order, Product product, User user);

    @Mapping(source = "order.id", target = "shopOrderId")
    @Mapping(source = "order.productId", target = "productId")
    ReserveOrderRequest toRequest(Order order);

}
