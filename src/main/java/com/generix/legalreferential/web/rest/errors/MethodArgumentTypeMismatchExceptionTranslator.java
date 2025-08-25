package com.generix.legalreferential.web.rest.errors;

import static com.generix.legalreferential.web.rest.AnnuaireResponseUtil.createHeaders;

import com.generix.legalreferential.dtov2.response.Erreur;
import com.generix.legalreferential.service.common.UtilsService;
import java.util.Optional;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/**
 * Controller advice to translate MethodArgumentTypeMismatchException instances.
 * This handles cases where method parameters cannot be converted to the required type
 * (e.g., String to Integer, String to Long, etc.)
 */
@ControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class MethodArgumentTypeMismatchExceptionTranslator {

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Erreur> handleMethodArgumentTypeMismatchException(
        MethodArgumentTypeMismatchException ex,
        NativeWebRequest request
    ) {
        String parameterName = ex.getName();
        Class<?> requiredType = ex.getRequiredType();
        Object value = ex.getValue();

        String detail = "Erreur de type d'argument dans la requête";
        String title = "ARGUMENT_TYPE_MISMATCH";
        String type = "/problem/argument-type-mismatch";

        if (parameterName != null && requiredType != null) {
            String expectedType = requiredType.getSimpleName();
            String actualValue = getReadableValue(value);

            detail = String.format(
                "Le paramètre '%s' a une valeur '%s' qui ne peut pas être convertie en type '%s'",
                parameterName,
                actualValue,
                expectedType
            );
            title = parameterName.toUpperCase() + "_TYPE_MISMATCH";
        }

        String instance = Optional.ofNullable(UtilsService.getCurrentRequestUri()).map(Object::toString).orElse("");

        Erreur erreur = new Erreur().type(type).titre(title).statut(HttpStatus.BAD_REQUEST.value()).detail(detail).instance(instance);

        return new ResponseEntity<>(erreur, createHeaders(request), HttpStatus.BAD_REQUEST);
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
