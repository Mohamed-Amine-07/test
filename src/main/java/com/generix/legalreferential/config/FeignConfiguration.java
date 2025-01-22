package com.generix.legalreferential.config;

import com.generix.legalreferential.domain.feignClient.Config.CustomRetryer;
import feign.Logger;
import feign.Retryer;
import feign.httpclient.ApacheHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClientsConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import feign.RequestInterceptor;

@Configuration
@EnableFeignClients(basePackages = "com.generix.legalreferential")
@Import(FeignClientsConfiguration.class)
public class FeignConfiguration {

//@Value("${maxAttempts}")
private int maxAttempts = 3 ;

  //  @Value("${backoff}")
    private int backoff = 1000;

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
}
