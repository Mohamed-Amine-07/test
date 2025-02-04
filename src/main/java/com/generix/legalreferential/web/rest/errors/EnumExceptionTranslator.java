package com.generix.legalreferential.web.rest.errors;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import java.util.Arrays;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.zalando.problem.Problem;
import org.zalando.problem.Status;

@ControllerAdvice
public class EnumExceptionTranslator {

    @ExceptionHandler(InvalidFormatException.class)
    public ResponseEntity<Problem> handleInvalidFormatException(InvalidFormatException ex) {
        // Check if the target type is an Enum
        if (ex.getTargetType().isEnum()) {
            // Get all allowed values for the Enum
            Object[] allowedValues = ex.getTargetType().getEnumConstants();
            String allowedValuesString = Arrays.toString(allowedValues);

            // Create a custom error message
            Problem problem = Problem
                .builder()
                .withTitle("Bad Request")
                .withStatus(Status.BAD_REQUEST)
                .withDetail(
                    String.format(
                        "Invalid value provided for %s. Allowed values are: %s",
                        ex.getPath().get(0).getFieldName(),
                        allowedValuesString
                    )
                )
                .build();

            return ResponseEntity.badRequest().body(problem);
        }
        return ResponseEntity.badRequest().build();
    }
}
