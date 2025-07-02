package com.example.delivery.utils;

import java.time.format.DateTimeFormatter;

public class DateFormatter {
    private static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    public static DateTimeFormatter getFormatter() {
        return DateTimeFormatter.ofPattern(DATE_TIME_FORMAT);
    }
}