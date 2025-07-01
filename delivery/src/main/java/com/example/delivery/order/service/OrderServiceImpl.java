package com.example.delivery.order.service;

import com.example.delivery.exceptions.DuplicateException;
import com.example.delivery.order.repository.OrderRepository;
import com.example.delivery.order.entity.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    private void validateOrder(Order order) {
        if (orderRepository.existsByShopOrderId(order.getShopOrderId())) {
            throw new DuplicateException(
                        String.format("Order with shopOrderId: %s already exists",
                            order.getShopOrderId().toString())
            );
        }
    }

    @Override
    public Order receiveOrder(Order order) {
        validateOrder(order);
        return orderRepository.save(order);
    }
}
