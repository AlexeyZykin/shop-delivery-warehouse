package ru.itone.jun2middle.shop.model.entity;

/**
 * Статус заказа
 */
public enum OrderStatus {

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
