package com.generix.legalreferential.aop.logging;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.UUID;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * Aspect to manage and ensure the presence of a unique Request-Id for each HTTP request handled by REST controllers.
 * <p>
 * This aspect intercepts all methods within classes annotated with {@code @RestController} and performs the following:
 * <ul>
 *     <li>Checks if the incoming HTTP request contains a "Request-Id" header.</li>
 *     <li>If not present, generates a new UUID and sets it as the "Request-Id" header in the response.</li>
 *     <li>Stores the Request-Id in a ThreadLocal variable for easy retrieval within the request lifecycle.</li>
 *     <li>Logs the Request-Id for correlation purposes.</li>
 * </ul>
 * The Request-Id is cleared from ThreadLocal after the request is processed.
 * </p>
 */
@Aspect
@Component
public class RequestIdAspect {

    private static final Logger log = LoggerFactory.getLogger(RequestIdAspect.class);
    private static final String REQUEST_ID_HEADER = "Request-Id";

    // ThreadLocal to store the Request-Id
    private static final ThreadLocal<String> requestIdThreadLocal = new ThreadLocal<>();

    @Pointcut("within(@org.springframework.web.bind.annotation.RestController *)")
    public void restControllerMethods() {
        // Pointcut for REST controllers
    }

    @Around("restControllerMethods()")
    public Object ensureRequestId(ProceedingJoinPoint joinPoint) throws Throwable {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            HttpServletResponse response = attributes.getResponse();

            // Check if the Request-Id header is present
            String requestId = request.getHeader(REQUEST_ID_HEADER);
            if (requestId == null || requestId.isEmpty()) {
                // Generate a new UUID for the Request-Id header
                requestId = UUID.randomUUID().toString();
                log.info("Generated new Request-Id: {}", requestId);

                // Add the Request-Id header to the response
                if (response != null) {
                    response.setHeader(REQUEST_ID_HEADER, requestId);
                }
            }

            // Store the Request-Id in ThreadLocal for access in the API
            requestIdThreadLocal.set(requestId);

            // Log the Request-Id for correlation
            log.info("Request-Id for the request: {}", requestId);
        }

        // Proceed with the intercepted method
        try {
            return joinPoint.proceed();
        } finally {
            // Clear the ThreadLocal after the request completes
            requestIdThreadLocal.remove();
        }
    }

    /**
     * Retrieve the current Request-Id.
     */
    public static String getRequestId() {
        return requestIdThreadLocal.get();
    }
}
