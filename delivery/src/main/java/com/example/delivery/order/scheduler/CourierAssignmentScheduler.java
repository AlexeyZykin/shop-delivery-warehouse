package com.example.delivery.order.scheduler;

import com.example.delivery.courier.model.entity.Courier;
import com.example.delivery.courier.repository.CourierRepository;
import com.example.delivery.order.entity.Order;
import com.example.delivery.order.repository.OrderRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
@Getter
@RequiredArgsConstructor
public class CourierAssignmentScheduler {

    // Константы для временных значений
    public static final int SCHEDULER_TIMEOUT_MS = 10_000; // 10 секунд
    public static final int COURIER_LOCK_TIME_SECONDS = 180; // 3 минуты

    private final OrderRepository orderRepository;
    private final CourierRepository courierRepository;

    // Отслеживание недоступных курьеров и времени их освобождения
    private final Map<UUID, Instant> unavailableCouriers = new ConcurrentHashMap<>();

    /**
     * Метод, запускаемый каждые 10 секунд для назначения заказов курьерам.
     */
    @Scheduled(fixedRate = SCHEDULER_TIMEOUT_MS) // 10 секунд
    public void assignOrdersToCouriers() {
        log.info("Starting order assignment scheduler");

        // Очистка просроченных блокировок курьеров
        cleanupExpiredLocks();

        // Получение самого раннего заказа с использованием Optional
        Optional<Order> earliestOrder = orderRepository.findAll()
                .stream()
                .min(Comparator.comparing(Order::getCreateDate));

        if (earliestOrder.isEmpty()) {
            log.info("No orders found for assignment");
            return;
        }

        // Работаем с данным заказом
        Order currentOrder = earliestOrder.get();

        // Поиск подходящего курьера
        Optional<Courier> assignedCourier = findSuitableCourier(currentOrder.getSize());

        if (assignedCourier.isEmpty()) {
            log.info("No suitable courier available for order: {}", currentOrder.getId());
            return;
        }

        Courier currentCourier = assignedCourier.get();

        // Назначение заказа курьеру
        log.info("Assigning order {} to courier {} with transport {}",
                currentOrder.getId(), currentCourier.getFio(), currentCourier.getTransport());

        // Пометка курьера как недоступного на 3 минуты (180 секунд)
        unavailableCouriers.put(currentCourier.getId(), Instant.now().plusSeconds(COURIER_LOCK_TIME_SECONDS));

        // Удаление заказа из базы данных
        orderRepository.delete(currentOrder);
        log.info("Order {} removed from database after assignment", currentOrder.getId());
    }

    /**
     * Удаляет из карты курьеров, чье время недоступности истекло.
     */
    private void cleanupExpiredLocks() {
        Instant now = Instant.now();
        unavailableCouriers.entrySet().removeIf(entry -> entry.getValue().isBefore(now));
    }

    /**
     * Находит доступного курьера с минимально достаточным транспортом для указанного размера заказа.
     * @param orderSize размер заказа
     * @return Optional, содержащий подходящего курьера, или пустой, если такого нет
     */
    private Optional<Courier> findSuitableCourier(Integer orderSize) {
        List<Courier> couriers = courierRepository.findAll();

        return couriers.stream()
                .filter(courier -> !unavailableCouriers.containsKey(courier.getId())) // Доступные курьеры
                .filter(courier -> courier.getTransport().getMaxSize() >= orderSize) // Могут обработать заказ
                .min(Comparator.comparingInt(courier -> courier.getTransport().getMaxSize()));
    }
}