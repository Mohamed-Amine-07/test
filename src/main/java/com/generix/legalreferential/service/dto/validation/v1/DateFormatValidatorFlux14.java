package com.generix.legalreferential.service.dto.validation.v1;

import com.generix.legalreferential.config.Patterns;
import jakarta.validation.*;
import java.time.LocalDate;
import java.time.format.*;

public class DateFormatValidatorFlux14 implements ConstraintValidator<DateFormatConstraintFlux14, String> {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern(Patterns.DEFAULT_DATE_FORMAT);

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isEmpty()) {
            return true; // Allow null or empty values
        }

        try {
            LocalDate.parse(value, FORMATTER);
            return true; // Format is valid
        } catch (DateTimeParseException e) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Le format de la date doit être 'yyyy-MM-dd'.").addConstraintViolation();
            return false; // Invalid format
        }
    }
}
