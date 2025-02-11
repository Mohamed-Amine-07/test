package com.generix.legalreferential.config;

import static org.springdoc.core.Constants.DEFAULT_GROUP_NAME;

import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.Paths;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springdoc.core.GroupedOpenApi;
import org.springdoc.core.customizers.OpenApiCustomiser;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import tech.jhipster.config.JHipsterConstants;

@Configuration
@Profile(JHipsterConstants.SPRING_PROFILE_API_DOCS)
public class OpenApiConfiguration {

    // GROUP NAMES
    public static final String FLUX14_GROUP_NAME = "flux14";

    // REST PACKAGES
    public static final String DEFAULT_REST_PACKAGE = "com.generix.legalreferential.web.rest";
    public static final String FLUX14_REST_PACKAGE = "com.generix.legalreferential.web.rest.flux14";
    public static final String FLUX13_REST_PACKAGE = "com.generix.legalreferential.web.rest.flux13";

    // REST PATHS
    public static final String DEFAULT_REST_PATH = "/api/**";
    public static final String V1_REST_PATH = "/v1/**";

    @Bean(name = "openAPIDefaultGroupedOpenAPI")
    public GroupedOpenApi openAPIDefaultGroupedOpenAPI(
        List<OpenApiCustomiser> openApiCustomisers,
        List<OperationCustomizer> operationCustomizers
    ) {
        return GroupedOpenApi
            .builder()
            .group(DEFAULT_GROUP_NAME)
            .addOpenApiCustomiser(sortTagsAndOperations())
            .packagesToScan(DEFAULT_REST_PACKAGE, FLUX13_REST_PACKAGE)
            .packagesToExclude(FLUX14_REST_PACKAGE)
            .pathsToMatch(DEFAULT_REST_PATH, V1_REST_PATH)
            .build();
    }

    @Bean
    @ConditionalOnMissingBean(name = "Flux14GroupedOpenAPI")
    public GroupedOpenApi apiFirstGroupedFlux14() {
        return GroupedOpenApi
            .builder()
            .group(FLUX14_GROUP_NAME)
            .addOpenApiCustomiser(sortTagsAndOperations()) // Add custom sorter
            .packagesToScan(FLUX14_REST_PACKAGE)
            .pathsToMatch(V1_REST_PATH)
            .build();
    }

    private OpenApiCustomiser sortTagsAndOperations() {
        return openApi -> {
            if (openApi.getTags() != null) {
                // Sort paths by operationId
                openApi.setTags(
                    openApi
                        .getTags()
                        .stream()
                        .sorted(
                            Comparator.comparingInt(tag -> {
                                Map<String, Object> extensions = tag.getExtensions();
                                if (extensions != null && extensions.containsKey(Constants.OPENAPI_ORDER_EXTENTION)) {
                                    Map<String, Object> orderProperties = (Map<String, Object>) extensions.get(
                                        Constants.OPENAPI_ORDER_EXTENTION
                                    );
                                    return Integer.parseInt(orderProperties.get(Constants.OPENAPI_ORDER_PROPERTY).toString());
                                }
                                return Integer.MAX_VALUE; // Default order for tags without x-order
                            })
                        )
                        .collect(Collectors.toList())
                );
            }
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
