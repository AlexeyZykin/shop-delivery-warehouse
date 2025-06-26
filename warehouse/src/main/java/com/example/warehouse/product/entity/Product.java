package com.example.warehouse.product.entity;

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
 * Класс для хранения информации о товарах на складе.
 */
@Getter
@Setter
@Entity
@Table(name = "products", schema = "warehouse")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    /**
     * Уникальный идентификатор товара (первичный ключ).
     * Генерируется автоматически.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Уникальное название товара.
     */
    @Column(unique = true, nullable = false)
    private String name;

    /**
     * Размер товара (1, 2 или 3).
     */
    @Column(nullable = false)
    private int size;

    /**
     * Количество доступных единиц товара на складе.
     */
    @Column(nullable = false)
    private int count;
}