package ru.itone.jun2middle.shop.exception;


import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.itone.jun2middle.shop.model.dto.ExceptionResponse;
import ru.itone.jun2middle.shop.util.DateTimeUtils;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestControllerAdvice
public class ExceptionsHandler {

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ExceptionResponse> handleValidationExceptions(ConstraintViolationException e) {
        log.error("ValidationException: ", e);

        var exceptionResponse = ExceptionResponse.builder()
                .statusCode(400)
                .message(e.getMessage())
                .timestamp(DateTimeUtils.getCurrentDateTime())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(exceptionResponse);
    }
}
