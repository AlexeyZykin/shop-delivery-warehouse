package com.example.delivery.order.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Value;

import java.util.UUID;

@Value
@Builder
public class OrderDto {

    @NotNull
    UUID id;

    @NotNull
    UUID shopOrderId;

    @NotNull
    @Min(1) @Max(3)
    Integer size;

    @NotNull
    Integer locationX;

    @NotNull
    Integer locationY;
}
