package ru.itone.jun2middle.shop.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

import java.util.UUID;

/**
 * Запрос на создание заказа в магазине
 * */
@Value
@Builder
public class CreateOrderRequest {

    @NotNull(message = "Product ID is missing")
    @JsonProperty("product_id")
    UUID productId;

    @NotNull(message = "User ID is missing")
    @JsonProperty("user_id")
    UUID userId;

}
