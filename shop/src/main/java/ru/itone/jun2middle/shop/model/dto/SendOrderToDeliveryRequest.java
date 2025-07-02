package ru.itone.jun2middle.shop.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;

import java.util.UUID;

/**
 * Отправка успешно зарезервированного заказа в службу доставки
 * */
@Value
@Builder
public class SendOrderToDeliveryRequest {

    /**
     * ID заказа в магазине
     * */
    @JsonProperty("shop_order_id")
    UUID shopOrderId;

    /**
     * Габариты товара
     * */
    Integer size;

    /**
     * Координата x пользователя, который сделал заказ
     * */
    @JsonProperty("location_x")
    Integer locationX;

    /**
     * Координата y пользователя, который сделал заказ
     * */
    @JsonProperty("location_y")
    Integer locationY;

}
