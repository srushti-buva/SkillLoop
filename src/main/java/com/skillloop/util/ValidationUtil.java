package com.skillloop.util;

import java.util.regex.Pattern;

/** Server-side input checks. */
public final class ValidationUtil {
    private static final Pattern EMAIL = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private ValidationUtil() {
    }

    public static String required(String value, String field, int maxLength) {
        if (value == null || value.isBlank()) {
            throw new ValidationException(field + " is required.");
        }
        String text = value.trim();
        if (text.length() > maxLength) {
            throw new ValidationException(field + " is too long.");
        }
        return text;
    }

    public static String email(String value) {
        String text = required(value, "Email", 150).toLowerCase();
        if (!EMAIL.matcher(text).matches()) {
            throw new ValidationException("Enter a valid email address.");
        }
        return text;
    }

    public static String password(String value) {
        if (value == null || value.length() < 8 || value.length() > 64
                || !value.matches(".*[A-Za-z].*") || !value.matches(".*\\d.*")) {
            throw new ValidationException("Password needs 8 to 64 characters with a letter and a number.");
        }
        return value;
    }

    public static int positiveInt(String value, String field) {
        try {
            int number = Integer.parseInt(value);
            if (number > 0) {
                return number;
            }
        } catch (NumberFormatException e) {
            // handled below
        }
        throw new ValidationException(field + " must be a positive number.");
    }
}
