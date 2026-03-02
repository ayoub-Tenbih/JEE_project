package com.example.forum.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class DateTimeUtil {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private DateTimeUtil() {}

    public static LocalDateTime parse(String value) {
        if (value == null || value.isEmpty()) return null;
        try {
            return LocalDateTime.parse(value.replace('T', ' ').substring(0, 19), FORMATTER);
        } catch (Exception e) {
            return null;
        }
    }

    public static String format(LocalDateTime dt) {
        return dt == null ? null : dt.format(FORMATTER);
    }
}
