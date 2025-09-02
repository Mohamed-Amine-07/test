package com.generix.legalreferential.web.rest.errors;

import com.generix.legalreferential.service.error.ErrorConstants;
import com.generix.legalreferential.web.rest.errors.ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder;
import java.net.URI;
import org.springframework.http.HttpStatus;
import org.springframework.web.ErrorResponseException;

@SuppressWarnings("java:S110") // Inheritance tree of classes should not be too deep
public class BadRequestAlertException extends ErrorResponseException {

    private static final long serialVersionUID = 1L;

    private final String entityName;

    private final String errorKey;

    public BadRequestAlertException(String defaultMessage) {
        super(HttpStatus.BAD_REQUEST, null);
        this.entityName = null;
        this.errorKey = null;
    }

    public BadRequestAlertException(String defaultMessage, String entityName, String errorKey) {
        this(ErrorConstants.DEFAULT_TYPE, defaultMessage, entityName, errorKey);
    }

    public BadRequestAlertException(URI type, String defaultMessage, String entityName, String errorKey) {
        super(
            HttpStatus.BAD_REQUEST,
            ProblemDetailWithCauseCustomBuilder.instance()
                .withType(type)
                .withTitle(defaultMessage)
                .withStatut(HttpStatus.BAD_REQUEST.value())
                .withProperty("message", "error." + errorKey)
                .withProperty("params", entityName)
                .build(),
            null
        );
        this.entityName = entityName;
        this.errorKey = errorKey;
    }

    public String getEntityName() {
        return entityName;
    }

    public String getErrorKey() {
        return errorKey;
    }

    public ProblemDetailWithCauseCustom getProblemDetailWithCause() {
        return (ProblemDetailWithCauseCustom) this.getBody();
    }
}
