package com.generix.legalreferential.config;

import com.generix.legalreferential.shared.*;
import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.stream.Collectors;
import org.slf4j.*;
import org.springdoc.core.customizers.*;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.*;
import org.springframework.web.context.request.*;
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

    /**
     * Creates a {@link GroupedOpenApi} bean for the default API group.
     *
     * @param openApiCustomizers    List of {@link openApiCustomizers} beans to customize the OpenAPI specification.
     * @param operationCustomizers  List of {@link OperationCustomizer} beans to customize API operations.
     * @return A configured {@link GroupedOpenApi} instance for the default group.
     */
    @Bean(name = "openAPIDefaultGroupedOpenAPI")
    public GroupedOpenApi openAPIDefaultGroupedOpenAPI(
        List<OpenApiCustomizer> openApiCustomizers,
        List<OperationCustomizer> operationCustomizers
    ) {
        return createGroupedOpenApi(Constants.DEFAULT_GROUP);
    }

    /**
     * Creates a {@link GroupedOpenApi} bean for the FLUX14 API group.
     *
     * @return A configured {@link GroupedOpenApi} instance for the FLUX14 group.
     */
    @Bean
    @ConditionalOnMissingBean(name = "Flux14GroupedOpenAPI")
    public GroupedOpenApi apiFirstGroupedFlux14() {
        return createGroupedOpenApi(Constants.FLUX14_GROUP);
    }

    @Bean
    @ConditionalOnMissingBean(name = "AnnuaireV2GroupedOpenAPI")
    public GroupedOpenApi apiFirstGroupedAnnuaireV2() {
        return createGroupedOpenApi(Constants.ANNUAIRE_V2_GROUP);
    }

    /**
     * Creates a {@link GroupedOpenApi} bean for the FLUX14V2 API group.
     *
     * @return A configured {@link GroupedOpenApi} instance for the FLUX14V2 group.
     */
    @Bean
    @ConditionalOnMissingBean(name = "Flux14v2GroupedOpenAPI")
    public GroupedOpenApi apiFirstGroupedFlux14v2(Flux14v2OpenApiCustomizer flux14v2Customizer) {
        return GroupedOpenApi.builder()
            .group(Constants.FLUX14V2_GROUP.getName())
            .pathsToMatch(Constants.FLUX14V2_GROUP.getUrlPattern())
            .packagesToScan(Constants.FLUX14V2_GROUP.getPackagesToScan().toArray(new String[0]))
            .addOpenApiCustomizer(sortTagsAndOperations())
            .addOpenApiCustomizer(this::stripBasePathFromPaths)
            .addOpenApiCustomizer(setGroupInfos(Constants.FLUX14V2_GROUP))
            .addOpenApiCustomizer(setGroupServer(Constants.FLUX14V2_GROUP))
            .addOpenApiCustomizer(flux14v2Customizer)
            .build();
    }

    /**
     * Helper method to create a {@link GroupedOpenApi} instance for a given {@link OpenApiGroup}.
     *
     * @param group The {@link OpenApiGroup} containing configuration details for the group.
     * @return A configured {@link GroupedOpenApi} instance.
     */
    private GroupedOpenApi createGroupedOpenApi(OpenApiGroup group) {
        return GroupedOpenApi.builder()
            .group(group.getName())
            .pathsToMatch(group.getUrlPattern())
            .packagesToScan(group.getPackagesToScan().toArray(new String[0]))
            .addOpenApiCustomizer(sortTagsAndOperations())
            .addOpenApiCustomizer(this::stripBasePathFromPaths)
            .addOpenApiCustomizer(setGroupInfos(group))
            .addOpenApiCustomizer(setGroupServer(group))
            .build();
    }



    /**
     * Customizes the OpenAPI specification to include server information for a given group.
     *
     * @param group The {@link OpenApiGroup} containing server details.
     * @return An {@link OpenApiCustomizer} that sets the server URL and description.
     */
    private OpenApiCustomizer setGroupServer(OpenApiGroup group) {
        return openApi -> {
            String serverUrl = getServerBaseUrl() + group.getUrl();
            openApi.setServers(List.of(new Server().url(serverUrl).description(group.getDescription())));
        };
    }

    /**
     * Customizes the OpenAPI specification to include group-specific information (title and version).
     *
     * @param group The {@link OpenApiGroup} containing info details.
     * @return An {@link OpenApiCustomizer} that sets the title and version.
     */
    private OpenApiCustomizer setGroupInfos(OpenApiGroup group) {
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
        List<String> basePaths = List.of(
            Constants.DEFAULT_GROUP.getUrl(),
            Constants.FLUX14_GROUP.getUrl(),
            Constants.ANNUAIRE_V2_GROUP.getUrl(),
            Constants.FLUX14V2_GROUP.getUrl()
        );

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
     * @return An {@link OpenApiCustomizer} that sorts tags and operations.
     */
    private OpenApiCustomizer sortTagsAndOperations() {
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
    private int getTagOrder(Tag tag) {
        Map<String, Object> extensions = tag.getExtensions();
        if (extensions != null && extensions.containsKey(Constants.OPENAPI_ORDER_EXTENTION)) {
            try {
                Map<String, Object> orderProperties = (Map<String, Object>) extensions.get(Constants.OPENAPI_ORDER_EXTENTION);
                return Integer.parseInt(orderProperties.get(Constants.OPENAPI_ORDER_PROPERTY).toString());
            } catch (Exception e) {
                log.warn("Erreur de parsing du tag order: {}", e.getMessage());
                return Integer.MAX_VALUE;
            }
        }
        return Integer.MAX_VALUE;
    }
}
