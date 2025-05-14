package com.generix.legalreferential.service.dto.validation;

import com.generix.legalreferential.config.Patterns;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateFormatValidator implements ConstraintValidator<DateFormatConstraint, String> {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern(Patterns.DEFAULT_DATE_FORMAT);
    private static final LocalDate MIN_DATE = LocalDate.of(2000, 1, 1);
    private static final LocalDate MAX_DATE = LocalDate.of(2099, 12, 31);

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isEmpty()) {
            return true; // Autoriser les valeurs null ou vides
        }

        try {
            LocalDate date = LocalDate.parse(value, FORMATTER);
            if (date.isBefore(MIN_DATE) || date.isAfter(MAX_DATE)) {
                context.disableDefaultConstraintViolation();
                context
                    .buildConstraintViolationWithTemplate("La date doit être comprise entre 01-01-2000 et 31-12-2099.")
                    .addConstraintViolation();
                return false;
            }
            return true; // La date est valide et dans l'intervalle
        } catch (DateTimeParseException e) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Le format de la date doit être 'yyyy-MM-dd'.").addConstraintViolation();
            return false; // Format invalide
        }
    }
}
