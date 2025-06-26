package com.example.warehouse.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
 * <p>
 * Каждый заказ связывается с конкретным товаром и содержит идентификатор заказа магазина.
 * </p>
 * <p>
 * Основные поля:
 *     <ul>
 *         <li><b>id</b> - уникальный идентификатор заказа</li>
 *         <li><b>shopOrderId</b> - внешний идентификатор заказа магазина</li>
 *         <li><b>productId</b> - идентификатор товара заказа</li>
 *     </ul>
 * </p>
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
}