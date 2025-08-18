package com.generix.legalreferential.service.version;

import com.generix.legalreferential.client.TokenResponse;
import com.generix.legalreferential.security.RealmConfig;
import org.slf4j.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.util.*;
import org.springframework.web.client.RestTemplate;

@Component
public class RestTemplateTokenRequester {

    private static final Logger log = LoggerFactory.getLogger(RestTemplateTokenRequester.class);

    @Value("${spring.security.oauth2.client.login-user-admin}")
    private String adminLogin;

    @Value("${spring.security.oauth2.client.password-user-admin}")
    private String adminPassword;

    public TokenResponse requestAccessToken(RealmConfig realmConfig) {
        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("client_id", realmConfig.getClientid());
        map.add("username", adminLogin);
        map.add("password", adminPassword);
        map.add("grant_type", "password");

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(map, headers);
        try {
            ResponseEntity<TokenResponse> response = restTemplate.exchange(
                realmConfig.getUrl() + "/protocol/openid-connect/token",
                HttpMethod.POST,
                entity,
                TokenResponse.class
            );

            return response.getBody();
        } catch (Exception e) {
            log.error("could not request access token for user legalref_root", e);
            throw new RuntimeException(e);
        }
    }

    public TokenResponse requestNewAccessToken(RealmConfig realmConfig, String refreshToken) {
        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("client_id", realmConfig.getClientid());
        map.add("grant_type", "refresh_token");
        map.add("refresh_token", refreshToken);

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(map, headers);

        ResponseEntity<TokenResponse> response = restTemplate.exchange(
            realmConfig.getUrl() + "/protocol/openid-connect/token",
            HttpMethod.POST,
            entity,
            TokenResponse.class
        );

        return response.getBody();
    }
}
