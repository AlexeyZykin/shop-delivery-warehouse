package ru.itone.warehouse.controller;

import jakarta.validation.Valid;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.itone.warehouse.exception.ProductOutOfStockException;
import ru.itone.warehouse.exception.UnknownProductException;
import ru.itone.warehouse.model.dto.OrderDto;
import ru.itone.warehouse.model.dto.OrderToDeliverRequest;
import ru.itone.warehouse.model.dto.ReserveOrderRequest;
import ru.itone.warehouse.service.OrderService;
import ru.itone.warehouse.exception.UnknownOrderException;

@RestController
@RequestMapping("/api/warehouse/v1/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    /**
     * Резервирование заказа для курьера
     *
     * @param request shopOrderId, productId
     * @return созданный заказ
     * @throws ValidationException             если не валидны входные данные.
     * @throws HttpMessageNotReadableException если не удалось прочитать тело запроса.
     * @throws RuntimeException                если произошла любая другая ошибка.
     * @throws UnknownProductException         если товар не найден.
     * @throws ProductOutOfStockException      если товар закончился на складе.
     */
    @PostMapping("/reserve-order")
    public ResponseEntity<OrderDto> reserveOrder(@Valid @RequestBody ReserveOrderRequest request) {
        return ResponseEntity.ok(orderService.reserveOrder(request));
    }

    /**
     * Выдача заказа курьеру по shopOrderId
     *
     * @param request c shopOrderId
     * @return 200 OK если заказ выдан
     * @throws UnknownOrderException если нет заказа с таким shopOrderId
     * @throws RuntimeException      если произошла любая другая ошибка
     */
    @PostMapping("/order-to-deliver")
    public ResponseEntity<Void> orderToDeliver(@Valid @RequestBody OrderToDeliverRequest request) {
        orderService.orderToDeliver(request);
        return ResponseEntity.ok().build();
    }
}