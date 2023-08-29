package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.TokenResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

@Component
public class RestTemplateTokenRequester {

    @Value("${spring.security.oauth2.client.provider.oidc.issuer-uri}")
    private String issuer;

    @Value("${spring.security.oauth2.client.registration.oidc.client-secret}")
    private String client_secret;

    @Value("${spring.security.oauth2.client.registration.oidc.client-id}")
    private String clientID;

    @Value("${spring.security.oauth2.client.login-user-admin}")
    private String adminLogin;

    @Value("${spring.security.oauth2.client.password-user-admin}")
    private String adminPassword;

    public TokenResponse requestAccessToken() {
        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("client_id", clientID);
        map.add("username", adminLogin);
        map.add("password", adminPassword);
        map.add("client_secret", client_secret);
        map.add("grant_type", "password");

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(map, headers);

        ResponseEntity<TokenResponse> response = restTemplate.exchange(
            issuer + "/protocol/openid-connect/token",
            HttpMethod.POST,
            entity,
            TokenResponse.class
        );

        return response.getBody();
    }
}
