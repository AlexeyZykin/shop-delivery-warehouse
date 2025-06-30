package ru.itone.warehouse.product.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Value;

@Value
@Builder
public class ProductRequest {

    @NotBlank
    private String name;

    @Min(1) @Max(3)
    private int size;

    @Min(1)
    private int count;
}