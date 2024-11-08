package com.generix.legalreferential.web.rest.errors;

import org.zalando.problem.AbstractThrowableProblem;
import org.zalando.problem.Status;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

public class AlertException  extends AbstractThrowableProblem {

    private static final long serialVersionUID = 1L;

    private final String entityName;

    private final String errorKey;

    public AlertException(String entityName, String errorKey) {
        this.entityName = entityName;
        this.errorKey = errorKey;
    }

    public AlertException(String defaultMessage, String entityName, String errorKey , Status status) {
        super(ErrorConstants.DEFAULT_TYPE, defaultMessage, status, null, null, null, getAlertParameters(entityName, errorKey));
        this.entityName = entityName;
        this.errorKey = errorKey;
    }

    private static Map<String, Object> getAlertParameters(String entityName, String errorKey) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("message", "error." + errorKey);
        parameters.put("params", entityName);
        return parameters;
    }
}
