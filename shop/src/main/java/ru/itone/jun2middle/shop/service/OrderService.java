package ru.itone.jun2middle.shop.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import ru.itone.jun2middle.shop.config.DeliveryApiConfig;
import ru.itone.jun2middle.shop.config.WarehouseApiConfig;
import ru.itone.jun2middle.shop.exception.BadRequestException;
import ru.itone.jun2middle.shop.exception.ConflictException;
import ru.itone.jun2middle.shop.exception.NotFoundException;
import ru.itone.jun2middle.shop.exception.ProductNotFoundException;
import ru.itone.jun2middle.shop.exception.ProductOutOfStockException;
import ru.itone.jun2middle.shop.exception.UserNotFoundException;
import ru.itone.jun2middle.shop.mapper.OrderMapper;
import ru.itone.jun2middle.shop.model.dto.ExceptionResponse;
import ru.itone.jun2middle.shop.model.dto.ReserveOrderResponse;
import ru.itone.jun2middle.shop.model.dto.SendOrderToDeliveryRequest;
import ru.itone.jun2middle.shop.model.entity.Order;
import ru.itone.jun2middle.shop.model.entity.OrderStatus;
import ru.itone.jun2middle.shop.repository.OrderRepository;
import ru.itone.jun2middle.shop.repository.ProductRepository;
import ru.itone.jun2middle.shop.repository.UserRepository;

import java.util.UUID;

@AllArgsConstructor
@Slf4j
@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final OrderStatusHandler statusHandler;
    private final OrderMapper orderMapper;
    private final RestClient restClient;
    private final DeliveryApiConfig deliveryApiConfig;
    private final WarehouseApiConfig warehouseApiConfig;

    /**
     * Создание заказа в магазине, запрос на резервирование заказа на складе,
     * передача в службу доставки
     *
     * @param productId ID продукта в заказе
     * @param userId    ID пользователя, который сделал заказ
     * @return {@link Order} Возвращает успешно созданный и отправленный в службу доставки заказ
     * @throws ProductNotFoundException Продукт не найден
     * @throws UserNotFoundException    Пользователь не найден
     */
    public Order createOrder(UUID productId, UUID userId) {
        var product = productRepository
                .findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Unknown product"));
        var user = userRepository
                .findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        var createdOrder = createOrderInShop(productId, userId);

        var reserveOrderResponse = reserveOrderInWarehouse(createdOrder);

        var sendOrderToDeliveryRequest = orderMapper.toSendOrderToDeliveryRequest(createdOrder, product, user);
        sendOrderToDeliveryService(sendOrderToDeliveryRequest);

        return createdOrder;
    }

    /**
     * Создание и запись заказа в БД магазина
     *
     * @param productId ID продукта в заказе
     * @param userId    ID пользователя, который сделал заказ
     * @return {@link Order} Созданный заказ в магазине
     */
    private Order createOrderInShop(UUID productId, UUID userId) {
        Order order = Order.builder()
                .productId(productId)
                .userId(userId)
                .status(OrderStatus.NEW)
                .build();
        return orderRepository.save(order);
    }

    /**
     * Резервирование заказа на складе
     *
     * @param order Заказ, сделанный в магазине
     * @return {@link ReserveOrderResponse} Зарезервированный заказ
     * @throws ProductNotFoundException   Неизвестный товар
     * @throws ProductOutOfStockException Товар закончился на складе
     */
    private ReserveOrderResponse reserveOrderInWarehouse(Order order) {
        var reserveOrderRequest = orderMapper.toReserveOrderRequest(order);
        log.info("Reserve order request: {}", reserveOrderRequest);
        return restClient.post()
                .uri(warehouseApiConfig.getReserveOrderUri())
                .contentType(MediaType.APPLICATION_JSON)
                .body(reserveOrderRequest)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (request, response) -> {
                    final var exResponse = new ObjectMapper().readValue(response.getBody(), ExceptionResponse.class);
                    statusHandler.handleWithDescription(
                            OrderStatus.ERROR,
                            exResponse.getMessage(),
                            reserveOrderRequest.getShopOrderId()
                    );
                    switch (response.getStatusCode().value()) {
                        case 400 -> throw new BadRequestException(exResponse.getMessage());
                        case 404 -> throw new ProductNotFoundException(exResponse.getMessage());
                        case 409 -> throw new ProductOutOfStockException(exResponse.getMessage());
                    }
                })
                .body(ReserveOrderResponse.class);
    }

    /**
     * Передача заказа в службу доставки
     *
     * @throws BadRequestException Некорректный запрос в сервис службы доставки
     */
    private void sendOrderToDeliveryService(SendOrderToDeliveryRequest sendOrderToDeliveryRequest) {
        log.info("Send order to delivery request: {}, uri: {}", sendOrderToDeliveryRequest, deliveryApiConfig.getSendOrderUri());
        statusHandler.handle(OrderStatus.DELIVERY, sendOrderToDeliveryRequest.getShopOrderId());
        restClient.post()
                .uri(deliveryApiConfig.getSendOrderUri())
                .contentType(MediaType.APPLICATION_JSON)
                .body(sendOrderToDeliveryRequest)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (request, response) -> {
                    final var exResponse = new ObjectMapper().readValue(response.getBody(), ExceptionResponse.class);
                    statusHandler.handleWithDescription(
                            OrderStatus.ERROR,
                            exResponse.getMessage(),
                            sendOrderToDeliveryRequest.getShopOrderId()
                    );
                    switch (response.getStatusCode().value()) {
                        case 400 -> throw new BadRequestException(exResponse.getMessage());
                        case 404 -> throw new NotFoundException(exResponse.getMessage());
                        case 409 -> throw new ConflictException(exResponse.getMessage());
                    }
                })
                .toBodilessEntity();
        statusHandler.handle(OrderStatus.SUCCESS, sendOrderToDeliveryRequest.getShopOrderId());
    }

}
