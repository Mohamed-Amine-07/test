package com.generix.legalreferential.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.Paths;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import java.util.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.GroupedOpenApi;
import org.springdoc.core.customizers.OpenApiCustomiser;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.config.JHipsterConstants;

/**
 * Configuration class for setting up OpenAPI documentation for the application.
 * This class defines groups for API documentation, customizes OpenAPI specifications,
 * and configures servers, paths, and tags.
 *
 * <p>This configuration is only active when the {@code api-docs} Spring profile is enabled.</p>
 */
@Configuration
@Profile(JHipsterConstants.SPRING_PROFILE_API_DOCS)
public class OpenApiConfiguration {

    private final Logger log = LoggerFactory.getLogger(OpenApiConfiguration.class);

    // Define OpenAPI groups
    public static final OpenApiGroup DEFAULT_GROUP = new OpenApiGroup(
        "springdocDefault",
        "B2B-GIS-Legal_Referential",
        "2.1.0-WORKING",
        "/ppf/annuaire-public/**",
        "/ppf/annuaire-public/v1",
        "Url d'accès au service d'annuaire",
        List.of("com.generix.legalreferential.web.rest.annuairepublic", "com.generix.legalreferential.web.rest.version")
    );

    public static final OpenApiGroup FLUX14_GROUP = new OpenApiGroup(
        "flux14",
        "B2B-GIS-Legal_Referential_PPF_Synchronization",
        "1.0.0-WORKING",
        "/ppf/service-synchro/**",
        "/ppf/service-synchro/v1",
        "Url d'accès au service de syncho de l'annuaire",
        List.of("com.generix.legalreferential.web.rest.servicesynchro", "com.generix.legalreferential.web.rest.version")
    );

    /**
     * Creates a {@link GroupedOpenApi} bean for the default API group.
     *
     * @param openApiCustomisers    List of {@link OpenApiCustomiser} beans to customize the OpenAPI specification.
     * @param operationCustomizers  List of {@link OperationCustomizer} beans to customize API operations.
     * @return A configured {@link GroupedOpenApi} instance for the default group.
     */
    @Bean(name = "openAPIDefaultGroupedOpenAPI")
    public GroupedOpenApi openAPIDefaultGroupedOpenAPI(
        List<OpenApiCustomiser> openApiCustomisers,
        List<OperationCustomizer> operationCustomizers
    ) {
        return createGroupedOpenApi(DEFAULT_GROUP);
    }

    /**
     * Creates a {@link GroupedOpenApi} bean for the FLUX14 API group.
     *
     * @return A configured {@link GroupedOpenApi} instance for the FLUX14 group.
     */
    @Bean
    @ConditionalOnMissingBean(name = "Flux14GroupedOpenAPI")
    public GroupedOpenApi apiFirstGroupedFlux14() {
        return createGroupedOpenApi(FLUX14_GROUP);
    }

    /**
     * Helper method to create a {@link GroupedOpenApi} instance for a given {@link OpenApiGroup}.
     *
     * @param group The {@link OpenApiGroup} containing configuration details for the group.
     * @return A configured {@link GroupedOpenApi} instance.
     */
    private GroupedOpenApi createGroupedOpenApi(OpenApiGroup group) {
        return GroupedOpenApi
            .builder()
            .group(group.getName())
            .addOpenApiCustomiser(sortTagsAndOperations())
            .addOpenApiCustomiser(this::stripBasePathFromPaths)
            .pathsToMatch(group.getUrlPattern())
            .packagesToScan(group.getPackagesToScan().toArray(new String[0]))
            .addOpenApiCustomiser(setGroupInfos(group))
            .addOpenApiCustomiser(setGroupServer(group))
            .build();
    }

    /**
     * Customizes the OpenAPI specification to include server information for a given group.
     *
     * @param group The {@link OpenApiGroup} containing server details.
     * @return An {@link OpenApiCustomiser} that sets the server URL and description.
     */
    private OpenApiCustomiser setGroupServer(OpenApiGroup group) {
        return openApi -> {
            String serverUrl = getServerBaseUrl() + group.getUrl();
            openApi.setServers(List.of(new Server().url(serverUrl).description(group.getDescription())));
        };
    }

