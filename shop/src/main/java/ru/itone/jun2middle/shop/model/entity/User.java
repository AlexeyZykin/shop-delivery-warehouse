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
 * Сущность для хранения информации о пользователе магазина
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "users", schema = "shop")
public class User {

    /**
     * Уникальный идентификатор пользователя
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * ФИО пользователя
     * */
    private String fio;

    /**
     * Email пользователя
     * */
    private String email;

    /**
     * Координата X местоположения пользователя
     * */
    @Column(name = "location_x")
    private Integer locationX;

    /**
     * Координата Y местоположения пользователя
     * */
    @Column(name = "location_y")
    private Integer locationY;
}
