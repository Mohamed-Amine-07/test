package com.generix.legalreferential.service.dto.validation;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class DateFormatValidator implements ConstraintValidator<DateFormatConstraint, String> {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isEmpty()) {
            return true; // Autoriser les valeurs null ou vides
        }

        try {
            LocalDate.parse(value, FORMATTER);
            return true; // La date est valide
        } catch (DateTimeParseException e) {
            return false; // Format invalide
        }
    }
}
