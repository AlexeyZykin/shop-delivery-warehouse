package ru.itone.jun2middle.shop.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeUtils {

    private static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    private DateTimeUtils() {}

    public static String getCurrentDateTime() {
        return LocalDateTime
                .now()
                .format(DateTimeFormatter.ofPattern(DATE_TIME_FORMAT));
    }

}
