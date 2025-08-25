package com.generix.legalreferential.web.rest.errors;

import com.generix.legalreferential.dtov2.response.ErreurEtendue;
import com.generix.legalreferential.dtov2.response.FieldErrorV2;
import com.generix.legalreferential.service.error.ErrorConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.NativeWebRequest;

import static com.generix.legalreferential.web.rest.AnnuaireResponseUtil.createHeaders;

/**
 * Controller advice to translate specific Flux13ExceptionTranslator instances, often from invalid enum values.
 */
@ControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class Flux13ExceptionTranslator {

    @ExceptionHandler(Flux13AlertException.class)
    public ResponseEntity<ErreurEtendue> handleFlow13AlertException(Flux13AlertException ex, NativeWebRequest request) {
        String type = ErrorConstants.CONSTRAINT_VIOLATION_TYPE.toString();
        HttpStatus status = ex.getStatus() != null ? HttpStatus.valueOf(ex.getStatus().getStatusCode()) : HttpStatus.INTERNAL_SERVER_ERROR;
        String instance = null;
        if (ex.getInstance() != null) {
            instance = ex.getInstance().toString();
        }

        List<FieldErrorV2> alertsSnapshot = new ArrayList<>(Flux13AlertException.getAlerts());

        ErreurEtendue erreur = new ErreurEtendue(type, ex.getTitle(), status.value(), ex.getDetail(), instance,alertsSnapshot);

        Flux13AlertException.clearAlerts();

        HttpHeaders headers = createHeaders(request);

        return new ResponseEntity<>(erreur, headers, status);
    }
}
