package ru.itone.jun2middle.shop.service;


import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itone.jun2middle.shop.exception.NotFoundException;
import ru.itone.jun2middle.shop.model.entity.Order;
import ru.itone.jun2middle.shop.model.entity.OrderStatus;
import ru.itone.jun2middle.shop.repository.OrderRepository;

import java.util.UUID;

@AllArgsConstructor
@Transactional
@Service
public class OrderStatusHandler {

    private final OrderRepository orderRepository;

    /**
     * Обновление статуса заказа
     *
     * @param status  новый статус
     * @param orderId ID заказа
     * @throws NotFoundException Заказ не найден
     */
    public void handle(OrderStatus status, UUID orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Order not found"));

        order.setStatus(status);
    }

    /**
     * Обновление статуса заказа с описанием
     *
     * @param status      Статус заказа
     * @param description Описание к статусу
     * @param orderId     ID заказа
     * @throws NotFoundException Заказ не найден
     */
    public void handleWithDescription(OrderStatus status, String description, UUID orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Order not found"));

        order.setStatus(status);
        order.setDescription(description);
    }

}
