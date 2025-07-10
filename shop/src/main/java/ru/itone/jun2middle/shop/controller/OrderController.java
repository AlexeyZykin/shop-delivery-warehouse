package ru.itone.jun2middle.shop.controller;


import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.itone.jun2middle.shop.mapper.OrderMapper;
import ru.itone.jun2middle.shop.model.dto.ChangeOrderStatusRequest;
import ru.itone.jun2middle.shop.model.dto.CreateOrderRequest;
import ru.itone.jun2middle.shop.model.dto.OrderDto;
import ru.itone.jun2middle.shop.service.OrderService;
import ru.itone.jun2middle.shop.service.OrderStatusService;
import ru.itone.jun2middle.shop.exception.NotFoundException;

import java.util.Optional;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/api/shop/v1/order")
public class OrderController {

    private final OrderService orderService;
    private final OrderStatusService orderStatusService;
    private final OrderMapper orderMapper;

    /**
     * Создание заказа в магазине
     *
     * @param createOrderRequest Входные данные для создания заказа
     * @return {@link ResponseEntity<OrderDto>}
     * @throws MethodArgumentNotValidException Не прошла валидация входных данных
     */
    @PostMapping("/create-order")
    public ResponseEntity<OrderDto> createOrder(
            @Valid @RequestBody CreateOrderRequest createOrderRequest
    ) {
        log.info("Create order request: {}", createOrderRequest);
        var responseDto = orderMapper.toDto(
                orderService.createOrder(createOrderRequest.getProductId(), createOrderRequest.getUserId())
        );
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(responseDto);
    }

    /**
     * Изменение статуса заказа
     *
     * @param request Объект с ID заказа, новым статусом и описанием (в случае Error статуса)
     * @return HTTP 200 при успешном обновлении
     * @throws MethodArgumentNotValidException Не прошла валидация входных данных
     * @throws NotFoundException               Заказ не найден
     */
    @PostMapping("/change-status")
    public ResponseEntity<Void> changeStatus(@RequestBody @Valid ChangeOrderStatusRequest request) {
        var orderStatus = orderMapper.toEntityStatus(request.getStatus());
        Optional.ofNullable(request.getDescription())
                .filter(desc -> !desc.isBlank())
                .ifPresentOrElse(
                        desc -> orderStatusService.updateOrderStatus(
                                orderStatus,
                                desc,
                                request.getShopOrderId()
                        ),
                        () -> orderStatusService.updateOrderStatus(orderStatus, null, request.getShopOrderId())
                );
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
