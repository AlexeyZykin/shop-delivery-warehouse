package com.example.delivery.exceptions.handler;

import com.example.delivery.utils.DateFormatter;
import lombok.Value;

import java.time.LocalDateTime;

@Value
public class ExceptionResponse {

    String status;
    String reason;
    String message;

    String timestamp;

    public ExceptionResponse(String status, String reason, String message) {
        this.status = status;
        this.reason = reason;
        this.message = message;
        this.timestamp = LocalDateTime.now().format(
                DateFormatter.getFormatter());
    }
}
