package com.generix.legalreferential.service.impl;

import static java.lang.String.format;

import com.generix.legalreferential.client.PisteTokenRequester;
import com.generix.legalreferential.client.TokenResponse;
import java.util.Calendar;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

@Service
public class PisteTokenRequesterImpl implements PisteTokenRequester {

    @Value("${application.piste.base-url}")
    private String pisteBaseUrl;

    @Value("${application.piste.client-id}")
    private String clientId;

    @Value("${application.piste.scope}")
    private String scope;

    @Value("${application.piste.client-secret}")
    private String clientSecret;

    private static final String ACCESS_TOKEN_ENDPOINT = "%s/protocol/openid-connect/token";

    private TokenResponse accessTokenCache = null;

    private TokenResponse requestNewAccessToken() {
        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("client_id", clientId);
        map.add("client_secret", clientSecret);
        map.add("scope", scope);
        map.add("grant_type", "client_credentials");

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(map, headers);
        ResponseEntity<TokenResponse> response = restTemplate.exchange(
            format(ACCESS_TOKEN_ENDPOINT, pisteBaseUrl),
            HttpMethod.POST,
            entity,
            TokenResponse.class
        );

        return response.getBody();
    }

    public TokenResponse getPisteToken() {
        TokenResponse token;

        if (accessTokenCache == null) {
            token = requestNewAccessToken();
            accessTokenCache = token;
        } else {
            TokenResponse tokenTmp = accessTokenCache;

            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.SECOND, -tokenTmp.getExpiresIn() + 60);

            if (calendar.getTime().before(tokenTmp.getTokenTime())) {
                //token is valid
                token = tokenTmp;
            } else {
                token = requestNewAccessToken();
                accessTokenCache = token;
            }
        }
        return token;
    }
}