    /**
     * Customizes the OpenAPI specification to include group-specific information (title and version).
     *
     * @param group The {@link OpenApiGroup} containing info details.
     * @return An {@link OpenApiCustomiser} that sets the title and version.
     */
    private OpenApiCustomiser setGroupInfos(OpenApiGroup group) {
        return openApi -> openApi.info(new Info().title(group.getTitle()).version(group.getVersion()));
    }

    /**
     * Retrieves the base URL of the server dynamically based on the current HTTP request.
     *
     * @return The base URL of the server, or "." if no request is available.
     */
    private String getServerBaseUrl() {
        return getCurrentHttpRequest()
            .map(request -> ServletUriComponentsBuilder.fromRequestUri(request).replacePath(null).build().toUriString())
            .orElse(".");
    }

    /**
     * Retrieves the current HTTP request from the request context.
     *
     * @return An {@link Optional} containing the current {@link HttpServletRequest}, or empty if no request is available.
     */
    private Optional<HttpServletRequest> getCurrentHttpRequest() {
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes != null) {
                return Optional.of(attributes.getRequest());
            }
        } catch (IllegalStateException e) {
            log.error("No HTTP request available: " + e.getMessage());
        }
        return Optional.empty();
    }

    /**
     * Strips the base path from API paths in the OpenAPI specification.
     *
     * @param openApi The {@link OpenAPI} instance to customize.
     */
    private void stripBasePathFromPaths(OpenAPI openApi) {
        List<String> basePaths = List.of(DEFAULT_GROUP.getUrl(), FLUX14_GROUP.getUrl());

        Paths paths = openApi.getPaths();
        Map<String, PathItem> updatedPaths = new HashMap<>();

        paths.forEach((path, pathItem) -> {
            String updatedPath = basePaths
                .stream()
                .filter(path::startsWith)
                .findFirst()
                .map(basePath -> path.replaceFirst(basePath, ""))
                .orElse(path);

            updatedPaths.put(updatedPath, pathItem);
        });

        openApi.setPaths(new Paths());
        updatedPaths.forEach(openApi.getPaths()::addPathItem);
    }

    /**
     * Customizes the OpenAPI specification to sort tags and operations.
     *
     * @return An {@link OpenApiCustomiser} that sorts tags and operations.
     */
    private OpenApiCustomiser sortTagsAndOperations() {
        return openApi -> {
            if (openApi.getTags() != null) {
                openApi.setTags(openApi.getTags().stream().sorted(Comparator.comparingInt(this::getTagOrder)).collect(Collectors.toList()));
            }
            if (openApi.getPaths() != null) {
                Map<String, PathItem> sortedPaths = openApi
                    .getPaths()
                    .entrySet()
                    .stream()
                    .sorted(Comparator.comparing(e -> e.getValue().readOperations().get(0).getOperationId()))
                    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));

                openApi.setPaths(new Paths());
                sortedPaths.forEach(openApi.getPaths()::addPathItem);
            }
        };
    }

    /**
     * Retrieves the order of a tag from its extensions.
     *
     * @param tag The {@link io.swagger.v3.oas.models.tags.Tag} to inspect.
     * @return The order of the tag, or {@link Integer#MAX_VALUE} if no order is specified.
     */
    private int getTagOrder(io.swagger.v3.oas.models.tags.Tag tag) throws NumberFormatException {
        Map<String, Object> extensions = tag.getExtensions();
        if (extensions != null && extensions.containsKey(Constants.OPENAPI_ORDER_EXTENTION)) {
            Map<String, Object> orderProperties = (Map<String, Object>) extensions.get(Constants.OPENAPI_ORDER_EXTENTION);
            try {
                return Integer.parseInt(orderProperties.get(Constants.OPENAPI_ORDER_PROPERTY).toString());
            } catch (Exception e) {
                return Integer.MAX_VALUE;
            }
        }
        return Integer.MAX_VALUE;
    }
}
