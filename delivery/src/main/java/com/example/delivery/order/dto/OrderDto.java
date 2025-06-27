package com.example.delivery.order.dto;

import lombok.Builder;
import lombok.Value;

import java.util.UUID;

@Value
@Builder
public class OrderDto {
    UUID id;
    UUID shopOrderId;
    Integer size;
    Integer locationX;
    Integer locationY;
}
