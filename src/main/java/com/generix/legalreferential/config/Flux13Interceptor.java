package com.generix.legalreferential.config;

import com.generix.legalreferential.web.rest.annuairepublic.v2.impl.ExtentionFlux13ApiController;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class Flux13Interceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (handler instanceof HandlerMethod method) {
            String controllerName = method.getBeanType().getSimpleName();
            String methodName = method.getMethod().getName();

            if (controllerName.equals(ExtentionFlux13ApiController.class.getSimpleName()) && methodName.equals("lignesAnnuaireEtCodesRoutagePost")) {
                Flux13ContextHolder.setFlux13(true);
            }
        }
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        Flux13ContextHolder.clear();
    }
}
