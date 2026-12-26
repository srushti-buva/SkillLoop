package com.skillloop.util;

/** Invalid user input; the message can be shown to the user. */
public class ValidationException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public ValidationException(String message) {
        super(message);
    }
}
