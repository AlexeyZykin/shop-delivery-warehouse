package ru.itone.warehouse.exception;

import jakarta.validation.ValidationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionResponse handleProductNotFound(ProductNotFoundException e) {
        log.warn("Product not found: {}", e.getMessage());
        return ExceptionResponse.builder()
                .message(e.getMessage())
                .code("PRODUCT_NOT_FOUND")
                .status("NOT_FOUND")
                .build();
    }

    @ExceptionHandler({
            HttpMessageNotReadableException.class,
            ValidationException.class,
            MissingServletRequestParameterException.class,
            MethodArgumentNotValidException.class,
            MethodArgumentTypeMismatchException.class
    })
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ExceptionResponse handleValidation(Exception e) {
        log.error("Validation error: {}", e.getMessage());
        return ExceptionResponse.builder()
                .message(e.getMessage())
                .code("VALIDATION_ERROR")
                .status("BAD_REQUEST")
                .build();
    }

    @ExceptionHandler(WarehouseCapacityExceedException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ExceptionResponse handleCapacityExceeded(WarehouseCapacityExceedException e) {
        log.warn("Warehouse capacity exceeded: {}", e.getMessage());
        return ExceptionResponse.builder()
                .message(e.getMessage())
                .code("WAREHOUSE_CAPACITY_EXCEED")
                .status("BAD_REQUEST")
                .build();
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ExceptionResponse handleOtherException(Exception e) {
        log.error("OtherException: {}", e.getMessage());
        return ExceptionResponse.builder()
                .message("Internal server error")
                .code("INTERNAL_SERVER_ERROR")
                .status("INTERNAL_SERVER_ERROR")
                .build();
    }
}