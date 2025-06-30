package ru.itone.jun2middle.shop.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class ExceptionResponse {

    @JsonProperty("status_code") Integer statusCode;

    String message;

    String timestamp;


}
