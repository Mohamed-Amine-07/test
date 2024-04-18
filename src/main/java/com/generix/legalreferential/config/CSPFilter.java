package com.generix.legalreferential.config;

/*
 * Copyright (c) 2022.
 * created by S. Mansour
 */

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

/**
 * Servlet Filter implementation class CORSFilter
 */
// Enable it for Servlet 3.x implementations
/* @ WebFilter(asyncSupported = true, urlPatterns = { "/*" }) */
@Component
public class CSPFilter implements Filter {

    HttpSecurity http;

    private final ApplicationProperties applicationProperties;

    /**
     * Default constructor.
     */
    public CSPFilter(HttpSecurity http, ApplicationProperties applicationProperties) {
        this.http = http;
        this.applicationProperties = applicationProperties;
    }

    /**
     * @see Filter#doFilter(ServletRequest, ServletResponse, FilterChain)
     */
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain)
        throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        try {
            String path = this.getBaseUrl(request).replaceFirst("^(http[s]?://www\\.|http[s]?://|www\\.)", "");
            String urlStagingValue = this.applicationProperties.getCsp().getUrl_auth_server() != null
                ? this.applicationProperties.getCsp().getUrl_auth_server()
                : " ";
            this.http.headers()
                .contentSecurityPolicy(
                    "upgrade-insecure-requests; default-src 'self' https://" +
                    path +
                    "/management/info; object-src 'none'; script-src 'self'; style-src 'unsafe-inline' ; img-src 'self' blob: data:;media-src 'self'; font-src 'self' fonts.googleapis.com https://fonts.gstatic.com data:; manifest-src 'self';frame-ancestors 'self'; script-src-elem 'self' 'unsafe-eval' 'unsafe-inline' 'sha256-lORdH+xgZyIKM4m/pbgIvmmu0dneq5lJZe5IFv7e/Pk='; script-src-attr 'unsafe-inline' 'report-sample'; style-src-elem 'self' 'unsafe-inline' " +
                    path +
                    "/content/css/loading.css " +
                    path +
                    "/styles.a29d6e708f1279ce.css; base-uri 'self'; connect-src * data: blob: 'unsafe-inline';"
                );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        // pass the request along the filter chain
        chain.doFilter(request, servletResponse);
    }

    public String getBaseUrl(HttpServletRequest request) {
        return ServletUriComponentsBuilder.fromRequestUri(request).replacePath(null).build().toUriString();
    }
}
