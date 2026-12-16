package com.svi.validation;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class DateTimeValidator implements ConstraintValidator<ValidDateTime, String> {

    // STRICT with "uuuu": 2026-02-30 and 25:00:00 are rejected
    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss").withResolverStyle(ResolverStyle.STRICT);

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true; // @NotBlank reports the missing value
        }
        try {
            LocalDateTime.parse(value, FORMAT);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}