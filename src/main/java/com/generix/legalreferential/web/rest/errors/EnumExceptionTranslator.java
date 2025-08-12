package com.generix.legalreferential.web.rest.errors;

import static com.generix.legalreferential.service.error.ErrorConstants.DEFAULT_TYPE;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.dtov2.response.Erreur;
import com.generix.legalreferential.service.common.UtilsService;
import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.util.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.zalando.problem.Status;

/**
 * Controller advice to translate specific InvalidFormatException instances, often from invalid enum values.
 */
@ControllerAdvice
public class EnumExceptionTranslator {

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

        String fieldName = fieldPath;
        if (fieldName.contains(".")) {
            fieldName = fieldName.substring(fieldName.lastIndexOf('.') + 1);
        }
        String title = fieldName.replaceAll("\\[\\d+\\]", "").toUpperCase() + "_INVALID_FORMAT";

        Erreur erreur = new Erreur()
            .type(DEFAULT_PROBLEM_URL)
            .titre(title)
            .statut(status.value())
            .detail(detail)
            .instance(request.getRequestURI());

        return new ResponseEntity<>(erreur, createHeaders(request), status);
    }

    @ExceptionHandler(org.springframework.http.converter.HttpMessageNotReadableException.class)
    public ResponseEntity<Object> handleHttpMessageNotReadableException(
        org.springframework.http.converter.HttpMessageNotReadableException ex
    ) {
        // Check if this is caused by an enum validation error
        Throwable cause = ex.getCause();
        if (cause instanceof com.fasterxml.jackson.databind.exc.ValueInstantiationException) {
            com.fasterxml.jackson.databind.exc.ValueInstantiationException valueEx =
                (com.fasterxml.jackson.databind.exc.ValueInstantiationException) cause;
            Throwable rootCause = valueEx.getCause();
            if (rootCause instanceof IllegalArgumentException) {
                IllegalArgumentException illegalArgEx = (IllegalArgumentException) rootCause;
                if (illegalArgEx.getMessage() != null && illegalArgEx.getMessage().contains("Unexpected value")) {
                    return buildEnumValidationResponse(illegalArgEx);
                }
            }
        }
        // For all other HttpMessageNotReadableExceptions, let the main ExceptionTranslator handle them
        throw ex;
    }

    // Note: ServletException handling removed because it's a checked exception
    // and the main ExceptionTranslator should handle it properly

    /**
     * Creates HTTP headers, including the Content-Language.
     */
    private HttpHeaders createHeaders(HttpServletRequest request) {
        HttpHeaders headers = new HttpHeaders();
        // Set Content-Language from Accept-Language, defaulting to "fr"
        String language = Optional.ofNullable(request.getHeader("Accept-Language")).orElse("fr");
        headers.add(HttpHeaders.CONTENT_LANGUAGE, language);
        return headers;
    }

    /**
     * Builds a custom error response for enum validation errors.
     * This handles cases where enum deserialization fails due to invalid values.
     *
     * @param ex the {@link IllegalArgumentException} containing the exception details
     * @return a {@link ResponseEntity} with the custom error message
     */
    private ResponseEntity<Object> buildEnumValidationResponse(IllegalArgumentException ex) {
        // Extract the invalid value from the exception message
        // Message format: "Unexpected value 'X'"
        String message = ex.getMessage();
        String invalidValue = "unknown";
        if (message.contains("'") && message.lastIndexOf("'") > message.indexOf("'")) {
            invalidValue = message.substring(message.indexOf("'") + 1, message.lastIndexOf("'"));
        }

        // Create a custom error message
        ProblemDetailWithCauseCustom problem = ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder.instance()
            .withType(DEFAULT_TYPE)
            .withTitle("Invalid request format")
            .withStatut(Status.BAD_REQUEST.getStatusCode())
            .withInstance(UtilsService.getCurrentRequestUri())
            .withDetail(String.format("Invalid value '%s' for field 'motif'", invalidValue))
            .build();

        return ResponseEntity.badRequest().body(problem);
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
        }
        // Default case for other unsupported types
        return "N/A";
    }
}
