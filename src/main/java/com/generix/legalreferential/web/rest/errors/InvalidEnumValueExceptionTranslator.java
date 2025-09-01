package com.generix.legalreferential.web.rest.errors;

import static com.generix.legalreferential.web.rest.AnnuaireResponseUtil.createHeaders;

import com.generix.legalreferential.dtov2.response.Erreur;
import com.generix.legalreferential.service.common.UtilsService;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.NativeWebRequest;

/**
 * Controller advice to translate InvalidEnumValueException instances.
 * This handles cases where invalid enum values are provided during deserialization or validation.
 */
@ControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class InvalidEnumValueExceptionTranslator {

    private static final String DEFAULT_PROBLEM_URL = "/problem/invalid-enum-value";

    @ExceptionHandler(InvalidEnumValueException.class)
    public ResponseEntity<Erreur> handleInvalidEnumValueException(InvalidEnumValueException ex, NativeWebRequest request) {
        String enumType = ex.getEnumType();
        String invalidValue = ex.getInvalidValue();
        String validValues = ex.getValidValues();
        HttpStatus status = HttpStatus.BAD_REQUEST;

        String detail = String.format(
            "La valeur '%s' n'est pas valide. Les valeurs autorisées sont : %s",
            invalidValue,
            enumType,
            validValues
        );

        String title = enumType.toUpperCase() + "_INVALID_ENUM_VALUE";

        Erreur erreur = new Erreur()
            .type(DEFAULT_PROBLEM_URL)
            .titre(title)
            .statut(status.value())
            .detail(detail)
            .instance(UtilsService.getCurrentRequestUri().toString());

        return new ResponseEntity<>(erreur, createHeaders(request), status);
    }
}
