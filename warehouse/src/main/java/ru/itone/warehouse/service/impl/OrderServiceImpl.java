package ru.itone.warehouse.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.itone.warehouse.exception.ProductOutOfStockException;
import ru.itone.warehouse.exception.UnknownOrderException;
import ru.itone.warehouse.exception.UnknownProductException;
import ru.itone.warehouse.model.dto.OrderDto;
import ru.itone.warehouse.model.dto.OrderToDeliverRequest;
import ru.itone.warehouse.model.dto.ReserveOrderRequest;
import ru.itone.warehouse.model.entity.Order;
import ru.itone.warehouse.mapper.OrderMapper;
import ru.itone.warehouse.repository.OrderRepository;
import ru.itone.warehouse.model.entity.Product;
import ru.itone.warehouse.repository.ProductRepository;
import ru.itone.warehouse.service.OrderService;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final ProductRepository productRepository;

    /**
     * Резервирует товар для курьера
     *
     * @param request shopOrderId, productId
     * @return созданный заказ
     * @throws UnknownProductException    если товар не найден.
     * @throws ProductOutOfStockException если товар закончился на складе.
     */
    @Transactional
    @Override
    public OrderDto reserveOrder(ReserveOrderRequest request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> {
                    log.warn("Product not found with productId = {}", request.getProductId());
                    return new UnknownProductException("Unknown product");
                });

        // Проверяем есть ли в наличии товар
        if (product.getCount() == 0) {
            log.warn("Product with productId = {} out of stock", request.getProductId());
            throw new ProductOutOfStockException("The product is out of stock");
        }

        // Уменьшаем количество товара на складе на 1
        product.setCount(product.getCount() - 1);
        productRepository.save(product);

        Order order = Order.builder()
                .shopOrderId(request.getShopOrderId())
                .productId(request.getProductId())
                .build();

        return orderMapper.toDto(orderRepository.save(order));
    }

    /**
     * Выдача заказа курьеру по shopOrderId
     *
     * @param request shopOrderId заказа
     * @throws UnknownOrderException если нет заказа с таким shopOrderId
     */
    @Transactional
    @Override
    public void orderToDeliver(OrderToDeliverRequest request) {
        Order order = orderRepository.findByShopOrderId(request.getShopOrderId())
                .orElseThrow(() -> new UnknownOrderException("Unknown order"));
        orderRepository.delete(order);
        log.info("Order {} delivered", request.getShopOrderId());
    }
}