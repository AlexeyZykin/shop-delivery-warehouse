package ru.itone.warehouse.model.dto;

import lombok.Builder;
import lombok.Value;

import java.util.UUID;

@Value
@Builder
public class OrderDto {
    UUID id;
    UUID shopOrderId;
    UUID productId;
}