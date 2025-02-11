package com.generix.legalreferential.service.error;

import java.net.URI;
import javax.servlet.http.HttpServletRequest;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.zalando.problem.AbstractThrowableProblem;
import org.zalando.problem.Status;
import org.zalando.problem.ThrowableProblem;

public class AnnuaireException extends AbstractThrowableProblem {

    private static final long serialVersionUID = 1L;

    public AnnuaireException(String entityName, String errorKey) {}

    public AnnuaireException(String defaultMessage, String entityName, String errorKey, Status status) {
        super(ErrorConstants.DEFAULT_TYPE, errorKey, status, defaultMessage, getCurrentRequestUri(), null);
    }

    public AnnuaireException(Status status, String detail, @Nullable ThrowableProblem cause) {
        super(ErrorConstants.DEFAULT_TYPE, status.getReasonPhrase(), status, detail, getCurrentRequestUri(), cause);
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
