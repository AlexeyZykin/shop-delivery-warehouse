package com.example.delivery.exceptions.handler;

import com.example.delivery.exceptions.DuplicateException;
import com.example.delivery.order.controller.OrderController;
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

@Slf4j
@RestControllerAdvice(assignableTypes = {
        OrderController.class
})
public class ExceptionsHandler {

    private void log(Throwable e) {
        log.error("Исключение {}: {}", e, e.getMessage());
    }
    

    @ExceptionHandler({
            HttpMessageNotReadableException.class,
            ValidationException.class,
            MissingServletRequestParameterException.class,
            MethodArgumentNotValidException.class,
            MethodArgumentTypeMismatchException.class,
    })
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ExceptionResponse handleValid(final Exception e) {
        log(e);
        return new ExceptionResponse("BAD_REQUEST", "Incorrectly made request", e.getMessage());
    }

    @ExceptionHandler(DuplicateException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ExceptionResponse handleDuplicate(final DuplicateException e) {
        log(e);
        return new ExceptionResponse("CONFLICT", "Data conflict", e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ExceptionResponse handleOtherExc(final Exception e) {
        log(e);
        return new ExceptionResponse("INTERNAL_SERVER_ERROR", "Unexpected error", e.getMessage());
    }
}

