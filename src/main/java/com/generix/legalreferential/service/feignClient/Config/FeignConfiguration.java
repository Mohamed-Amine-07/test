package com.generix.legalreferential.service.feignClient.Config;

import feign.Logger;
import feign.RequestInterceptor;
import feign.Retryer;
import feign.httpclient.ApacheHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClientsConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@EnableFeignClients(basePackages = "com.generix.legalreferential")
@Import(FeignClientsConfiguration.class)
public class FeignConfiguration {

    @Value("${application.feign.maxAttempts}")
    private int maxAttempts;

    @Value("${application.feign.backoff}")
    private int backoff;

    @Value("${server.address:localhost}")
    private String serverHost;

    @Value("${server.port}")
    private int serverPort;

    @Value("${management.endpoints.web.base-path}")
    private String basePath;

    @Value("${server.ssl.enabled:false}")
    private boolean isSslEnabled;

    private final PisteTokenRequester pisteTokenRequester;

    public FeignConfiguration(PisteTokenRequester pisteTokenRequester) {
        this.pisteTokenRequester = pisteTokenRequester;
    }

    @Bean
    feign.Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL;
    }

    @Bean
    public ApacheHttpClient feignHttpClient() {
        return new ApacheHttpClient(HttpClients.createDefault());
    }

    @Bean
    public RequestInterceptor requestInterceptor() {
        return requestTemplate -> {
            requestTemplate.header("Authorization", "Bearer " + pisteTokenRequester.getPisteToken().getAccessToken());
        };
    }

    @Bean
    public Retryer retryer() {
        return new CustomRetryer(maxAttempts, backoff);
    }

    @Bean
    public String managementUrl() {
        String protocol = isSslEnabled ? "https" : "http";
        return String.format("%s://%s:%d/%s", protocol, serverHost, serverPort, basePath);
    }
}
