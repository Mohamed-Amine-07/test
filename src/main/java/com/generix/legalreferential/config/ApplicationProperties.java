package com.generix.legalreferential.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Properties specific to Legal Referential.
 * <p>
 * Properties are configured in the {@code application.yml} file.
 * See {@link tech.jhipster.config.JHipsterProperties} for a good example.
 */
@ConfigurationProperties(prefix = "application")
public class ApplicationProperties {

    private final Liquibase liquibase = new Liquibase();

    @Value("${application.code}")
    private String code;

    @Value("${application.csp.url_auth_server}")
    private String urlAuthServer;

    @Value("${application.data.local_error_directory}")
    private String localErrorDirectory;

    @Value("${application.data.local_out_directory}")
    private String localOutDirectory;

    @Value("${application.data.sftp.host}")
    private String sftpHost;

    @Value("${application.data.sftp.port}")
    private int sftpPort;

    @Value("${application.data.sftp.username}")
    private String sftpUsername;

    @Value("${application.data.sftp.password}")
    private String sftpPassword;

    @Value("${application.data.sftp.remote_directory}")
    private String sftpRemoteDirectory;

    public Liquibase getLiquibase() {
        return liquibase;
    }

    // jhipster-needle-application-properties-property-getter

    public static class Liquibase {

        private Boolean asyncStart;

        public Boolean getAsyncStart() {
            return asyncStart;
        }

        public void setAsyncStart(Boolean asyncStart) {
            this.asyncStart = asyncStart;
        }
    }

    // Getters
    public String getCode() {
        return code;
    }

    public String getUrlAuthServer() {
        return urlAuthServer;
    }

    public String getLocalErrorDirectory() {
        return localErrorDirectory;
    }

    public String getLocalOutDirectory() {
        return localOutDirectory;
    }

    public String getSftpHost() {
        return sftpHost;
    }

    public int getSftpPort() {
        return sftpPort;
    }

    public String getSftpUsername() {
        return sftpUsername;
    }

    public String getSftpPassword() {
        return sftpPassword;
    }

    public String getSftpRemoteDirectory() {
        return sftpRemoteDirectory;
    }
}
