package com.generix.legalreferential.service.dto.validation;

import static java.lang.String.format;

import com.generix.legalreferential.config.Patterns;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.apache.commons.lang3.StringUtils;

public class OnlyDigitsValidator implements ConstraintValidator<OnlyDigitsConstraint, String> {

    private String fieldName;
    private int length;
    private int maxLength;
    private int minLength;
    private String message;

    @Override
    public void initialize(OnlyDigitsConstraint constraintAnnotation) {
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

        if (StringUtils.isBlank(value)) {
            return true;
        }

        int trimmedLength = value.trim().length();

        boolean matchesPattern = value.matches(Patterns.DIGITS_ONLY_REGEX);
        boolean validLength = isValidLength(trimmedLength);

        if (!matchesPattern || !validLength) {
            throwError(context, generateErrorMessage());
            return false;
        }

        return true;
    }

    private boolean isValidLength(int length) {
        if (this.length != Integer.MAX_VALUE) {
            return length == this.length;
        }

        if (minLength != Integer.MIN_VALUE && maxLength != Integer.MAX_VALUE) {
            return length >= minLength && length <= maxLength;
        }

        if (minLength != Integer.MIN_VALUE) {
            return length >= minLength;
        }

        if (maxLength != Integer.MAX_VALUE) {
            return length <= maxLength;
        }

        // Aucun critère de longueur défini, on considère comme valide
        return true;
    }

    private void validateLengthConstraints(ConstraintValidatorContext context) {
        // Cas interdits : combinaison simultanée de length avec minLength ou maxLength
        if (length != Integer.MAX_VALUE) {
            if (minLength != Integer.MIN_VALUE || maxLength != Integer.MAX_VALUE) {
                throwError(context, "Tu ne peux pas spécifier `length` avec `minLength` ou `maxLength` dans `OnlyDigitsConstraint`.");
            }
        }

        // Cas interdit : minLength >= maxLength
        if (length == Integer.MAX_VALUE && minLength != Integer.MIN_VALUE && maxLength != Integer.MAX_VALUE && minLength >= maxLength) {
            throwError(context, "`minLength` doit être strictement inférieur à `maxLength` dans `OnlyDigitsConstraint`.");
        }
    }

    private String generateErrorMessage() {
        if (length != Integer.MAX_VALUE) {
            return formatMessage("%s doit contenir exactement %s chiffres.", fieldName, length);
        }
        if (minLength != Integer.MIN_VALUE && maxLength != Integer.MAX_VALUE) {
            return formatMessage("%s doit contenir entre %s et %s chiffres.", fieldName, minLength, maxLength);
        }
        if (minLength != Integer.MIN_VALUE) {
            return formatMessage("%s doit contenir minimum %s chiffres.", fieldName, minLength);
        }
        if (maxLength != Integer.MAX_VALUE) {
            return formatMessage("%s doit contenir maximum %s chiffres.", fieldName, maxLength);
        }
        return formatMessage("%s doit contenir seulement des chiffres.", fieldName);
    }

    private String formatMessage(String defaultMessage, Object... args) {
        return message.trim().isEmpty() ? format(defaultMessage, args) : message;
    }

    private void throwError(ConstraintValidatorContext context, String message) {
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(message).addConstraintViolation();
    }
}
