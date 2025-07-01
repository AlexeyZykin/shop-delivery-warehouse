package com.example.delivery.order.controller;

import com.example.delivery.order.dto.CreateOrderDto;
import com.example.delivery.order.dto.OrderDto;
import com.example.delivery.order.mapper.OrderMapper;
import com.example.delivery.order.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@RestController
@RequestMapping("api/delivery/v1")
@RequiredArgsConstructor
public class OrderController {

    private final OrderMapper orderMapper;
    private final OrderService orderService;


    /**
     * Получение заказа в доставку.
     *
     * @param orderDto С содержанием (shopOrderId, size, locationX, locationY)
     * @return {@link ResponseEntity<OrderDto>}, 200(OK)
     * @throws jakarta.validation.ConstraintViolationException Невалидный {@link OrderDto} 400(BAD_REQUEST)
     * @throws com.example.delivery.exceptions.DuplicateException Заказ с таким shopOrderId уже существует 409(CONFLICT)
     */
    @PostMapping("/receive-order")
    public ResponseEntity<OrderDto> receiveOrder(@Valid @RequestBody CreateOrderDto orderDto) {
        log.info("Received endpoint receive-order. order={}", orderDto);

        return ResponseEntity.ok(
                orderMapper.toDto(
                    orderService.receiveOrder(
                            orderMapper.toEntity(orderDto)
                    )
                )
        );
    }
}
