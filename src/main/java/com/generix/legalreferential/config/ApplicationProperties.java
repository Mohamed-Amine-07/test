package com.generix.legalreferential.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Properties specific to Legal Referential.
 * <p>
 * Properties are configured in the {@code application.yml} file. See
 * {@link tech.jhipster.config.JHipsterProperties} for a good example.
 */
@ConfigurationProperties(prefix = "application", ignoreUnknownFields = false)
public class ApplicationProperties {

    private final Csp csp = new Csp();

    public Csp getCsp() {
        return this.csp;
    }

    public static class Csp {

        private String url_auth_server;

        public String getUrl_auth_server() {
            return this.url_auth_server;
        }

        public void setUrl_auth_server(String url_auth_server) {
            this.url_auth_server = url_auth_server;
        }
    }
}
