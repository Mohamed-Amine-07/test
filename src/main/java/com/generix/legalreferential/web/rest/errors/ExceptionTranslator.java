package com.generix.legalreferential.web.rest.errors;

import static org.springframework.core.annotation.AnnotatedElementUtils.findMergedAnnotation;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;
import com.generix.legalreferential.dtov2.response.Erreur;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.web.rest.errors.ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ValidationException;
import java.net.URI;
import java.util.*;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.dao.*;
import org.springframework.http.*;
import org.springframework.http.converter.*;
import org.springframework.lang.Nullable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.*;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import org.zalando.problem.Status;
import tech.jhipster.config.JHipsterConstants;
import tech.jhipster.web.util.HeaderUtil;

/**
 * Controller advice to translate the server side exceptions to client-friendly json structures.
 * The error response follows RFC7807 - Problem Details for HTTP APIs (https://tools.ietf.org/html/rfc7807).
 */
@ControllerAdvice
public class ExceptionTranslator extends ResponseEntityExceptionHandler {

    private static final String FIELD_ERRORS_KEY = "fieldErrors";
    private static final String MESSAGE_KEY = "message";
    private static final String PATH_KEY = "path";
    private static final boolean CASUAL_CHAIN_ENABLED = false;

    private static final Logger log = LoggerFactory.getLogger(ExceptionTranslator.class);

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final Environment env;

    public ExceptionTranslator(Environment env) {
        this.env = env;
    }

    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(
        HttpMessageNotReadableException ex,
        HttpHeaders headers,
        HttpStatusCode status,
        WebRequest request
    ) {
        String detail = "Erreur de format dans la requête JSON";
        String title = "JSON_INVALID_FORMAT";
        String type = "/problem/invalid-format";

        Throwable cause = ex.getCause();
        if (cause instanceof JsonProcessingException jsonEx) {
            if (jsonEx instanceof UnrecognizedPropertyException unrecognizedEx) {
                String fieldName = unrecognizedEx.getPropertyName();
                Collection<Object> knownProperties = unrecognizedEx.getKnownPropertyIds();

                detail = String.format("Le champ '%s' n'est pas reconnu. Les champs autorisés sont : %s", fieldName, knownProperties);
                title = fieldName.toUpperCase() + "_UNKNOWN_FIELD";
            } else if (jsonEx instanceof JsonMappingException mappingEx) {
                String path = getJsonPath(mappingEx);
                if (path != null && !path.isEmpty()) {
                    detail = String.format("Erreur de format JSON au niveau du champ '%s': %s", path, mappingEx.getOriginalMessage());
                    title = path.toUpperCase() + "_INVALID_FORMAT";
                }
            }
        }

        Erreur erreur = new Erreur()
            .type(type)
            .titre(title)
            .statut(HttpStatus.BAD_REQUEST.value())
            .detail(detail)
            .instance(getRequestUriWithoutPathParamValue((NativeWebRequest) request).toString());

        headers.set(HttpHeaders.CONTENT_LANGUAGE, Optional.ofNullable(request.getHeader(HttpHeaders.ACCEPT_LANGUAGE)).orElse("fr"));

        return new ResponseEntity<>(erreur, headers, HttpStatus.BAD_REQUEST);
    }

    /**
     * Extracts the JSON path from a JsonMappingException.
     */
    private String getJsonPath(JsonMappingException ex) {
        if (ex.getPath() == null || ex.getPath().isEmpty()) {
            return null;
        }

        StringBuilder path = new StringBuilder();
        for (JsonMappingException.Reference ref : ex.getPath()) {
            if (path.length() > 0) {
                path.append(".");
            }
            if (ref.getFieldName() != null) {
                path.append(ref.getFieldName());
            } else if (ref.getIndex() >= 0) {
                path.append("[").append(ref.getIndex()).append("]");
            }
        }
        return path.toString();
    }

    @ExceptionHandler(AnnuaireException.class)
    public ResponseEntity<Erreur> handleAnnuaireException(AnnuaireException ex, NativeWebRequest request) {
        Erreur erreur = new Erreur()
            .type(ex.getType() != null ? ex.getType().toString() : getRequestUriWithoutPathParamValue(request).toString())
            .titre(ex.getTitle())
            .statut(ex.getStatus() != null ? ex.getStatus().getStatusCode() : Status.INTERNAL_SERVER_ERROR.getStatusCode())
            .detail(ex.getDetail())
            .instance(ex.getInstance() != null ? ex.getInstance().toString() : getRequestUriWithoutPathParamValue(request).toString());

        HttpHeaders headers = new HttpHeaders();
        String language = Optional.ofNullable(request.getHeader(HttpHeaders.ACCEPT_LANGUAGE)).orElse("fr");
        headers.set(HttpHeaders.CONTENT_LANGUAGE, language);

        HttpStatus status = ex.getStatus() != null ? HttpStatus.valueOf(ex.getStatus().getStatusCode()) : HttpStatus.INTERNAL_SERVER_ERROR;

        return new ResponseEntity<>(erreur, headers, status);
    }

