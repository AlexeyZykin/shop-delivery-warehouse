package ru.itone.warehouse.product.repository;

import ru.itone.warehouse.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    Product findProductByName(String name);
}