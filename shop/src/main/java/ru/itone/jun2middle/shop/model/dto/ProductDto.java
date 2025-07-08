package ru.itone.jun2middle.shop.model.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.util.UUID;


/**
 * Сущность товара с id, названием и размером
 */
@Value
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductDto {

    UUID id;

    String name;

    Integer size;

    BigDecimal price;

}
