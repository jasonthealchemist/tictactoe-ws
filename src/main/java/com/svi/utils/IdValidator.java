package com.svi.utils;

import com.svi.enums.ErrorMessage;
import com.svi.constant.ValidationPatterns;
import com.svi.exceptions.RecordNotFoundException;

import java.util.regex.Pattern;

public final class IdValidator {

    private static final Pattern UUID = Pattern.compile(ValidationPatterns.UUID);

    private IdValidator() {
    }

    public static void requireValid(String id) {
        if (id == null || !UUID.matcher(id).matches()) {
            throw new RecordNotFoundException(ErrorMessage.RECORD_NOT_FOUND.getMessage());
        }
    }
}
