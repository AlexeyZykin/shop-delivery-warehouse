package ru.itone.jun2middle.shop.model.entity;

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
 * Сущность для хранения информации о товаре с магазина
 * */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Builder
@Table(name="products", schema = "shop")
public class Product {

    /**
     * Уникальный идентификатор товара
     * */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Идентификатор склада, с которого будет доставляться товар
     * */
    @Column(name="warehouse_id")
    private UUID warehouseId;

    /**
     * Название товара
     * */
    private String name;

    /**
     * Количество занимаемого места товаром (возможные значения 1-3)
     * */
    private Integer size;


}
