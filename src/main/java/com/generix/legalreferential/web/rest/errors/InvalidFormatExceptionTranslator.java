package com.generix.legalreferential.web.rest.errors;

import static com.generix.legalreferential.web.rest.AnnuaireResponseUtil.createHeaders;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.dtov2.response.Erreur;
import com.generix.legalreferential.service.common.UtilsService;
import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.ServletWebRequest;

/**
 * Controller advice to translate specific InvalidFormatException instances, often from invalid enum values.
 */
@ControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class InvalidFormatExceptionTranslator {

    private static final String DEFAULT_PROBLEM_URL = "/problem/invalid-format";

    /**
     * Handles exceptions thrown when an input value cannot be parsed into the target type, such as providing an invalid string for an Enum,
     * Boolean, or LocalDate.
     *
     * @param ex      the exception that was thrown.
     * @param request the current HTTP request.
     * @return a ResponseEntity containing a standardized {@link Erreur} DTO.
     */
    @ExceptionHandler(InvalidFormatException.class)
    public ResponseEntity<Erreur> handleInvalidFormatException(InvalidFormatException ex, HttpServletRequest request) {
        String fieldPath = UtilsService.getFieldPath(ex);
        String allowedValues = getAllowedValuesString(ex);
        HttpStatus status = HttpStatus.BAD_REQUEST;

        String detail = String.format(
            "La valeur '%s' n'est pas valide pour le champ '%s'. Les valeurs/formats autorisés sont : %s",
            ex.getValue(),
            fieldPath,
            allowedValues
        );

        String title = fieldPath.toUpperCase() + "_INVALID_FORMAT";

        Erreur erreur = new Erreur()
            .type(DEFAULT_PROBLEM_URL)
            .titre(title)
            .statut(status.value())
            .detail(detail)
            .instance(request.getRequestURI());

        return new ResponseEntity<>(erreur, createHeaders(new ServletWebRequest(request)), status);
    }

    /**
     * Retrieves the allowed values as a string for the given exception's target type.
     *
     * @param ex the {@link InvalidFormatException} to examine.
     * @return a string representing the allowed values for the target type.
     */
    private String getAllowedValuesString(InvalidFormatException ex) {
        Class<?> targetType = ex.getTargetType();
        if (targetType.isEnum()) {
            return Arrays.toString(targetType.getEnumConstants());
        } else if (targetType.equals(Boolean.class) || targetType.equals(boolean.class)) {
            return "[true, false]";
        } else if (targetType.equals(LocalDate.class)) {
            return "yyyy-MM-dd";
        } else if (targetType.equals(Integer.class) || targetType.equals(int.class)) {
            return "Integer";
        } else if (targetType.equals(BigDecimal.class)) {
            return "BigDecimal";
        } else if (targetType.equals(UUID.class)) {
            return "UUID";
        } else if (targetType.equals(LocalDateTime.class)) {
            return "yyyy-MM-dd T HH:MM:SS";
        }
        // Default case for other unsupported types
        return "Non spécifié";
    }
}
