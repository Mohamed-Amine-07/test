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

        if (!value.matches(Patterns.REGEX_MATRICULE_PLATEFORME)) {
            String message = format(
                "%s doit être composé exactement de 4 chiffres et ne peut pas avoir la valeur 9999 ou 0000.",
                fieldName
            );
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(message).addConstraintViolation();
            return false; // Format invalide
        }

        return true;
    }
}
