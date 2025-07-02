package ru.itone.jun2middle.shop.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;

import java.util.UUID;

/**
 * Заказ в магазине с ID заказа, ID товара и ID пользователя, который сделал заказ
 * */
@Value
@Builder
public class OrderDto {

    UUID id;

    @JsonProperty("product_id")
    UUID productId;

    @JsonProperty("user_id")
    UUID userId;

}
