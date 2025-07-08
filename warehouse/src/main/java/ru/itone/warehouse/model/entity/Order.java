package ru.itone.warehouse.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

/**
 * Класс для хранения информации о заказах магазина на складе.
 */
@Getter
@Setter
@Entity
@Table(name = "orders", schema = "warehouse")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
    /**
     * Уникальный идентификатор заказа (первичный ключ).
     * Генерируется автоматически.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Внешний идентификатор заказа магазина.
     */
    @Column(name = "shop_order_id", nullable = false)
    private UUID shopOrderId;

    /**
     * Идентификатор товара, который резервируется заказом.
     */
    @Column(name = "product_id", nullable = false)
    private UUID productId;

    /**
     * Статус заказа
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    public enum Status {
        NEW, DELIVERY, SUCCESS, ERROR
    }
}