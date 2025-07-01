package com.example.delivery.order.service;

import com.example.delivery.exceptions.DuplicateException;
import com.example.delivery.order.entity.Order;
import com.example.delivery.order.repository.OrderRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderServiceImpl orderService;

    private Order order;

    @BeforeEach
    void setUp() {
        order = Order.builder()
                .id(UUID.randomUUID())
                .shopOrderId(UUID.randomUUID())
                .size(2)
                .locationX(10)
                .locationY(20)
                .build();
    }

    @Test
    void receiveOrder_success() {
        // Arrange
        when(orderRepository.existsByShopOrderId(order.getShopOrderId())).thenReturn(false);
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        // Act
        Order result = orderService.receiveOrder(order);

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(order.getShopOrderId(), result.getShopOrderId());
        Assertions.assertEquals(order.getSize(), result.getSize());
        Assertions.assertEquals(order.getLocationX(), result.getLocationX());
        Assertions.assertEquals(order.getLocationY(), result.getLocationY());
    }

    @Test
    void receiveOrder_duplicateShopOrderId() {
        // Arrange
        when(orderRepository.existsByShopOrderId(order.getShopOrderId())).thenReturn(true);

        // Act & Assert
        DuplicateException exception = assertThrows(DuplicateException.class, () -> {
            orderService.receiveOrder(order);
        });
        Assertions.assertEquals(String.format("Order with shopOrderId: %s already exists", order.getShopOrderId().toString()), exception.getMessage());
        verify(orderRepository, times(1)).existsByShopOrderId(order.getShopOrderId());
        verify(orderRepository, never()).save(any(Order.class));
    }
}
