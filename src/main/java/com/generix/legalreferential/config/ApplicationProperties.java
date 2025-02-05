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
    private final Data data = new Data(); // Ajout de la configuration 'data'
    private String code;

    public Csp getCsp() {
        return this.csp;
    }

    public Data getData() {
        return this.data;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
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

    // Nouvelle classe pour les propriétés 'application.data'
    public static class Data {

        private String localErrorDirectory;
        private String localOutDirectory;
        private final Sftp sftp = new Sftp();

        public String getLocalErrorDirectory() {
            return localErrorDirectory;
        }

        public void setLocalErrorDirectory(String localErrorDirectory) {
            this.localErrorDirectory = localErrorDirectory;
        }

        public String getLocalOutDirectory() {
            return localOutDirectory;
        }

        public void setLocalOutDirectory(String localOutDirectory) {
            this.localOutDirectory = localOutDirectory;
        }

        public Sftp getSftp() {
            return sftp;
        }

        public static class Sftp {

            private String host;
            private int port;
            private String username;
            private String password;
            private String remoteDirectory;

            public String getHost() {
                return host;
            }

            public void setHost(String host) {
                this.host = host;
            }

            public int getPort() {
                return port;
            }

            public void setPort(int port) {
                this.port = port;
            }

            public String getUsername() {
                return username;
            }

            public void setUsername(String username) {
                this.username = username;
            }

            public String getPassword() {
                return password;
            }

            public void setPassword(String password) {
                this.password = password;
            }

            public String getRemoteDirectory() {
                return remoteDirectory;
            }

            public void setRemoteDirectory(String remoteDirectory) {
                this.remoteDirectory = remoteDirectory;
            }
        }
    }
}
