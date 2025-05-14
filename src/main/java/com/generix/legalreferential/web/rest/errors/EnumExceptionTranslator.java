package com.generix.legalreferential.web.rest.errors;

import static com.generix.legalreferential.service.error.ErrorConstants.DEFAULT_TYPE;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.service.common.UtilsService;
import com.generix.legalreferential.web.rest.errors.ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder;
import java.util.Arrays;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.zalando.problem.Status;

@ControllerAdvice
public class EnumExceptionTranslator {

    @ExceptionHandler(InvalidFormatException.class)
    public ResponseEntity<Object> handleInvalidFormatException(InvalidFormatException ex) {
        return buildInvalidValueResponse(ex);
    }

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
            .withDetail(String.format("Invalid value provided for %s. Allowed values are: %s", fieldPath, allowedValuesString))
            .build();
        return ResponseEntity.badRequest().body(problem1);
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
        }
        // Default case for unsupported types
        return "N/A";
    }
}
