package com.example.delivery.courier.repository;

import com.example.delivery.courier.model.entity.Courier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CourierRepository extends JpaRepository<Courier, UUID> {}

