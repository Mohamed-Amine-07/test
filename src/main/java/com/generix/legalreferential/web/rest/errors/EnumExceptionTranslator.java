package com.generix.legalreferential.web.rest.errors;

import static com.generix.legalreferential.service.error.ErrorConstants.DEFAULT_TYPE;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.service.common.UtilsService;
import com.generix.legalreferential.web.rest.errors.ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder;
import java.time.LocalDate;
import java.util.Arrays;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.zalando.problem.Status;

@ControllerAdvice
public class EnumExceptionTranslator {

    @ExceptionHandler(InvalidFormatException.class)
    public ResponseEntity<Object> handleInvalidFormatException(InvalidFormatException ex) {
        return buildInvalidValueResponse(ex);
    }

    @ExceptionHandler(org.springframework.http.converter.HttpMessageNotReadableException.class)
    public ResponseEntity<Object> handleHttpMessageNotReadableException(org.springframework.http.converter.HttpMessageNotReadableException ex) {
        // Check if this is caused by an enum validation error
        Throwable cause = ex.getCause();
        if (cause instanceof com.fasterxml.jackson.databind.exc.ValueInstantiationException) {
            com.fasterxml.jackson.databind.exc.ValueInstantiationException valueEx = (com.fasterxml.jackson.databind.exc.ValueInstantiationException) cause;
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
     * Builds a custom error message for invalid values, depending on the target type.
     * <p>
     * This method handles the creation of a custom error response, which includes the field path, allowed values, and
     * status based on the target type of the exception (Enum, Boolean, or others).
     * </p>
     *
     * @param ex the {@link InvalidFormatException} containing the exception details
     * @return a {@link ResponseEntity} with the custom error message
     */
    private ResponseEntity<Object> buildInvalidValueResponse(InvalidFormatException ex) {
        // Get field path and allowed values based on the target type
        String fieldPath = UtilsService.getFieldPath(ex);
        String allowedValuesString = getAllowedValuesString(ex);

        // Create a custom error message
        ProblemDetailWithCauseCustom problem1 = ProblemDetailWithCauseCustomBuilder.instance()
            .withType(DEFAULT_TYPE)
            .withTitle("Bad Request")
            .withStatut(Status.BAD_REQUEST.getStatusCode())
            .withInstance(UtilsService.getCurrentRequestUri())
            .withDetail(String.format("Invalid value provided for %s. Allowed values/formats are: %s", fieldPath, allowedValuesString))
            .build();
        return ResponseEntity.badRequest().body(problem1);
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
        ProblemDetailWithCauseCustom problem = ProblemDetailWithCauseCustomBuilder.instance()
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
     * @param ex the {@link InvalidFormatException} to examine
     * @return a string representing the allowed values for the target type
     */
    private String getAllowedValuesString(InvalidFormatException ex) {
        if (ex.getTargetType().isEnum()) {
            // Get all allowed values for the Enum
            return Arrays.toString(ex.getTargetType().getEnumConstants());
        } else if (ex.getTargetType().equals(Boolean.class) || ex.getTargetType().equals(boolean.class)) {
            // Define allowed values for Boolean
            return "[true, false]";
        } else if (ex.getTargetType().equals(LocalDate.class)) {
            return "yyyy-MM-dd";
        }

        // Default case for unsupported types
        return "N/A";
    }
}
