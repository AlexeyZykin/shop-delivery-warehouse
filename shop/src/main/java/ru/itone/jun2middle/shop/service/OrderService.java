package ru.itone.jun2middle.shop.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;
import ru.itone.jun2middle.shop.exception.BadRequestException;
import ru.itone.jun2middle.shop.exception.ProductNotFoundException;
import ru.itone.jun2middle.shop.exception.ProductOutOfStockException;
import ru.itone.jun2middle.shop.exception.UserNotFoundException;
import ru.itone.jun2middle.shop.model.dto.ExceptionResponse;
import ru.itone.jun2middle.shop.model.dto.ReserveOrderRequest;
import ru.itone.jun2middle.shop.model.dto.ReserveOrderResponse;
import ru.itone.jun2middle.shop.model.dto.SendOrderToDeliveryRequest;
import ru.itone.jun2middle.shop.model.entity.Order;
import ru.itone.jun2middle.shop.model.entity.Product;
import ru.itone.jun2middle.shop.repository.OrderRepository;
import ru.itone.jun2middle.shop.repository.ProductRepository;
import ru.itone.jun2middle.shop.repository.UserRepository;

import java.util.UUID;

@AllArgsConstructor
@Service
public class OrderService {

    private static final String WAREHOUSE_RESERVE_ORDER_URI = "http://localhost:8080/api/warehouse/v1/order/reserve-order";
    private static final String DELIVERY_SEND_ORDER_URI = "http://localhost:8080/api/delivery/v1/order/send-order";

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final RestClient restClient;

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
    @Transactional
    public Order createOrder(UUID productId, UUID userId) {
        var productSize = productRepository
                .findById(productId)
                .map(Product::getSize)
                .orElseThrow(() -> new ProductNotFoundException("Unknown product"));
        var user = userRepository
                .findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        var createdOrder = createOrderInShop(productId, userId);

        var reserveOrderResponse = reserveOrderInWarehouse(createdOrder);

        var createOrderDeliveryRequest = SendOrderToDeliveryRequest.builder()
                .shopOrderId(createdOrder.getId())
                .size(productSize)
                .locationX(user.getLocationX())
                .locationY(user.getLocationY())
                .build();
        sendOrderToDeliveryService(createOrderDeliveryRequest);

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
        var reserveOrderRequest = ReserveOrderRequest.builder()
                .shopOrderId(order.getId())
                .productId(order.getProductId())
                .build();

        return restClient.post()
                .uri(WAREHOUSE_RESERVE_ORDER_URI)
                .contentType(MediaType.APPLICATION_JSON)
                .body(reserveOrderRequest)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (request, response) -> {
                    final var exResponse = new ObjectMapper().readValue(response.getBody(), ExceptionResponse.class);
                    switch (response.getStatusCode().value()) {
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
        restClient.post()
                .uri(DELIVERY_SEND_ORDER_URI)
                .contentType(MediaType.APPLICATION_JSON)
                .body(sendOrderToDeliveryRequest)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (request, response) -> {
                    final var exResponse = new ObjectMapper().readValue(response.getBody(), ExceptionResponse.class);
                    throw new BadRequestException(exResponse.getMessage());
                })
                .toBodilessEntity();
    }

}
