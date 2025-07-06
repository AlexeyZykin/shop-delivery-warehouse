package ru.itone.jun2middle.shop.model.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;

import java.util.UUID;

/**
 * Ответ при успешном резервировании на складе
 */
@Value
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReserveOrderResponse {

    @JsonProperty("shop_order_id")
    UUID shopOrderId;

}
