package com.generix.legalreferential.service.dto.validation;

import static java.lang.String.format;

import com.generix.legalreferential.config.Patterns;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import org.apache.commons.lang3.StringUtils;

public class AlphanumericExtendedValidator implements ConstraintValidator<AlphanumericExtendedConstraint, String> {

    private String fieldName;
    private int length;
    private int maxLength;
    private int minLength;
    private String message;

    @Override
    public void initialize(AlphanumericExtendedConstraint constraintAnnotation) {
        this.fieldName = constraintAnnotation.fieldName();
        this.length = constraintAnnotation.length();
        this.maxLength = constraintAnnotation.maxLength();
        this.minLength = constraintAnnotation.minLength();
        this.message = constraintAnnotation.message();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        validateLengthConstraints(context);

        if (StringUtils.isBlank(value)) {
            return true;
        }

        int trimmedLength = value.trim().length();

        boolean validLength =
            (length != Integer.MAX_VALUE && minLength == Integer.MIN_VALUE && maxLength == Integer.MAX_VALUE && trimmedLength == length) ||
            (
                length == Integer.MAX_VALUE &&
                minLength != Integer.MIN_VALUE &&
                maxLength != Integer.MAX_VALUE &&
                minLength <= trimmedLength &&
                trimmedLength <= maxLength
            ) ||
            (
                length == Integer.MAX_VALUE &&
                minLength != Integer.MIN_VALUE &&
                maxLength == Integer.MAX_VALUE &&
                minLength <= trimmedLength
            ) ||
            (length == Integer.MAX_VALUE && minLength == Integer.MIN_VALUE && maxLength != Integer.MAX_VALUE && trimmedLength <= maxLength);

        if (!value.matches(Patterns.REGEX_ALPHANUMERIC_EXTENDED) || !validLength) {
            throwError(context, generateErrorMessage());
            return false;
        }

        return true;
    }

    private void validateLengthConstraints(ConstraintValidatorContext context) {
        boolean isInvalidLengthCombination =
            (length != Integer.MAX_VALUE && minLength != Integer.MIN_VALUE) ||
            (length != Integer.MAX_VALUE && maxLength != Integer.MAX_VALUE);
        if (isInvalidLengthCombination) {
            throwError(
                context,
                "Tu ne peux pas spécifier simultanément les valeurs des combinaisons `(length, minLength)` ou `(length, maxLength)`dans`AlphanumericExtendedConstraint`."
            );
        }
    }

    private String generateErrorMessage() {
        if (length != Integer.MAX_VALUE) {
            return formatMessage(
                "%s doit être d'une longeur exactement %s et ne peut contenir que des chiffres, des lettres non accentuées (majuscules et minuscules), des espaces, des tirets (-) et des underscores (_).",
                fieldName,
                length
            );
        }
        if (minLength != Integer.MIN_VALUE && maxLength != Integer.MAX_VALUE) {
            return formatMessage(
                "%s doit être d'une longeur entre %s et %s et ne peut contenir que des chiffres, des lettres non accentuées (majuscules et minuscules), des espaces, des tirets (-) et des underscores (_).",
                fieldName,
                minLength,
                maxLength
            );
        }
        if (minLength != Integer.MIN_VALUE) {
            return formatMessage(
                "%s doit être d'une longeur minimim %s et ne peut contenir que des chiffres, des lettres non accentuées (majuscules et minuscules), des espaces, des tirets (-) et des underscores (_).",
                fieldName,
                minLength
            );
        }
        if (maxLength != Integer.MAX_VALUE) {
            return formatMessage(
                "%s doit être d'une longeur maximum %s et ne peut contenir que des chiffres, des lettres non accentuées (majuscules et minuscules), des espaces, des tirets (-) et des underscores (_).",
                fieldName,
                maxLength
            );
        }
        return formatMessage(
            "%s ne peut contenir que des chiffres, des lettres non accentuées (majuscules et minuscules), des espaces, des tirets (-) et des underscores (_).",
            fieldName
        );
    }

    private String formatMessage(String defaultMessage, Object... args) {
        return message.trim().isEmpty() ? format(defaultMessage, args) : message;
    }

    private void throwError(ConstraintValidatorContext context, String message) {
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(message).addConstraintViolation();
    }
}
