package com.example.delivery.order.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.hibernate.annotations.JdbcType;
import org.hibernate.dialect.PostgreSQLEnumJdbcType;
import org.springframework.data.annotation.CreatedDate;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "orders")
public class Order {

    /**
     * Класс, представляющий сущность заказа в базе данных.
     * Хранит информацию о заказе, включая уникальный идентификатор, идентификатор заказа в магазине,
     * размер заказа, дату создания и координаты местоположения.
     *
     * <p>Поля:
     * <ul>
     *     <li>{@link #id} — уникальный идентификатор заказа (генерируется с использованием UUID).</li>
     *     <li>{@link #shopOrderId} — идентификатор заказа в магазине.</li>
     *     <li>{@link #size} — размер заказа.</li>
     *     <li>{@link #createDate} — дата и время создания заказа (устанавливается автоматически).</li>
     *     <li>{@link #locationX} — координата X местоположения (опционально).</li>
     *     <li>{@link #locationY} — координата Y местоположения (опционально).</li>
     * </ul>
     * Особенность:
     * <ul>
     *     <li>{@link #prePersist()} — метод жизненного цикла entity,
     *     проставляет текущее время перед сохранением {@link #createDate}.</li>
     * </ul>
     */

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "shop_order_id", nullable = false)
    private UUID shopOrderId;

    @Column(nullable = false)
    private Integer size;

    @CreatedDate
    @Column(name = "create_date", nullable = false, updatable = false)
    private Instant createDate;

    @Column(name = "location_x")
    private Integer locationX;

    @Column(name = "location_y")
    private Integer locationY;

    @PrePersist
    public void prePersist() {
        this.createDate = Instant.now();
    }

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    @JdbcType(PostgreSQLEnumJdbcType.class)
    private OrderStatus status = OrderStatus.NEW;

    public enum OrderStatus {
        NEW, DELIVERY, SUCCESS, ERROR
    }
}