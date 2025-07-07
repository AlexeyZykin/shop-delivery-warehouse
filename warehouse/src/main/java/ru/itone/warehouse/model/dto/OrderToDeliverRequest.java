package ru.itone.warehouse.model.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.util.UUID;

@Value
@Builder
@Jacksonized
public class OrderToDeliverRequest {
    @NotNull
    UUID shopOrderId;
}