    @ExceptionHandler
    public ResponseEntity<Object> handleAnyException(Throwable ex, NativeWebRequest request) {
        ProblemDetailWithCauseCustom pdCause = wrapAndCustomizeProblem(ex, request);

        String language = Optional.ofNullable(request.getHeader(HttpHeaders.ACCEPT_LANGUAGE)).orElse("fr");

        HttpHeaders headers = buildHeaders(ex);
        if (headers == null) {
            headers = new HttpHeaders();
        }
        headers.set(HttpHeaders.CONTENT_LANGUAGE, language);

        return handleExceptionInternal((Exception) ex, pdCause, headers, HttpStatusCode.valueOf(pdCause.getStatut()), request);
    }

    @Nullable
    @Override
    protected ResponseEntity<Object> handleExceptionInternal(
        Exception ex,
        @Nullable Object body,
        HttpHeaders headers,
        HttpStatusCode statusCode,
        WebRequest request
    ) {
        body = body == null ? wrapAndCustomizeProblem((Throwable) ex, (NativeWebRequest) request) : body;
        return super.handleExceptionInternal(ex, body, headers, statusCode, request);
    }

    protected ProblemDetailWithCauseCustom wrapAndCustomizeProblem(Throwable ex, NativeWebRequest request) {
        return customizeProblem(getProblemDetailWithCause(ex), ex, request);
    }

    private ProblemDetailWithCauseCustom getProblemDetailWithCause(Throwable ex) {
        if (
            ex instanceof ErrorResponseException exp && exp.getBody() instanceof ProblemDetailWithCauseCustom problemDetailWithCause
        ) return problemDetailWithCause;
        return ProblemDetailWithCauseCustomBuilder.instance().withStatut(toStatus(ex).value()).build();
    }

    protected ProblemDetailWithCauseCustom customizeProblem(ProblemDetailWithCauseCustom problem, Throwable err, NativeWebRequest request) {
        if (problem.getStatut() <= 0) problem.setStatut(toStatus(err));
        problem.setStatus(0);
        problem.setType(getRequestUriWithoutPathParamValue(request));

        // higher precedence to Custom/ResponseStatus types
        String title = extractTitle(err, problem.getStatut());
        String problemTitle = problem.getTitre();
        if (problemTitle == null || !problemTitle.equals(title)) {
            problem.setTitre(title);
        }

        if (problem.getDetail() == null) {
            // higher precedence to cause
            problem.setDetail(getCustomizedErrorDetails(err));
        }

        problem.setCause(buildCause(err.getCause(), request).orElse(null));

        return problem;
    }

    private String extractTitle(Throwable err, int statusCode) {
        return getCustomizedTitle(err) != null ? getCustomizedTitle(err) : extractTitleForResponseStatus(err, statusCode);
    }

    private String extractTitleForResponseStatus(Throwable err, int statusCode) {
        ResponseStatus specialStatus = extractResponseStatus(err);
        return specialStatus == null ? HttpStatus.valueOf(statusCode).getReasonPhrase() : specialStatus.reason();
    }

    private String extractURI(NativeWebRequest request) {
        HttpServletRequest nativeRequest = request.getNativeRequest(HttpServletRequest.class);
        return nativeRequest != null ? nativeRequest.getRequestURI() : StringUtils.EMPTY;
    }

    private HttpStatus toStatus(final Throwable throwable) {
        // Let the ErrorResponse take this responsibility
        if (throwable instanceof ErrorResponse err) return HttpStatus.valueOf(err.getBody().getStatus());

        return Optional.ofNullable(getMappedStatus(throwable)).orElse(
            Optional.ofNullable(resolveResponseStatus(throwable)).map(ResponseStatus::value).orElse(HttpStatus.INTERNAL_SERVER_ERROR)
        );
    }

    private ResponseStatus extractResponseStatus(final Throwable throwable) {
        return Optional.ofNullable(resolveResponseStatus(throwable)).orElse(null);
    }

