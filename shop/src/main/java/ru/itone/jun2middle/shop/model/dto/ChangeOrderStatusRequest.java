package ru.itone.jun2middle.shop.model.dto;


import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

import java.util.UUID;


/**
 * Запрос на изменение статуса заказа
 */
@Value
@Builder
public class ChangeOrderStatusRequest {

    /**
     * ID заказа
     */
    @NotNull
    UUID shopOrderId;

    /**
     * Статус заказа
     */
    @NotNull
    OrderStatusDto status;

    /**
     * Описание ошибки
     */
    String description;
}
