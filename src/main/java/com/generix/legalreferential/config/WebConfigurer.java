package com.generix.legalreferential.config;

import jakarta.servlet.ServletContext;
import java.util.Arrays;
import org.slf4j.*;
import org.springframework.boot.web.servlet.ServletContextInitializer;
import org.springframework.context.annotation.*;
import org.springframework.core.env.Environment;
import org.springframework.util.CollectionUtils;
import org.springframework.web.cors.*;
import org.springframework.web.filter.CorsFilter;
import tech.jhipster.config.JHipsterProperties;

/**
 * Configuration of web application with Servlet 3.0 APIs.
 */
@Configuration
public class WebConfigurer implements ServletContextInitializer {

    private static final Logger LOG = LoggerFactory.getLogger(WebConfigurer.class);

    private final Environment env;

    private final JHipsterProperties jHipsterProperties;

    public WebConfigurer(Environment env, JHipsterProperties jHipsterProperties) {
        this.env = env;
        this.jHipsterProperties = jHipsterProperties;
    }

    @Override
    public void onStartup(ServletContext servletContext) {
        if (env.getActiveProfiles().length != 0) {
            LOG.info("Web application configuration, using profiles: {}", (Object[]) env.getActiveProfiles());
        }

        LOG.info("Web application fully configured");
    }

    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = jHipsterProperties.getCors();
        if (!CollectionUtils.isEmpty(config.getAllowedOrigins()) || !CollectionUtils.isEmpty(config.getAllowedOriginPatterns())) {
            LOG.debug("Registering CORS filter");
            config.setAllowCredentials(true);
            config.setExposedHeaders(Arrays.asList(
                "X-Total-Count", "Link", "Content-Disposition", "Content-Language", "Request-Id"
            ));
            source.registerCorsConfiguration("/public/api/**", config);
            source.registerCorsConfiguration("/api/**", config);
            source.registerCorsConfiguration("/management/**", config);
            source.registerCorsConfiguration("/swagger-ui/**", config);

            /**
             * this conf needed for bug in springdoc-api for disable cors filter
             */
            CorsConfiguration configuration = new CorsConfiguration();
            //configuration.setAllowedOrigins(Arrays.asList("*")); // Add your front-end URL
            configuration.setAllowedOriginPatterns(Arrays.asList("http://*", "https://*")); // Add your front-end URL
            configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
            configuration.setAllowedHeaders(
                Arrays.asList(
                    "Authorization",
                    "Content-Type",
                    "X-Requested-With",
                    "accept",
                    "Origin",
                    "Access-Control-Request-Method",
                    "Access-Control-Request-Headers",
                    "Access-control-allow-origin",
                    "tenant",
                    "request-id",
                    "siren-demandeur"
                )
            );
            configuration.setExposedHeaders(Arrays.asList(
                "X-Total-Count", "Link", "Content-Disposition", "Content-Language", "Request-Id",
                "Access-Control-Allow-Origin", "Access-Control-Allow-Credentials"
            ));
            configuration.setAllowCredentials(true);
            configuration.setMaxAge(3600L);
            source.registerCorsConfiguration("/v3/api-docs/**", configuration);
            source.registerCorsConfiguration("/ppf/**", configuration);
        }
        return new CorsFilter(source);
    }
}
