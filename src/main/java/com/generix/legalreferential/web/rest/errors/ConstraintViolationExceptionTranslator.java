package com.generix.legalreferential.web.rest.errors;

import static com.generix.legalreferential.web.rest.AnnuaireResponseUtil.createHeaders;

import com.generix.legalreferential.dtov2.response.Erreur;
import com.generix.legalreferential.service.common.UtilsService;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.NativeWebRequest;

/**
 * Controller advice to translate ConstraintViolationException instances.
 * This handles cases where validation constraints are violated during method execution
 * (e.g., @Valid, @Validated annotations, manual validation)
 */
@ControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class ConstraintViolationExceptionTranslator {

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Erreur> handleConstraintViolationException(ConstraintViolationException ex, NativeWebRequest request) {
        Set<ConstraintViolation<?>> violations = ex.getConstraintViolations();

        String detail = "Erreur de validation des contraintes";
        String title = "CONSTRAINT_VIOLATION";
        String type = "/problem/constraint-violation";

        if (!violations.isEmpty()) {
            // Get the first violation to create a meaningful error message
            ConstraintViolation<?> firstViolation = violations.iterator().next();
            String propertyPath = firstViolation.getPropertyPath().toString();
            String message = firstViolation.getMessage();
            Object invalidValue = firstViolation.getInvalidValue();

            // Create readable value representation
            String readableValue = getReadableValue(invalidValue);

            if (propertyPath.isEmpty()) {
                // Method-level validation
                detail = String.format("Violation de contrainte: %s. Valeur reçue: %s", message, readableValue);
                title = "METHOD_CONSTRAINT_VIOLATION";
            } else {
                // Field-level validation - extract only the field name from nested paths
                String fieldName = extractFieldName(propertyPath);
                detail = String.format(
                    "Le champ '%s' a une valeur '%s' qui ne respecte pas la contrainte: %s",
                    fieldName,
                    readableValue,
                    message
                );
                title = fieldName.toUpperCase() + "_CONSTRAINT_VIOLATION";
            }

            // If there are multiple violations, add a note
            if (violations.size() > 1) {
                detail += String.format(" (et %d autres violations)", violations.size() - 1);
            }
        }

        String instance = Optional.ofNullable(UtilsService.getCurrentRequestUri()).map(Object::toString).orElse("");

        Erreur erreur = new Erreur().type(type).titre(title).statut(HttpStatus.BAD_REQUEST.value()).detail(detail).instance(instance);

        return new ResponseEntity<>(erreur, createHeaders(request), HttpStatus.BAD_REQUEST);
    }

    /**
     * Extracts the field name from a property path, removing nested paths and array indices
     * Examples:
     * - "SIRENCODEINSEESIRENGET.SIREN" → "SIREN"
     * - "user.address.street" → "street"
     * - "items[0].name" → "name"
     * - "simpleField" → "simpleField"
     */
    private String extractFieldName(String propertyPath) {
        if (propertyPath == null || propertyPath.isEmpty()) {
            return propertyPath;
        }

        // Split by dots and take the last part
        String[] parts = propertyPath.split("\\.");
        String lastPart = parts[parts.length - 1];

        // Remove array indices if present (e.g., "items[0]" → "items")
        if (lastPart.contains("[")) {
            lastPart = lastPart.substring(0, lastPart.indexOf("["));
        }

        return lastPart;
    }

    /**
     * Converts the value to a readable string representation
     */
    private String getReadableValue(Object value) {
        if (value == null) {
            return "null";
        }

        // Handle arrays
        if (value.getClass().isArray()) {
            if (value instanceof String[]) {
                String[] stringArray = (String[]) value;
                if (stringArray.length == 0) {
                    return "[]";
                }
                return "[" + String.join(", ", stringArray) + "]";
            } else if (value instanceof Object[]) {
                Object[] objectArray = (Object[]) value;
                if (objectArray.length == 0) {
                    return "[]";
                }
                // Show first few elements and total count
                StringBuilder sb = new StringBuilder("[");
                for (int i = 0; i < Math.min(3, objectArray.length); i++) {
                    if (i > 0) sb.append(", ");
                    sb.append(objectArray[i] != null ? objectArray[i].toString() : "null");
                }
                if (objectArray.length > 3) {
                    sb.append("... (total: ").append(objectArray.length).append(" éléments)");
                }
                sb.append("]");
                return sb.toString();
            } else {
                return value.getClass().getSimpleName() + " (tableau)";
            }
        }

        // Handle Lists
        if (value instanceof java.util.List) {
            java.util.List<?> list = (java.util.List<?>) value;
            if (list.isEmpty()) {
                return "[]";
            }
            // Show first few elements and total count
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < Math.min(3, list.size()); i++) {
                if (i > 0) sb.append(", ");
                Object item = list.get(i);
                sb.append(item != null ? item.toString() : "null");
            }
            if (list.size() > 3) {
                sb.append("... (total: ").append(list.size()).append(" éléments)");
            }
            sb.append("]");
            return sb.toString();
        }

        // Handle other types
        return value.toString();
    }
}
