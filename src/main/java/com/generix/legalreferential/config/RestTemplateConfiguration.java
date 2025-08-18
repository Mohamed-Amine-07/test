package com.generix.legalreferential.config;

import com.generix.legalreferential.service.version.*;
import org.springframework.context.annotation.*;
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
