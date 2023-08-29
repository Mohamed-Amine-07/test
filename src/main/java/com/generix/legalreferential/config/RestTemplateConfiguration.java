package com.generix.legalreferential.config;

import com.generix.legalreferential.service.KeycloakRestTemplate;
import com.generix.legalreferential.service.RestTemplateTokenRequester;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;

@Configuration
public class RestTemplateConfiguration {

    private final RestTemplateTokenRequester restTemplateTokenRequester;

    public RestTemplateConfiguration(RestTemplateTokenRequester restTemplateTokenRequester) {
        this.restTemplateTokenRequester = restTemplateTokenRequester;
    }

    @Bean
    KeycloakRestTemplate rest(final OAuth2AuthorizedClientManager authorizedClientServiceAndManager) {
        return new KeycloakRestTemplate(restTemplateTokenRequester);
    }
}
