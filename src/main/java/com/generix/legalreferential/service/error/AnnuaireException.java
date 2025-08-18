package com.generix.legalreferential.service.error;

import jakarta.servlet.http.HttpServletRequest;
import java.net.URI;
import org.springframework.web.context.request.*;
import org.zalando.problem.*;

public class AnnuaireException extends AbstractThrowableProblem {

    private static final long serialVersionUID = 1L;

    public AnnuaireException(String entityName, String errorKey) {}

    public AnnuaireException(String defaultMessage, String entityName, String errorKey, Status status) {
        super(ErrorConstants.DEFAULT_TYPE, errorKey, status, defaultMessage, getCurrentRequestUri(), null);
    }

    public AnnuaireException(String defaultMessage, String errorKey, Status status) {
        super(ErrorConstants.DEFAULT_TYPE, errorKey, status, defaultMessage, getCurrentRequestUri(), null);
    }

    public AnnuaireException(Status status, String detail) {
        this(status.getReasonPhrase(), status, detail, ErrorConstants.DEFAULT_TYPE);
    }

    public AnnuaireException(String title, Status status, String detail, URI type) {
        super(
            type == null ? ErrorConstants.DEFAULT_TYPE : type,
            title == null || title.isEmpty() || title.trim().isEmpty() ? status.getReasonPhrase() : title,
            status == null ? Status.INTERNAL_SERVER_ERROR : status,
            detail,
            getCurrentRequestUri(),
            null
        );
    }

    public static URI getCurrentRequestUri() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            return URI.create(request.getRequestURI());
        }
        return null;
    }
}
