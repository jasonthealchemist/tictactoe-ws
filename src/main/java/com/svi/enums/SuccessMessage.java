package com.svi.enums;

public enum SuccessMessage {
    PLAYER_SAVED("Player saved."),
    RECORD_SAVED("Record saved."),
    RECORDS_FOUND("Records found.");

    private final String message;

    SuccessMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
