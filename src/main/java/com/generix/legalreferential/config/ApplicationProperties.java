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

        private String dir;
        private String local_error_directory;
        private String local_out_directory;
        private final Sftp sftp = new Sftp();

        public String getDir() {
            return dir;
        }

        public void setDir(String dir) {
            this.dir = dir;
        }

        public String getLocal_error_directory() {
            return local_error_directory;
        }

        public void setLocal_error_directory(String local_error_directory) {
            this.local_error_directory = local_error_directory;
        }

        public String getLocal_out_directory() {
            return local_out_directory;
        }

        public void setLocal_out_directory(String local_out_directory) {
            this.local_out_directory = local_out_directory;
        }

        public Sftp getSftp() {
            return sftp;
        }

        public static class Sftp {

            private String host;
            private int port;
            private String username;
            private String password;
            private String remote_directory;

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

            public String getRemote_directory() {
                return remote_directory;
            }

            public void setRemote_directory(String remote_directory) {
                this.remote_directory = remote_directory;
            }
        }
    }
}
