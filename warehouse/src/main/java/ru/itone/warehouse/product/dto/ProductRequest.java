package ru.itone.warehouse.product.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class ProductRequest {

    @NotBlank
    String name;

    @Min(1)
    @Max(3)
    int size;

    @Positive
    int count;
}