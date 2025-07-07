package ru.itone.jun2middle.shop.model.entity;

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

import java.math.BigDecimal;
import java.util.UUID;


/**
 * Сущность для хранения информации о товаре с магазина
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Builder
@Table(name = "products", schema = "shop")
public class Product {

    /**
     * Уникальный идентификатор товара
     */
    @Id
    private UUID id;

    /**
     * Название товара
     */
    private String name;

    /**
     * Количество занимаемого места товаром (возможные значения 1-3)
     */
    private Integer size;

    /**
     * Цена продукта
     */
    private BigDecimal price;

}
