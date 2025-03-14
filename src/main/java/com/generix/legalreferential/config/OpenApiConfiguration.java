package com.generix.legalreferential.config;

import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.Paths;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springdoc.core.GroupedOpenApi;
import org.springdoc.core.customizers.OpenApiCustomiser;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.config.JHipsterConstants;

@Configuration
@Profile(JHipsterConstants.SPRING_PROFILE_API_DOCS)
public class OpenApiConfiguration {

    // GROUP NAMES
    public static final String DEFAULT_GROUP_NAME = "springdocDefault";
    public static final String FLUX14_GROUP_NAME = "flux14";

    // GROUP INFOS

    public static final Map<String, Map<String, String>> GROUP_INFO = new HashMap<>() {
        {
            put(
                DEFAULT_GROUP_NAME,
                new HashMap<>() {
                    {
                        put("title", "B2B-GIS-Legal_Referential");
                        put("version", "2.1.0-WORKING");
                    }
                }
            );
            put(
                FLUX14_GROUP_NAME,
                new HashMap<>() {
                    {
                        put("title", "B2B-GIS-Legal_Referential_PPF_Synchronization");
                        put("version", "1.0.0-WORKING");
                    }
                }
            );
        }
    };

    // REST PACKAGES
    private static final String DEFAULT_REST_PACKAGE = "com.generix.legalreferential.web.rest";
    private static final String FLUX14_REST_PACKAGE = "com.generix.legalreferential.web.rest.flux14";
    private static final String FLUX13_REST_PACKAGE = "com.generix.legalreferential.web.rest.flux13";
    private static final String VERSION_REST_PACKAGE = "com.generix.legalreferential.web.rest.version";

    // REST PATHS
    private static final String ANNUAIRE_PUBLIC_PATH = "/ppf/annuaire-public/**";
    private static final String SERVICE_SYNCHRO_PATH = "/ppf/service-sunchro/**";

    @Bean(name = "openAPIDefaultGroupedOpenAPI")
    public GroupedOpenApi openAPIDefaultGroupedOpenAPI(
        List<OpenApiCustomiser> openApiCustomisers,
        List<OperationCustomizer> operationCustomizers
    ) {
        return GroupedOpenApi
            .builder()
            .group(DEFAULT_GROUP_NAME)
            .addOpenApiCustomiser(sortTagsAndOperations())
            .pathsToMatch(ANNUAIRE_PUBLIC_PATH)
            .addOpenApiCustomiser(openApi ->
                openApi.info(
                    new Info()
                        .title(GROUP_INFO.get(DEFAULT_GROUP_NAME).get("title"))
                        .version(GROUP_INFO.get(DEFAULT_GROUP_NAME).get("version"))
                )
            )
            .addOpenApiCustomiser(openApi -> {
                String serverUrl = getServerBaseUrl() + "/ppf/annuaire-public/v1";
                openApi.setServers(Arrays.asList(new Server().url(serverUrl).description("Url d'accès au service d'annuaire")));
            })
            .build();
    }

    private String getServerBaseUrl() {
        Optional<HttpServletRequest> requestOptional = getCurrentHttpRequest();

        if (requestOptional.isPresent()) {
            HttpServletRequest request = requestOptional.get();
            return ServletUriComponentsBuilder.fromRequestUri(request).replacePath(null).build().toUriString();
        } else {
            return ".";
        }
    }

    private Optional<HttpServletRequest> getCurrentHttpRequest() {
        try {
            // Use RequestContextHolder to get the current HTTP request
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes != null) {
                return Optional.of(attributes.getRequest());
            }
        } catch (IllegalStateException e) {
            // Handle case where no request is bound to the current thread
            System.err.println("No HTTP request available: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Bean
    @ConditionalOnMissingBean(name = "Flux14GroupedOpenAPI")
    public GroupedOpenApi apiFirstGroupedFlux14() {
        return GroupedOpenApi
            .builder()
            .group(FLUX14_GROUP_NAME)
            .addOpenApiCustomiser(sortTagsAndOperations()) // Add custom sorter
            .packagesToScan(FLUX14_REST_PACKAGE, VERSION_REST_PACKAGE)
            .pathsToMatch(SERVICE_SYNCHRO_PATH)
            .addOpenApiCustomiser(openApi ->
                openApi.info(
                    new Info()
                        .title(GROUP_INFO.get(FLUX14_GROUP_NAME).get("title"))
                        .version(GROUP_INFO.get(FLUX14_GROUP_NAME).get("version"))
                )
            )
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
