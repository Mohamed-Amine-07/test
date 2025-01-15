package com.generix.legalreferential.config;

import com.generix.legalreferential.domain.feignClient.Config.CustomRetryer;
import com.generix.legalreferential.security.RealmConfig;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.service.RestTemplateTokenRequester;
import com.generix.legalreferential.service.dto.TokenResponse;
import feign.Logger;
import feign.Retryer;
import feign.httpclient.ApacheHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClientsConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import feign.RequestInterceptor;
import feign.RequestTemplate;

@Configuration
@EnableFeignClients(basePackages = "com.generix.legalreferential")
@Import(FeignClientsConfiguration.class)
public class FeignConfiguration {
    private final RestTemplateTokenRequester tokenRequester;
    private String cachedAccessToken;
    private long tokenExpiryTime = 0;

    public FeignConfiguration(RestTemplateTokenRequester tokenRequester) {
        this.tokenRequester = tokenRequester;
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
            if (cachedAccessToken == null || System.currentTimeMillis() >= tokenExpiryTime) {
                RealmConfig realmConfig = SecurityUtils.getRealmFromConnectedUser();
                TokenResponse tokenResponse = tokenRequester.requestAccessToken(realmConfig);
                if (tokenResponse != null && tokenResponse.getAccessToken() != null) {
                    cachedAccessToken = tokenResponse.getAccessToken();
                    tokenExpiryTime = System.currentTimeMillis() + tokenResponse.getExpiresIn() * 1000;
                }
            }
            if (cachedAccessToken != null) {
                requestTemplate.header("Authorization", "Bearer " + cachedAccessToken);
            }
        };
    }

    @Bean
    public Retryer retryer() {
        return new CustomRetryer(3, 1000);
    }
}
