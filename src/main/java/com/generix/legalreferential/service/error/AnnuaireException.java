package com.generix.legalreferential.service.error;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.zalando.problem.AbstractThrowableProblem;
import org.zalando.problem.Status;
import org.zalando.problem.StatusType;
import org.zalando.problem.ThrowableProblem;

public class AnnuaireException extends AbstractThrowableProblem {

    private static final long serialVersionUID = 1L;

    public AnnuaireException(String entityName, String errorKey) {}

    public AnnuaireException(String defaultMessage, String entityName, String errorKey, Status status) {
        super(ErrorConstants.DEFAULT_TYPE, defaultMessage, status, null, null, null);
    }

    public AnnuaireException(Status status, String detail, @Nullable URI instance, @Nullable ThrowableProblem cause) {
        super(ErrorConstants.DEFAULT_TYPE, status.getReasonPhrase(), status, detail, instance, cause);
    }
}
