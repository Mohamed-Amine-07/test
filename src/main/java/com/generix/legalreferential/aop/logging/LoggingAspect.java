package com.generix.legalreferential.aop.logging;

import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Date;

import com.generix.legalreferential.security.SecurityUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Level;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.context.support.StandardServletEnvironment;
import tech.jhipster.config.JHipsterConstants;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.ws.rs.core.Response;

import static org.slf4j.LoggerFactory.getLogger;

/**
 * Aspect for logging execution of service and repository Spring components.
 *
 * By default, it only runs with the "dev" profile.
 */
@Aspect
@Component
@Scope(value = "request", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class LoggingAspect extends ServletRequestAttributes {

    private final Environment env;

    @Autowired(required = false)
    protected HttpServletRequest request;

    private static final Logger log = getLogger(LoggingAspect.class);

    public LoggingAspect(Environment env, HttpServletRequest request) {
        super(request);
        this.env = env;
    }

    /**
     * Pointcut that matches all repositories, services and Web REST endpoints.
     */
    @Pointcut(
        "within(@org.springframework.stereotype.Repository *)" +
        " || within(@org.springframework.stereotype.Service *)" +
        " || within(@org.springframework.web.bind.annotation.RestController *)"
    )
    public void springBeanPointcut() {
        // Method is empty as this is just a Pointcut, the implementations are in the advices.
    }

    /**
     * Pointcut that matches all Spring beans in the application's main packages.
     */
    @Pointcut(
        "within(com.generix.legalreferential.repository..*)" +
        " || within(com.generix.legalreferential.service..*)" +
        " || within(com.generix.legalreferential.web.rest..*)"
    )
    public void applicationPackagePointcut() {
        // Method is empty as this is just a Pointcut, the implementations are in the advices.
    }

    /**
     * Retrieves the {@link Logger} associated to the given {@link JoinPoint}.
     *
     * @param joinPoint join point we want the logger for.
     * @return {@link Logger} associated to the given {@link JoinPoint}.
     */
    private Logger logger(JoinPoint joinPoint) {
        return LoggerFactory.getLogger(joinPoint.getSignature().getDeclaringTypeName());
    }

    /**
     * Advice that logs methods throwing exceptions.
     *
     * @param joinPoint join point for advice.
     * @param e exception.
     */
    @AfterThrowing(pointcut = "applicationPackagePointcut() && springBeanPointcut()", throwing = "e")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable e) {
        if (env.acceptsProfiles(Profiles.of(JHipsterConstants.SPRING_PROFILE_DEVELOPMENT))) {
            logger(joinPoint)
                .error(
                    "Exception in {}() with cause = '{}' and exception = '{}'",
                    joinPoint.getSignature().getName(),
                    e.getCause() != null ? e.getCause() : "NULL",
                    e.getMessage(),
                    e
                );
        } else {
            logger(joinPoint)
                .error(
                    "Exception in {}() with cause = {}",
                    joinPoint.getSignature().getName(),
                    e.getCause() != null ? e.getCause() : "NULL"
                );
        }
    }

    /**
     * Advice that logs when a method is entered and exited.
     *
     * @param joinPoint join point for advice.
     * @return result.
     * @throws Throwable throws {@link IllegalArgumentException}.
     */
    @Around("applicationPackagePointcut() && springBeanPointcut()")
    @Scope(value = "session", proxyMode = ScopedProxyMode.TARGET_CLASS)
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        Logger log = logger(joinPoint);
        long start = System.currentTimeMillis();
        Object proceed;
        Response response = null;
        log.debug("Enter: {}() with argument[s] = {}", joinPoint.getSignature().getName(), Arrays.toString(joinPoint.getArgs()));
        try {
            if(RequestContextHolder.getRequestAttributes()!=null) {
                Object result = joinPoint.proceed();
                if (result instanceof Response) {
                    response = (Response) result;
                }
                log.debug("Exit: {}() with result = {}", joinPoint.getSignature().getName(), result);
                if (response != null)
                    logDetails(joinPoint, System.currentTimeMillis() - start, response.getStatusInfo().getStatusCode(), response.getStatusInfo().getReasonPhrase());
                return result;
            }
            return null;
        } catch (IllegalArgumentException e) {
            if(response!=null)
                logDetails(joinPoint, System.currentTimeMillis() - start, response.getStatusInfo().getStatusCode(), e.getMessage());
            log.error("Illegal argument: {} in {}()", Arrays.toString(joinPoint.getArgs()), joinPoint.getSignature().getName());
            throw e;
        }
    }

    private void logDetails(ProceedingJoinPoint joinPoint, long executionTime, int status, String statusMessage) {
        String logToShow = "";
        String endpoint = "";
        String method = null;
        String tenantName = null;
        if(joinPoint != null && joinPoint.getSignature() != null) {
            endpoint = joinPoint.getSignature().getDeclaringTypeName() + "." + joinPoint.getSignature().getName();
        }
        String user ="";
        try{
            user = String.valueOf(SecurityUtils.getCurrentUserLogin());;
        }catch(Exception e){
            user = SecurityUtils.getClientIDCurrentUser();
        }

        if(request != null) {
            method = request.getMethod();
            tenantName = request.getHeader("X-TenantID");
        }

        long start = System.currentTimeMillis();
        logToShow+=("\"level\" : \""+ ((log.isDebugEnabled()) ? Level.DEBUG.name() : Level.INFO.name()) + "\", ");
        logToShow+=("\"timestamp\" : \""+(new Timestamp(start)).toString() + "\", ");
        logToShow+=("\"SystemId\" : \"" + SecurityUtils.getClientIDCurrentUser() + "\", ");
        logToShow+=("\"ComponentID\" : \"TBD\", ");
        if(StringUtils.isNotBlank(endpoint))
            logToShow+=("\"operationId\" : \"" + endpoint.split("\\.")[endpoint.split("\\.").length-1]+"\", ");
        else
            logToShow+=("\"operationId\" : \"Undefined\", ");
        if(request != null)
            logToShow+=("\"CorrelationId\" : \""+ request.getParameter("requestId")+"\", ");
        else
            logToShow+=("\"CorrelationId\" : \"Undefined\", ");
        if(tenantName != null)
            logToShow+=("\"TenantId\" : \""+ tenantName+"\", ");
        else
            logToShow+=("\"TenantId\" : \"Undefined\", ");
        if(request != null)
            logToShow+=("\"insatnceId\" : \""+ request.getSession().getId()+"\", ");
        else
            logToShow+=("\"insatnceId\" : \"Undefined\", ");
        logToShow+=("\"Starttime\" : \""+ start + "ms"+"\", ");
        logToShow+=("\"Execution time\" : \""+ executionTime + "ms"+"\", ");
        logToShow+=("\"message\" : \""+ statusMessage+"\", ");
        if(tenantName != null)
            logToShow+=("\"http method\" : \""+ method+"\", ");
        else
            logToShow+=("\"http method\" : \"Undefined\", ");
        logToShow+=("\"Status\" : \""+ status+"\", ");
        logToShow+=("\"clientId\" :"+SecurityUtils.getClientIDCurrentUser()+"\", ");
        if(request != null)
            logToShow+=("\"realm\" : "+request.getHeader("Origin")+"\", ");
        else
            logToShow+=("\"realm\" : "+request.getHeader("Origin")+"\", ");
        logToShow+=("\"userId\" : "+user+"\"");
        log.info(logToShow);
    }


    @Override
    public void setAttribute(String name, Object value, int scope) {
        if (scope == SCOPE_REQUEST) {
            if (!isRequestActive()) {
                return;
            }
            this.request.setAttribute(name, value);
        }
        else {
            HttpSession session = super.getSession(true);
            session.setAttribute(name, value);
        }
    }

}
