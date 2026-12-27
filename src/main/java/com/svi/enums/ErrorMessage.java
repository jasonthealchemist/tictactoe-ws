package com.svi.enums;

public enum ErrorMessage {
    RECORD_NOT_SAVED("Record could not be saved."),
    RECORD_NOT_FOUND("Record not found."),
    UNEXPECTED_EXCEPTION("The server ran into an unexpected exception.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
