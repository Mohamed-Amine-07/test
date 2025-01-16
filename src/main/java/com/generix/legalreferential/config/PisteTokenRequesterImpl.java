package com.generix.legalreferential.config;

import com.generix.legalreferential.service.dto.TokenResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import java.util.Calendar;
import static java.lang.String.format;

@Service
public class PisteTokenRequesterImpl implements PisteTokenRequester {

    //@Value("${piste.base-url}")
    private String pisteBaseUrl = "https://auth.staging.apps.generix.biz/auth/realms/legalreferential2";

  //  @Value("${piste.client-id}")
    private String clientId = "piste-test";
   // @Value("${piste.scope}")
    private String scope = "openid";

   // @Value("${piste.client-secret}")
    private String clientSecret ="v7g1xx9edxP6iocqVVyscYLazVD1OhmI";

    private final static String ACCESS_TOKEN_ENDPOINT = "%s/protocol/openid-connect/token";

    private  TokenResponse accessTokenCache = null;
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


        if (accessTokenCache==null) {
            token = requestNewAccessToken();
            accessTokenCache =  token;
        } else {
            TokenResponse tokenTmp = accessTokenCache;

            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.SECOND, -tokenTmp.getExpiresIn() + 60);

            if (calendar.getTime().before(tokenTmp.getTokenTime())) {
                //token is valid
                token = tokenTmp;
            } else {
                calendar = Calendar.getInstance();
                calendar.add(Calendar.SECOND, -tokenTmp.getRefreshExpiresIn() + 60);
                if (calendar.getTime().before(tokenTmp.getTokenTime())) {
                    //refresh token is valid request new one
                    token = requestNewAccessToken();
                    accessTokenCache= token;
                } else {
                    //refresh token is not valid request new token
                    token = requestNewAccessToken();
                    accessTokenCache= token;
                }
            }
        }

        return token;





    }
}
