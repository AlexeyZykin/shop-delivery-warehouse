package ru.itone.jun2middle.shop.model.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class ExceptionResponse {

    Integer statusCode;

    String message;

    String timestamp;


}
