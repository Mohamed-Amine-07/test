package com.generix.legalreferential.web.rest.errors;

import static com.generix.legalreferential.service.error.ErrorConstants.DEFAULT_TYPE;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import java.net.URI;
import java.util.Arrays;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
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
                .withType(DEFAULT_TYPE)
                .withTitle("Bad Request")
                .withStatus(Status.BAD_REQUEST)
                .withInstance(getCurrentRequestUri())
                .withDetail(
                    String.format(
                        "Invalid value provided for %s. Allowed values are: %s",
                        ex.getPath().get(ex.getPath().size() - 1).getFieldName(),
                        allowedValuesString
                    )
                )
                .build();

            return ResponseEntity.badRequest().body(problem);
        } else if (ex.getTargetType().equals(Boolean.class) || ex.getTargetType().equals(boolean.class)) {
            // Define allowed values for Boolean
            String allowedValuesString = "[true, false]";

            // Create a custom error message
            Problem problem = Problem
                .builder()
                .withType(DEFAULT_TYPE)
                .withTitle("Bad Request")
                .withStatus(Status.BAD_REQUEST)
                .withInstance(getCurrentRequestUri())
                .withDetail(
                    String.format(
                        "Invalid value provided for %s. Allowed values are: %s",
                        ex.getPath().get(ex.getPath().size() - 1).getFieldName(),
                        allowedValuesString
                    )
                )
                .build();

            return ResponseEntity.badRequest().body(problem);
        }
        return ResponseEntity.badRequest().build();
    }

    public static URI getCurrentRequestUri() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            return URI.create(request.getRequestURI());
        }
        return null;
    }
}
