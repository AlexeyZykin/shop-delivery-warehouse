package ru.itone.warehouse.exception;

public class UnknownOrderException extends RuntimeException {
    public UnknownOrderException(String message) {
        super(message);
    }
}