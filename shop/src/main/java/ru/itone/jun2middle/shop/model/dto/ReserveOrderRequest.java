package ru.itone.jun2middle.shop.model.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;

import java.util.UUID;

/**
 * Запрос на резервирование заказа на складе
 * */
@Value
@Builder
public class ReserveOrderRequest {

    /**
     * ID заказа в магазине
     * */
    @JsonProperty("shop_order_id")
    UUID shopOrderId;

    /**
     * ID товара из заказа
     * */
    @JsonProperty("product_id")
    UUID productId;

}
