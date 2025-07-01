package ru.itone.warehouse.product.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Value;

import java.util.UUID;

@Value
@Builder
public class ProductDto {
    UUID id;
    String name;
    int size;
    int count;
}