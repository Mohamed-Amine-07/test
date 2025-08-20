package com.generix.legalreferential.web.rest.errors;

import com.generix.legalreferential.dtov2.response.*;
import com.generix.legalreferential.dtov2.response.FieldErrorV2;
import com.generix.legalreferential.service.common.UtilsService;
import com.generix.legalreferential.service.error.ErrorConstants;
import java.util.*;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.NativeWebRequest;

/**
 * Controller advice to translate specific MethodArgumentNotValidExceptionTranslator instances, often from invalid enum values.
 */
@ControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class MethodArgumentNotValidExceptionTranslator {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Erreur> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex, NativeWebRequest request) {
        HttpStatus status = (HttpStatus) ex.getStatusCode();
        String instance = Optional.ofNullable(UtilsService.getCurrentRequestUri()).map(Object::toString).orElse("");
        String type = ErrorConstants.CONSTRAINT_VIOLATION_TYPE.toString();

        Erreur erreur = isFromFlux13(ex) ? buildFlux13Error(ex, status, type, instance) : buildDefaultError(ex, status, type, instance);

        return new ResponseEntity<>(erreur, createHeaders(request), status);
    }

    private Erreur buildFlux13Error(MethodArgumentNotValidException ex, HttpStatus status, String type, String instance) {
        return new ErreurEtendue(
            type,
            "INVALID_REQUEST_PAYLOAD",
            status.value(),
            "Le contenu de la requête est invalide : certains champs sont manquants ou incorrects.",
            instance,
            FieldErrorV2.fromFieldErrorVMList(getFieldErrors(ex))
        );
    }

    private Erreur buildDefaultError(MethodArgumentNotValidException ex, HttpStatus status, String type, String instance) {
        List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();
        String detail;
        String title;

        if (fieldErrors.size() == 1) {
            FieldError fieldError = fieldErrors.get(0);
            String fieldName = fieldError.getField();
            String errorMessage = fieldError.getDefaultMessage();

            // Generate title based on error message
            if ("must not be null".equals(errorMessage)) {
                title = fieldName.toUpperCase() + "_NOTNULL";
                detail = errorMessage; // Use the raw error message for this case
            } else {
                title = fieldName.toUpperCase() + "_INVALID";
                detail = String.format("Erreur de validation pour le champ '%s': %s", fieldName, errorMessage);
            }
        } else {
            detail = fieldErrors
                .stream()
                .map(fieldError -> String.format("'%s': %s", fieldError.getField(), fieldError.getDefaultMessage()))
                .collect(Collectors.joining("; "));
            title = "VALIDATION_FAILED";
        }

        Erreur erreur = new Erreur().type(type).titre(title).statut(status.value()).detail(detail).instance(instance);
        return erreur;
    }

    private static boolean isFromFlux13(MethodArgumentNotValidException ex) {
        return (
            ex.getTarget() != null &&
            (ex.getTarget() instanceof com.generix.legalreferential.dtov2.annuaire.BatchImportContent ||
                ex.getBindingResult().getTarget() instanceof com.generix.legalreferential.dtov2.annuaire.BatchImportContent)
        );
    }

    /**
     * Creates HTTP headers, including the Content-Language.
     */
    private HttpHeaders createHeaders(NativeWebRequest request) {
        HttpHeaders headers = new HttpHeaders();
        // Set Content-Type to application/problem+json
        headers.set(HttpHeaders.CONTENT_TYPE, "application/problem+json");
        // Set Content-Language from Accept-Language, defaulting to "fr"
        String language = Optional.ofNullable(request.getHeader(HttpHeaders.ACCEPT_LANGUAGE)).orElse("fr");
        headers.set(HttpHeaders.CONTENT_LANGUAGE, language);
        return headers;
    }

    private static String generateFlux13ErrorCode(FieldError fieldError) {
        // Split into parts and clean indexes
        List<String> parts = Arrays.stream(fieldError.getField().split("\\."))
            .map(p -> p.replaceAll("\\[\\d+\\]", "")) // remove array indexes
            .filter(p -> !p.equalsIgnoreCase("codesRoutage") && !p.equalsIgnoreCase("lignesAdressage"))
            .toList();

        // Keep the last two parts if possible
        String fieldPath;
        if (parts.size() >= 2) {
            fieldPath = parts.get(parts.size() - 2) + "_" + parts.get(parts.size() - 1);
        } else {
            fieldPath = parts.get(parts.size() - 1);
        }
        fieldPath = fieldPath.toUpperCase();

        // Extract validation code
        String validationCode = "INVALID";
        if (fieldError.getCodes() != null && fieldError.getCodes().length > 0) {
            String[] codeParts = fieldError.getCodes()[0].split("\\.");
            if (codeParts.length > 0) {
                validationCode = codeParts[0].toUpperCase();
            }
        }

        return fieldPath + "_" + validationCode;
    }

    private List<FieldErrorVM> getFieldErrors(MethodArgumentNotValidException ex) {
        return ex
            .getBindingResult()
            .getFieldErrors()
            .stream()
            .map(f ->
                new FieldErrorVM(
                    generateFlux13ErrorCode(f),
                    f.getField(),
                    StringUtils.isNotBlank(f.getDefaultMessage()) ? f.getDefaultMessage() : f.getCode()
                )
            )
            .toList();
    }
}
