package ru.itone.warehouse.model.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;
import java.util.UUID;

@Value
@Builder
public class ReserveOrderRequest {
    @NotNull
    UUID shopOrderId;
    @NotNull
    UUID productId;
}