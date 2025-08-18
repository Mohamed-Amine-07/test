package com.generix.legalreferential.client;

import feign.*;
import feign.httpclient.ApacheHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.openfeign.*;
import org.springframework.context.annotation.*;

@Configuration
@EnableFeignClients(basePackages = "com.generix.legalreferential")
@Import(FeignClientsConfiguration.class)
public class FeignConfiguration {

    @Value("${application.feign.maxAttempts}")
    private int maxAttempts;

    @Value("${application.feign.backoff}")
    private int backoff;

    private final PisteTokenRequester pisteTokenRequester;

    public FeignConfiguration(PisteTokenRequester pisteTokenRequester) {
        this.pisteTokenRequester = pisteTokenRequester;
    }

    @Bean
    feign.Logger.Level feignLoggerLevel() {
        return Logger.Level.BASIC;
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
}
