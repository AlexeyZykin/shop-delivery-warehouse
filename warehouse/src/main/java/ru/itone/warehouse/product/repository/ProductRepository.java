package ru.itone.warehouse.product.repository;

import org.springframework.data.jpa.repository.Query;
import ru.itone.warehouse.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    Optional<Product> findProductByName(String name);

    @Query("SELECT SUM(p.count) FROM Product p")
    Integer getTotalProductCount();
}