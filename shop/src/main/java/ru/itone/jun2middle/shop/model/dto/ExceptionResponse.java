package ru.itone.jun2middle.shop.model.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

/**
 * Ответ апи при возникших исключениях
 */
@Value
@Builder
@Jacksonized
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExceptionResponse {

    /**
     * HTTP-статус
     */
    String status;

    /**
     * Сообщение об исключении
     */
    String message;

    /**
     * Дата и время возникновения исключения
     */
    String timestamp;


}
