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
import ru.itone.jun2middle.shop.exception.ProductNotFoundException;
import ru.itone.jun2middle.shop.exception.ProductOutOfStockException;
import ru.itone.jun2middle.shop.exception.UserNotFoundException;
import ru.itone.jun2middle.shop.mapper.OrderMapper;
import ru.itone.jun2middle.shop.model.dto.CreateOrderRequest;
import ru.itone.jun2middle.shop.model.dto.OrderDto;
import ru.itone.jun2middle.shop.service.OrderService;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/api/shop/v1/order")
public class OrderController {

    private final OrderService orderService;
    private final OrderMapper orderMapper;

    /**
     * Создание заказа в магазине
     *
     * @param createOrderRequest Входные данные для создания заказа
     * @return {@link ResponseEntity<OrderDto>}
     * @throws MethodArgumentNotValidException Не прошла валидация входных данных
     * */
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

}
