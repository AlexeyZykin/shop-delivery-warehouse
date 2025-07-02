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
 * Сущность для хранения информации о заказе
 * */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "orders", schema = "shop")
public class Order {

    /**
     * Уникальный идентификатор заказа
     * */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Идентификатор продукта в заказе
     * */
    @Column(name = "product_id")
    private UUID productId;

    /**
     * Идентификатор пользователя, оформившего заказ
     * */
    @Column(name = "user_id")
    private UUID userId;

}
