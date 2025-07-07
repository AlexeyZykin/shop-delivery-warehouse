package ru.itone.jun2middle.shop.model.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Запрос на добавление товара
 */
@Value
@Builder
public class CreateProductRequest {

    /**
     * ID товара
     */
    @NotNull
    UUID id;

    /**
     * Название товара
     */
    @NotBlank
    String name;

    /**
     * Количество занимаемого места товаром
     */
    @NotNull
    @Min(1)
    @Max(3)
    Integer size;

    /**
     * Цена товара
     */
    BigDecimal price;

}
