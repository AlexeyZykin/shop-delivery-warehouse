package ru.itone.warehouse.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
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
import ru.itone.warehouse.service.impl.OrderServiceImpl;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;


@ExtendWith(MockitoExtension.class)
public class OrderServiceImplTest {
    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private OrderMapper orderMapper;

    @InjectMocks
    private OrderServiceImpl orderService;

    @Test
    void reserveOrder_success() {
        UUID shopOrderId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();

        ReserveOrderRequest reserveOrderRequest = ReserveOrderRequest.builder()
                .shopOrderId(shopOrderId)
                .productId(productId)
                .build();

        Product product = Product.builder()
                .id(productId)
                .name("Bread")
                .count(10)
                .build();

        Order order = Order.builder()
                .shopOrderId(shopOrderId)
                .productId(productId)
                .build();

        OrderDto orderDto = OrderDto.builder()
                .id(UUID.randomUUID())
                .shopOrderId(shopOrderId)
                .productId(productId)
                .build();

        when(productRepository.findById(productId)).thenReturn(Optional.of(product));
        when(orderRepository.save(any(Order.class))).thenReturn(order);
        when(orderMapper.toDto(any(Order.class))).thenReturn(orderDto);

        OrderDto result = orderService.reserveOrder(reserveOrderRequest);

        assertEquals(shopOrderId, result.getShopOrderId());
        assertEquals(productId, result.getProductId());
        assertEquals(9, product.getCount());
        verify(productRepository).findById(productId);
        verify(productRepository).save(product);
        verify(orderRepository).save(any(Order.class));
        verify(orderMapper).toDto(any(Order.class));
    }

    @Test
    void reserveOrder_productNotFound() {
        UUID shopOrderId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();

        ReserveOrderRequest reserveOrderRequest = ReserveOrderRequest.builder()
                .shopOrderId(shopOrderId)
                .productId(productId)
                .build();

        when(productRepository.findById(productId)).thenReturn(Optional.empty());

        assertThrows(
                UnknownProductException.class,
                () -> orderService.reserveOrder(reserveOrderRequest)
        );
        verify(productRepository).findById(productId);
        verify(productRepository, never()).save(any());
        verify(orderRepository, never()).save(any());
        verify(orderMapper, never()).toDto(any());
    }

    @Test
    void reserveOrder_productOutOfStock() {
        UUID shopOrderId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();

        ReserveOrderRequest reserveOrderRequest = ReserveOrderRequest.builder()
                .shopOrderId(shopOrderId)
                .productId(productId)
                .build();

        Product product = Product.builder()
                .id(productId)
                .name("Bread")
                .count(0)
                .build();

        when(productRepository.findById(productId)).thenReturn(Optional.of(product));

        assertThrows(
                ProductOutOfStockException.class,
                () -> orderService.reserveOrder(reserveOrderRequest)
        );
        verify(productRepository).findById(productId);
        verify(productRepository, never()).save(any());
        verify(orderRepository, never()).save(any());
        verify(orderMapper, never()).toDto(any());
    }

    @Test
    void orderToDeliver_success() {
        UUID shopOrderId = UUID.randomUUID();
        OrderToDeliverRequest request = OrderToDeliverRequest.builder()
                .shopOrderId(shopOrderId)
                .build();

        Order order = Order.builder()
                .shopOrderId(shopOrderId)
                .productId(UUID.randomUUID())
                .build();

        when(orderRepository.findByShopOrderId(shopOrderId)).thenReturn(Optional.of(order));
        orderService.orderToDeliver(request);

        verify(orderRepository).findByShopOrderId(shopOrderId);
        verify(orderRepository).delete(order);
    }

    @Test
    void orderToDeliver_orderNotFound() {
        UUID shopOrderId = UUID.randomUUID();
        OrderToDeliverRequest request = OrderToDeliverRequest.builder()
                .shopOrderId(shopOrderId)
                .build();

        when(orderRepository.findByShopOrderId(shopOrderId)).thenReturn(Optional.empty());

        assertThrows(
                UnknownOrderException.class,
                () -> orderService.orderToDeliver(request)
        );
        verify(orderRepository).findByShopOrderId(shopOrderId);
        verify(orderRepository, never()).delete(any());
    }
}
