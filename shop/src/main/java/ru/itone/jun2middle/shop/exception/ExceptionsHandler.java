package ru.itone.jun2middle.shop.exception;


import jakarta.validation.ConstraintViolationException;
import jakarta.validation.ValidationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import ru.itone.jun2middle.shop.model.dto.ExceptionResponse;
import ru.itone.jun2middle.shop.util.DateTimeUtils;

@Slf4j
@RestControllerAdvice
public class ExceptionsHandler {

    private void log(Throwable e) {
        log.error("Exception {}: {}", e, e.getMessage());
    }

    @ExceptionHandler({
            ConstraintViolationException.class,
            ValidationException.class,
            MissingServletRequestParameterException.class,
            MethodArgumentTypeMismatchException.class,
    })
    public ResponseEntity<ExceptionResponse> handleValidationExceptions(Exception e) {
        log(e);

        var exceptionResponse = ExceptionResponse.builder()
                .status(HttpStatus.BAD_REQUEST.name())
                .message(e.getMessage())
                .timestamp(DateTimeUtils.getCurrentDateTime())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(exceptionResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        var message = e.getBindingResult().getAllErrors().stream()
                .findFirst()
                .map(ObjectError::getDefaultMessage)
                .orElse("Validation error occurred");

        log.error("MethodArgumentNotValidException: {}", message);

        var exceptionResponse = ExceptionResponse.builder()
                .status(HttpStatus.BAD_REQUEST.name())
                .message(message)
                .timestamp(DateTimeUtils.getCurrentDateTime())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(exceptionResponse);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleProductNotFoundException(ProductNotFoundException e) {
        log(e);
        var exceptionResponse = ExceptionResponse.builder()
                .status(HttpStatus.NOT_FOUND.name())
                .message(e.getMessage())
                .timestamp(DateTimeUtils.getCurrentDateTime())
                .build();
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exceptionResponse);
    }

    @ExceptionHandler(ProductOutOfStockException.class)
    public ResponseEntity<ExceptionResponse> handleProductOutOfStockException(ProductOutOfStockException e) {
        log(e);
        var exceptionResponse = ExceptionResponse.builder()
                .status(HttpStatus.CONFLICT.name())
                .message(e.getMessage())
                .timestamp(DateTimeUtils.getCurrentDateTime())
                .build();
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exceptionResponse);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleUserNotFoundException(UserNotFoundException e) {
        log(e);
        var exceptionResponse = ExceptionResponse.builder()
                .status(HttpStatus.NOT_FOUND.name())
                .message(e.getMessage())
                .timestamp(DateTimeUtils.getCurrentDateTime())
                .build();
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exceptionResponse);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ExceptionResponse> handleBadRequestException(BadRequestException e) {
        log(e);
        var exceptionResponse = ExceptionResponse.builder()
                .status(HttpStatus.BAD_REQUEST.name())
                .message(e.getMessage())
                .timestamp(DateTimeUtils.getCurrentDateTime())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(exceptionResponse);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleNotFoundException(NotFoundException e) {
        log(e);
        var exceptionResponse = ExceptionResponse.builder()
                .status(HttpStatus.NOT_FOUND.name())
                .message(e.getMessage())
                .timestamp(DateTimeUtils.getCurrentDateTime())
                .build();
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exceptionResponse);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ExceptionResponse> handleConflictException(ConflictException e) {
        log(e);
        var exceptionResponse = ExceptionResponse.builder()
                .status(HttpStatus.CONFLICT.name())
                .message(e.getMessage())
                .timestamp(DateTimeUtils.getCurrentDateTime())
                .build();
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exceptionResponse);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ExceptionResponse> handleIllegalArgumentException(IllegalArgumentException e) {
        log(e);
        var exceptionResponse = ExceptionResponse.builder()
                .status(HttpStatus.BAD_REQUEST.name())
                .message(e.getMessage())
                .timestamp(DateTimeUtils.getCurrentDateTime())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(exceptionResponse);
    }
}
