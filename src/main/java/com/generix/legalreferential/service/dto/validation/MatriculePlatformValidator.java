package com.generix.legalreferential.service.dto.validation;

import static java.lang.String.format;

import com.generix.legalreferential.config.Patterns;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MatriculePlatformValidator implements ConstraintValidator<MatriculePlatformConstraint, String> {

    private String fieldName;

    @Override
    public void initialize(MatriculePlatformConstraint constraintAnnotation) {
        this.fieldName = constraintAnnotation.fieldName();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.trim().isEmpty()) {
            return true;
        }

        // First check if it's exactly 4 digits
        if (!value.matches("^\\d{4}$")) {
            String message = format("%s doit être composé exactement de 4 chiffres.", fieldName);
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(message).addConstraintViolation();
            return false;
        }

        // Then check for reserved values in Flux 13 (0000 and 9999 are NOT ALLOWED)
        if ("0000".equals(value) || "9999".equals(value)) {
            String message = format(
                "%s ne peut pas avoir la valeur %s. Les valeurs 0000 et 9999 sont réservées et interdites en Flux 13.",
                fieldName,
                value
            );
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(message).addConstraintViolation();
            return false;
        }

        return true;
    }
}
