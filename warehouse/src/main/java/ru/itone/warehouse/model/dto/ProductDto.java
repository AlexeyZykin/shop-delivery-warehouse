package ru.itone.warehouse.model.dto;

import lombok.Builder;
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