    private ResponseStatus resolveResponseStatus(final Throwable type) {
        final ResponseStatus candidate = findMergedAnnotation(type.getClass(), ResponseStatus.class);
        return candidate == null && type.getCause() != null ? resolveResponseStatus(type.getCause()) : candidate;
    }

    private String getCustomizedTitle(Throwable err) {
        if (err instanceof MethodArgumentNotValidException ex) {
            return ex
                .getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(fieldError -> {
                    String fieldName = fieldError.getField();
                    if (fieldName.contains(".")) {
                        fieldName = fieldName.substring(fieldName.lastIndexOf('.') + 1);
                    }
                    fieldName = fieldName.toUpperCase();
                    String validationCode = "INVALID"; // Default validation code
                    if (fieldError.getCodes() != null && fieldError.getCodes().length > 0) {
                        String[] codeParts = fieldError.getCodes()[0].split("\\.");
                        if (codeParts.length > 0) {
                            validationCode = codeParts[0].toUpperCase();
                        }
                    }
                    return fieldName + "_" + validationCode;
                })
                .orElse("VALIDATION_ERROR");
        }
        return null;
    }

    private String getCustomizedErrorDetails(Throwable err) {
        // Gérer les erreurs de validation
        if (err instanceof MethodArgumentNotValidException ex) {
            List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();
            if (!fieldErrors.isEmpty()) {
                return fieldErrors.get(0).getDefaultMessage();
            }
            return "Validation error";
        }

        Collection<String> activeProfiles = Arrays.asList(env.getActiveProfiles());
        if (activeProfiles.contains(JHipsterConstants.SPRING_PROFILE_PRODUCTION)) {
            if (err instanceof HttpMessageConversionException) return "Unable to convert http message";
            if (err instanceof DataAccessException) return "Failure during data access";
            if (containsPackageName(err.getMessage())) return "Unexpected runtime exception";
        }
        return err.getCause() != null ? err.getCause().getMessage() : err.getMessage();
    }

    private HttpStatus getMappedStatus(Throwable err) {
        // Where we disagree with Spring defaults
        if (err instanceof AccessDeniedException) return HttpStatus.FORBIDDEN;
        if (err instanceof ConcurrencyFailureException) return HttpStatus.CONFLICT;
        if (err instanceof BadCredentialsException) return HttpStatus.UNAUTHORIZED;
        if (err instanceof ValidationException) return HttpStatus.BAD_REQUEST;
        if (err instanceof AnnuaireException && null != ((AnnuaireException) err).getStatus()) return HttpStatus.valueOf(
            ((AnnuaireException) err).getStatus().getStatusCode()
        );
        return null;
    }

    private HttpHeaders buildHeaders(Throwable err) {
        return err instanceof BadRequestAlertException badRequestAlertException
            ? HeaderUtil.createFailureAlert(
                applicationName,
                true,
                badRequestAlertException.getEntityName(),
                badRequestAlertException.getErrorKey(),
                badRequestAlertException.getMessage()
            )
            : null;
    }

    public Optional<ProblemDetailWithCauseCustom> buildCause(final Throwable throwable, NativeWebRequest request) {
        if (throwable != null && isCasualChainEnabled()) {
            return Optional.of(customizeProblem(getProblemDetailWithCause(throwable), throwable, request));
        }
        return Optional.ofNullable(null);
    }

    private boolean isCasualChainEnabled() {
        // Customize as per the needs
        return CASUAL_CHAIN_ENABLED;
    }

    private boolean containsPackageName(String message) {
        // This list is for sure not complete
        return StringUtils.containsAny(
            message,
            "org.",
            "java.",
            "net.",
            "jakarta.",
            "javax.",
            "com.",
            "io.",
            "de.",
            "com.generix.legalreferential"
        );
    }

    private URI getRequestUriWithoutPathParamValue(NativeWebRequest webRequest) {
        HttpServletRequest request = webRequest.getNativeRequest(HttpServletRequest.class);
        if (request == null) {
            return URI.create("");
        }

        String requestURI = request.getRequestURI();

        int lastSlash = requestURI.lastIndexOf('/');
        if (lastSlash > 0) {
            String lastSegment = requestURI.substring(lastSlash + 1);
            int colonIndex = lastSegment.indexOf(':');
            if (colonIndex > 0) {
                return URI.create(requestURI.substring(0, lastSlash + 1) + lastSegment.substring(0, colonIndex));
            }
        }

        return URI.create(requestURI);
    }
}
