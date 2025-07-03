package com.example.delivery.courier.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "courier")
public class Courier {

    /**
     * Класс, представляющий сущность курьера в базе данных.
     * Хранит информацию о курьере, включая уникальный идентификатор, ФИО и тип транспорта.
     *
     * <p>Поля:
     * <ul>
     *     <li>{@link #id} — уникальный идентификатор курьера (генерируется с использованием UUID).</li>
     *     <li>{@link #fio} — ФИО курьера (обязательное поле).</li>
     *     <li>{@link #transport} — тип транспорта курьера (перечисление: FOOT, MOTORCYCLE, CAR).</li>
     * </ul>
     *
     * <p>Вложенные перечисления:
     * <ul>
     *     <li>{@link Transport} — перечисление, определяющее возможные типы транспорта:
     *         <ul>
     *             <li>{@link Transport#FOOT} — пеший курьер.</li>
     *             <li>{@link Transport#MOTORCYCLE} — курьер на мотоцикле.</li>
     *             <li>{@link Transport#CAR} — курьер на автомобиле.</li>
     *         </ul>
     *     </li>
     * </ul>
     */

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String fio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 31)
    private Transport transport;

    @Getter
    public enum Transport {
        FOOT(1), // Максимальный размер заказа: 1
        MOTORCYCLE(2), // Максимальный размер заказа: 2
        CAR(4);  // Максимальный размер заказа: 4

        private final int maxSize;

        Transport(int maxSize) {
            this.maxSize = maxSize;
        }
    }
}

