package com.generix.legalreferential.config;

import com.generix.legalreferential.service.KeycloakRestTemplate;
import com.generix.legalreferential.service.RestTemplateTokenRequester;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;

@TestConfiguration
@Import(RestTemplateConfiguration.class)
public class TestRestTemplateConfiguration {

    @MockBean
    private RestTemplateTokenRequester restTemplateTokenRequesterMock;

    @MockBean
    private KeycloakRestTemplate keycloakRestTemplateMock;
}
