package com.generix.legalreferential.config;

import io.swagger.v3.oas.models.Paths;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import tech.jhipster.config.JHipsterConstants;
import tech.jhipster.config.JHipsterProperties;
import tech.jhipster.config.apidoc.customizer.JHipsterOpenApiCustomizer;

@Configuration
@Profile(JHipsterConstants.SPRING_PROFILE_API_DOCS)
public class OpenApiConfiguration {

    public static final String API_FIRST_PACKAGE = "com.generix.legalreferential.web.api";
    public static final String REST_PACKAGE = "com.generix.legalreferential.web.rest.flux14";

    @Bean
    @ConditionalOnMissingBean(name = "apiFirstGroupedOpenAPI")
    public GroupedOpenApi apiFirstGroupedOpenAPI(
        JHipsterOpenApiCustomizer jhipsterOpenApiCustomizer,
        JHipsterProperties jHipsterProperties
    ) {
        JHipsterProperties.ApiDocs properties = jHipsterProperties.getApiDocs();
        return GroupedOpenApi
            .builder()
            .group("openapi")
            .addOpenApiCustomiser(jhipsterOpenApiCustomizer)
            .packagesToScan(API_FIRST_PACKAGE)
            .pathsToMatch(properties.getDefaultIncludePattern())
            .build();
    }

    /* @Bean
    @ConditionalOnMissingBean(name = "apiFirstGroupedFlux14")
    public GroupedOpenApi apiFirstGroupedFlux14(
        JHipsterOpenApiCustomizer jhipsterOpenApiCustomizer,
        JHipsterProperties jHipsterProperties
    ) {
        JHipsterProperties.ApiDocs properties = jHipsterProperties.getApiDocs();
        return GroupedOpenApi
            .builder()
            .group("flux14")
            .addOpenApiCustomiser(openApi -> {
                // Reorder paths explicitly
                Paths paths = new Paths();
                paths.addPathItem("/flux14/v1/siren", openApi.getPaths().get("/flux14/v1/siren"));
                paths.addPathItem("/flux14/v1/siret", openApi.getPaths().get("/flux14/v1/siret"));
                paths.addPathItem("/flux14/v1/code-routage", openApi.getPaths().get("/flux14/v1/code-routage"));
                paths.addPathItem("/flux14/v1/plateforme", openApi.getPaths().get("/flux14/v1/plateforme"));
                openApi.setPaths(paths);
            })
            .addOpenApiCustomiser(jhipsterOpenApiCustomizer)
            .packagesToScan(REST_PACKAGE)
            .pathsToMatch("/flux14/**")
            .build();
    }*/

    @Bean
    @ConditionalOnMissingBean(name = "apiFirstGroupedFlux14")
    public GroupedOpenApi apiFirstGroupedFlux14(
        JHipsterOpenApiCustomizer jhipsterOpenApiCustomizer,
        JHipsterProperties jHipsterProperties
    ) {
        return GroupedOpenApi
            .builder()
            .group("flux14")
            .addOpenApiCustomiser(jhipsterOpenApiCustomizer)
            .packagesToScan(REST_PACKAGE)
            .build();
    }
}
