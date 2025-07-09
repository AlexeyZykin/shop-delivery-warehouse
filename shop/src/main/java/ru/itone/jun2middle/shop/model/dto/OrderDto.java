package ru.itone.jun2middle.shop.model.dto;

import lombok.Builder;
import lombok.Value;
import ru.itone.jun2middle.shop.model.entity.OrderStatus;

import java.util.UUID;

/**
 * Сущность заказа в магазине
 */
@Value
@Builder
public class OrderDto {

    /**
     * ID заказа
     */
    UUID id;

    /**
     * ID товара в заказе
     */
    UUID productId;

    /**
     * ID заказчика
     */
    UUID userId;

    /**
     * Статус заказа
     */
    OrderStatus orderStatus;

}
