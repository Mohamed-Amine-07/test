package com.generix.legalreferential.web.rest.errors;

import com.generix.legalreferential.dtov2.response.Erreur;
import com.generix.legalreferential.dtov2.response.ErreurEtendue;
import com.generix.legalreferential.service.common.UtilsService;
import com.generix.legalreferential.service.error.ErrorConstants;
import java.util.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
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
            getFieldErrors(ex)
        );
    }

    private Erreur buildDefaultError(MethodArgumentNotValidException ex, HttpStatus status, String type, String instance) {
        return new Erreur()
            .type(type)
            .titre(getCustomizedTitle(ex))
            .statut(status.value())
            .detail(getCustomizedErrorDetails(ex))
            .instance(instance);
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
        // Set Content-Language from Accept-Language, defaulting to "fr"
        String language = Optional.ofNullable(request.getHeader(HttpHeaders.ACCEPT_LANGUAGE)).orElse("fr");
        headers.set(HttpHeaders.CONTENT_LANGUAGE, language);
        return headers;
    }

    private String getCustomizedErrorDetails(MethodArgumentNotValidException ex) {
        // Gérer les erreurs de validation
        List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();
        if (!fieldErrors.isEmpty()) {
            return fieldErrors.get(0).getDefaultMessage();
        }
        return "Validation error";
    }

    private String getCustomizedTitle(MethodArgumentNotValidException ex) {
        return ex
            .getBindingResult()
            .getFieldErrors()
            .stream()
            .findFirst()
            .map(MethodArgumentNotValidExceptionTranslator::generateCustomizedErrorCode)
            .orElse("VALIDATION_ERROR");
    }

    private static String generateCustomizedErrorCode(FieldError fieldError) {
        String fieldName = fieldError.getField();
        if (fieldName.contains(".")) {
            fieldName = fieldName.substring(fieldName.lastIndexOf('.') + 1);
        }
        fieldName = fieldName.toUpperCase();
        String validationCode = "INVALID"; // Default validation code
        if (fieldError.getCodes() != null && fieldError.getCodes().length > 0) {
            String[] codeParts = fieldError.getCodes()[0].split("\\.");
            if (codeParts.length > 0) {
                validationCode = codeParts[0].toUpperCase();
            }
        }
        return fieldName + "_" + validationCode;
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
