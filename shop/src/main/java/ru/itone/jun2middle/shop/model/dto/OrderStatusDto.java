package ru.itone.jun2middle.shop.model.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import ru.itone.jun2middle.shop.util.OrderStatusDeserializer;

/**
 * Статус заказа
 */
@JsonDeserialize(using = OrderStatusDeserializer.class)
public enum OrderStatusDto {

    /**
     * Создан
     */
    NEW,

    /**
     * Отправлен в службу доставки
     */
    DELIVERY,

    /**
     * Успешно обработан
     */
    SUCCESS,

    /**
     * Ошибка на этапе обработки
     */
    ERROR
}