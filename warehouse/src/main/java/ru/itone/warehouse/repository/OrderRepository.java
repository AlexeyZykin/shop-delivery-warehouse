package ru.itone.warehouse.repository;

import ru.itone.warehouse.model.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
    Optional<Order> findByShopOrderId(UUID shopOrderId);
}