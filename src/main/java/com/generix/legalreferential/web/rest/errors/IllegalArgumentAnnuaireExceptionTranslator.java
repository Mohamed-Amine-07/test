package com.generix.legalreferential.web.rest.errors;

import static com.generix.legalreferential.web.rest.AnnuaireResponseUtil.createHeaders;

import com.generix.legalreferential.dtov2.response.Erreur;
import com.generix.legalreferential.service.common.UtilsService;
import com.generix.legalreferential.service.error.IllegalArgumentAnnuaireException;
import java.util.Optional;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.NativeWebRequest;

/**
 * Controller advice to translate IllegalArgumentAnnuaireException instances.
 * This handles cases where invalid values are provided for any enum's fromValue method.
 */
@ControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class IllegalArgumentAnnuaireExceptionTranslator {

    @ExceptionHandler(IllegalArgumentAnnuaireException.class)
    public ResponseEntity<Erreur> handleIllegalArgumentAnnuaireException(IllegalArgumentAnnuaireException ex, NativeWebRequest request) {
        String detail = ex.getDetail();
        String title = ex.getTitle();
        String type = "/problem/invalid-enum-value";

        // If no specific detail is provided, create a helpful default message
        if (detail == null || detail.trim().isEmpty()) {
            detail = "La valeur fournie pour l'énumération n'est pas valide. " + "Veuillez vérifier les valeurs acceptées et réessayer.";
        }

        String instance = Optional.ofNullable(UtilsService.getCurrentRequestUri()).map(Object::toString).orElse("");

        Erreur erreur = new Erreur().type(type).titre(title).statut(HttpStatus.BAD_REQUEST.value()).detail(detail).instance(instance);

        return new ResponseEntity<>(erreur, createHeaders(request), HttpStatus.BAD_REQUEST);
    }
}
