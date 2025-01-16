package com.generix.legalreferential.service.error;

import org.zalando.problem.AbstractThrowableProblem;
import org.zalando.problem.Status;

public class AnnuaireException extends AbstractThrowableProblem {

    private static final long serialVersionUID = 1L;

    private final String entityName;

    private final String errorKey;

    public AnnuaireException(String entityName, String errorKey) {
        this.entityName = entityName;
        this.errorKey = errorKey;
    }

    public AnnuaireException(String defaultMessage, String entityName, String errorKey , Status status) {
        super(ErrorConstants.DEFAULT_TYPE, defaultMessage, status, errorKey, null, null);
        this.entityName = entityName;
        this.errorKey = errorKey;
    }
}
