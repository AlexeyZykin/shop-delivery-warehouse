package ru.itone.warehouse.exception;

public class WarehouseCapacityExceedException extends RuntimeException {
    public WarehouseCapacityExceedException(String message) {
        super(message);
    }
}