package com.generix.legalreferential.web.rest.errors;

import static org.springframework.core.annotation.AnnotatedElementUtils.findMergedAnnotation;

import com.generix.legalreferential.service.error.*;
import com.generix.legalreferential.web.rest.errors.ProblemDetailWithCauseCustom.ProblemDetailWithCauseCustomBuilder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.*;
import java.net.URI;
import java.util.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.dao.*;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageConversionException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.lang.Nullable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.*;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import tech.jhipster.config.JHipsterConstants;
import tech.jhipster.web.util.HeaderUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
    protected ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        log.error("HTTP message not readable exception", ex);

        NativeWebRequest nativeRequest = (NativeWebRequest) request;
        ProblemDetailWithCauseCustom pdCause = wrapAndCustomizeProblem(ex, nativeRequest);

        String language = Optional.ofNullable(request.getHeader(HttpHeaders.ACCEPT_LANGUAGE)).orElse("fr");

        if (headers == null) {
            headers = new HttpHeaders();
        }
        headers.set(HttpHeaders.CONTENT_LANGUAGE, language);

        return handleExceptionInternal(
            ex,
            pdCause,
            headers,
            HttpStatusCode.valueOf(pdCause.getStatut()),
            request
        );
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

        return handleExceptionInternal(
            (Exception) ex,
            pdCause,
            headers,
            HttpStatusCode.valueOf(pdCause.getStatut()),
            request
        );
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

        Map<String, Object> problemProperties = problem.getProperties();
        if (
            (err instanceof MethodArgumentNotValidException fieldException) &&
                (problemProperties == null || !problemProperties.containsKey(FIELD_ERRORS_KEY))
        ) problem.setProperty(FIELD_ERRORS_KEY, getFieldErrors(fieldException));

        problem.setCause(buildCause(err.getCause(), request).orElse(null));

        return problem;
    }

    private String extractTitle(Throwable err, int statusCode) {
        return getCustomizedTitle(err) != null ? getCustomizedTitle(err) : extractTitleForResponseStatus(err, statusCode);
    }

    private List<FieldErrorVM> getFieldErrors(MethodArgumentNotValidException ex) {
        return ex
            .getBindingResult()
            .getFieldErrors()
            .stream()
            .map(f ->
                new FieldErrorVM(
                    f.getObjectName().replaceFirst("DTO$", ""),
                    f.getField(),
                    StringUtils.isNotBlank(f.getDefaultMessage()) ? f.getDefaultMessage() : f.getCode()
                )
            )
            .toList();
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

    private URI getMappedType(Throwable err) {
        if (err instanceof MethodArgumentNotValidException) return ErrorConstants.CONSTRAINT_VIOLATION_TYPE;
        if (err instanceof HttpMessageNotReadableException) return ErrorConstants.CONSTRAINT_VIOLATION_TYPE;
        return ErrorConstants.DEFAULT_TYPE;
    }

    private String getMappedMessageKey(Throwable err) {
        if (err instanceof MethodArgumentNotValidException) {
            return ErrorConstants.ERR_VALIDATION;
        } else if (err instanceof HttpMessageNotReadableException) {
            return ErrorConstants.ERR_VALIDATION;
        } else if (err instanceof ConcurrencyFailureException || err.getCause() instanceof ConcurrencyFailureException) {
            return ErrorConstants.ERR_CONCURRENCY_FAILURE;
        }
        return null;
    }

    private String getCustomizedTitle(Throwable err) {
        if (err instanceof MethodArgumentNotValidException) return "Method argument not valid";
        if (err instanceof HttpMessageNotReadableException) return "Invalid request format";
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

        // Gérer les erreurs de parsing JSON (valeurs d'énumération invalides, format incorrect, etc.)
        if (err instanceof HttpMessageNotReadableException ex) {
            String message = ex.getMessage();
            if (message != null) {
                // Extraire le détail de l'erreur Jackson
                if (message.contains("Cannot deserialize value")) {
                    // Erreur d'énumération invalide
                    if (message.contains("not one of the values accepted for Enum class")) {
                        return extractEnumValidationError(message);
                    }
                    return "Invalid value in request body";
                } else if (message.contains("Cannot construct instance")) {
                    // Erreur de construction d'instance (énumération invalide)
                    return extractInstanceConstructionError(message);
                } else if (message.contains("Unrecognized field")) {
                    return "Unknown field in request: " + extractUnrecognizedField(message);
                }
                return "Invalid JSON format: " + message.split(":")[0];
            }
            return "Invalid request format";
        }

        Collection<String> activeProfiles = Arrays.asList(env.getActiveProfiles());
        if (activeProfiles.contains(JHipsterConstants.SPRING_PROFILE_PRODUCTION)) {
            if (err instanceof HttpMessageConversionException) return "Unable to convert http message";
            if (err instanceof DataAccessException) return "Failure during data access";
            if (containsPackageName(err.getMessage())) return "Unexpected runtime exception";
        }
        return err.getCause() != null ? err.getCause().getMessage() : err.getMessage();
    }

    /**
     * Extract enum validation error details from Jackson error message
     */
    private String extractEnumValidationError(String message) {
        try {
            // Extract field name and invalid value
            if (message.contains("from String \"")) {
                String invalidValue = message.substring(message.indexOf("from String \"") + 13);
                invalidValue = invalidValue.substring(0, invalidValue.indexOf("\""));

                if (message.contains("for field ")) {
                    String fieldName = message.substring(message.indexOf("for field ") + 10);
                    fieldName = fieldName.substring(0, fieldName.indexOf(" "));
                    return String.format("Invalid value '%s' for field '%s'", invalidValue, fieldName);
                }
                return String.format("Invalid enum value: '%s'", invalidValue);
            }
            return "Invalid enumeration value";
        } catch (Exception e) {
            return "Invalid enumeration value";
        }
    }

    /**
     * Extract instance construction error details (for enum validation errors)
     */
    private String extractInstanceConstructionError(String message) {
        try {
            // Message format: "Cannot construct instance of `com.generix.legalreferential.dtov2.flux14v2.Statut`, problem: Unexpected value 'Z'"
            if (message.contains("problem: Unexpected value")) {
                String invalidValue = message.substring(message.indexOf("Unexpected value '") + 18);
                invalidValue = invalidValue.substring(0, invalidValue.indexOf("'"));

                // Extract field name from class name
                String className = message.substring(message.indexOf("instance of `") + 13);
                className = className.substring(0, className.indexOf("`"));
                String fieldName = className.substring(className.lastIndexOf(".") + 1).toLowerCase();

                return String.format("Invalid value '%s' for field '%s'", invalidValue, fieldName);
            } else if (message.contains("problem:")) {
                String problem = message.substring(message.indexOf("problem:") + 8);
                return problem.split("\n")[0].trim();
            }
            return message.split(":")[1].trim();
        } catch (Exception e) {
            return "Invalid enum value";
        }
    }

    /**
     * Extract construction error details
     */
    private String extractConstructionError(String message) {
        try {
            if (message.contains("problem:")) {
                String problem = message.substring(message.indexOf("problem:") + 8);
                return problem.split("\n")[0].trim();
            }
            return message.split(":")[1].trim();
        } catch (Exception e) {
            return "construction error";
        }
    }

    /**
     * Extract unrecognized field name
     */
    private String extractUnrecognizedField(String message) {
        try {
            if (message.contains("\"") && message.indexOf("\"") != message.lastIndexOf("\"")) {
                String fieldName = message.substring(message.indexOf("\"") + 1);
                fieldName = fieldName.substring(0, fieldName.indexOf("\""));
                return fieldName;
            }
            return "unknown field";
        } catch (Exception e) {
            return "unknown field";
        }
    }

    private HttpStatus getMappedStatus(Throwable err) {
        // Where we disagree with Spring defaults
        if (err instanceof AccessDeniedException) return HttpStatus.FORBIDDEN;
        if (err instanceof ConcurrencyFailureException) return HttpStatus.CONFLICT;
        if (err instanceof BadCredentialsException) return HttpStatus.UNAUTHORIZED;
        if (err instanceof ValidationException) return HttpStatus.BAD_REQUEST;
        if (err instanceof AnnuaireException && null != ((AnnuaireException) err).getStatus()) return HttpStatus.valueOf(((AnnuaireException) err).getStatus().getStatusCode());
        return null;
    }

    private URI getPathValue(NativeWebRequest request) {
        if (request == null) return URI.create("about:blank");
        return URI.create(extractURI(request));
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
