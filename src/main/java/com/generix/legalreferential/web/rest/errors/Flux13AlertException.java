package com.generix.legalreferential.web.rest.errors;

import com.generix.legalreferential.dtov2.response.FieldErrorV2;
import com.generix.legalreferential.service.common.UtilsService;
import com.generix.legalreferential.service.error.ErrorConstants;
import java.io.Serial;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.zalando.problem.AbstractThrowableProblem;
import org.zalando.problem.Status;

public class Flux13AlertException extends AbstractThrowableProblem {

    @Serial
    private static final long serialVersionUID = -79419960389764319L;

    private static final String FIELD_ERRORS_KEY = "fieldErrors";

    private static final List<FieldErrorV2> ALERTS = new ArrayList<>();

    public Flux13AlertException() {
        super(
            ErrorConstants.DEFAULT_TYPE,
            "INVALID_REQUEST_PAYLOAD",
            Status.BAD_REQUEST,
            "Le contenu de la requête est invalide : certains champs manquants ou incorrects.",
            UtilsService.getCurrentRequestUri(),
            null,
            Map.of(FIELD_ERRORS_KEY, ALERTS.toString())
        );
    }

    public static void addAlert(String title, String field, String message) {
        ALERTS.add(new FieldErrorV2(title, field, message));
    }

    public static void addAllAlerts(List<FieldErrorV2> alerts) {
        ALERTS.addAll(alerts);
    }

    public static void clearAlerts() {
        ALERTS.clear();
    }

    public static List<FieldErrorV2> getAlerts() {
        return ALERTS;
    }
}
