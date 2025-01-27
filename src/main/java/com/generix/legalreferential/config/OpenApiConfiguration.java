package com.generix.legalreferential.config;

import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.Paths;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springdoc.core.GroupedOpenApi;
import org.springdoc.core.customizers.OpenApiCustomiser;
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
            .addOpenApiCustomiser(sortOperationsByOperationId()) // Add custom sorter
            .packagesToScan(REST_PACKAGE)
            .build();
    }

    private OpenApiCustomiser sortOperationsByOperationId() {
        return openApi -> {
            if (openApi.getPaths() != null) {
                // Sort paths by operationId
                Map<String, PathItem> sortedPaths = new LinkedHashMap<>();
                openApi
                    .getPaths()
                    .entrySet()
                    .stream()
                    .sorted((e1, e2) -> {
                        Operation op1 = e1.getValue().readOperations().get(0);
                        Operation op2 = e2.getValue().readOperations().get(0);
                        return op1.getOperationId().compareTo(op2.getOperationId());
                    })
                    .forEachOrdered(entry -> sortedPaths.put(entry.getKey(), entry.getValue()));

                // Replace paths with the sorted version
                openApi.setPaths(new Paths());
                sortedPaths.forEach(openApi.getPaths()::addPathItem);
            }
        };
    }
}
