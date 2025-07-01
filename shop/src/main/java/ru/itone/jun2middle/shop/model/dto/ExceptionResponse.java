package ru.itone.jun2middle.shop.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class ExceptionResponse {

    /**
     * Статус код исключения
    * */
    @JsonProperty("status_code") Integer statusCode;

    /**
     * Сообщение об исключении
     * */
    String message;

    /**
     * Дата и время возникновения исключения
     * */
    String timestamp;


}
