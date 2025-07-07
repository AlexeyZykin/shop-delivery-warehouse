package ru.itone.warehouse.service;

import ru.itone.warehouse.model.dto.OrderDto;
import ru.itone.warehouse.model.dto.OrderToDeliverRequest;
import ru.itone.warehouse.model.dto.ReserveOrderRequest;

public interface OrderService {
    OrderDto reserveOrder(ReserveOrderRequest request);
    void orderToDeliver(OrderToDeliverRequest request);
}