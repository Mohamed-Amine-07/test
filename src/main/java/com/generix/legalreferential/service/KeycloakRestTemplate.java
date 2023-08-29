package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.TokenResponse;
import java.util.Collections;
import org.springframework.http.HttpHeaders;
import org.springframework.web.client.RestTemplate;

public class KeycloakRestTemplate extends RestTemplate {

    public static final String AUTHORIZATION = "Authorization";
    public static final String BEARER = "Bearer ";

    public KeycloakRestTemplate(RestTemplateTokenRequester restTemplateTokenRequester) {
        this.getInterceptors()
            .add((request, body, execution) -> {
                TokenResponse token = restTemplateTokenRequester.requestAccessToken();
                request.getHeaders().put(AUTHORIZATION, Collections.singletonList(BEARER.concat(token.getAccessToken())));
                request.getHeaders().put(HttpHeaders.ACCEPT, Collections.singletonList("application/json"));
                request.getHeaders().put(HttpHeaders.CONTENT_TYPE, Collections.singletonList("application/json"));
                return execution.execute(request, body);
            });
    }
}
