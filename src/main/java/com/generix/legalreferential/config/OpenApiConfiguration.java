package com.generix.legalreferential.config;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.generix.legalreferential.shared.*;
import com.generix.legalreferential.shared.Constants;
import io.swagger.v3.core.util.*;
import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.slf4j.*;
import org.springdoc.core.customizers.*;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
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
     * @param openApiCustomizers    List of {@link OpenApiCustomizer} beans to customize the OpenAPI specification.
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
        return GroupedOpenApi.builder()
            .group(Constants.ANNUAIRE_V2_GROUP.getName())
            .pathsToMatch(Constants.ANNUAIRE_V2_GROUP.getUrlPattern())
            .packagesToScan(Constants.ANNUAIRE_V2_GROUP.getPackagesToScan().toArray(new String[0]))
            .addOpenApiCustomizer(this::stripBasePathFromPaths)
            .addOpenApiCustomizer(orderAllV2Paths())
            .addOpenApiCustomizer(sortTagsOnly())
            .addOpenApiCustomizer(setGroupInfos(Constants.ANNUAIRE_V2_GROUP))
            .addOpenApiCustomizer(setGroupServer(Constants.ANNUAIRE_V2_GROUP))
            .build();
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
            .addOpenApiCustomizer(this::stripBasePathFromPaths)
            .addOpenApiCustomizer(orderAllV2Paths())
            .addOpenApiCustomizer(sortTagsOnly())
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
            .addOpenApiCustomizer(this::stripBasePathFromPaths)
            .addOpenApiCustomizer(sortTagsOnly())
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

    @Bean
    public Jackson2ObjectMapperBuilderCustomizer swaggerPathItemOrderCustomizer() {
        return builder -> builder.mixIn(PathItem.class, PathItemOrderMixin.class);
    }

    @PostConstruct
    public void applySwaggerCoreMixins() {
        ObjectMapper jsonMapper = Json.mapper();
        ObjectMapper yamlMapper = Yaml.mapper();

        jsonMapper.addMixIn(PathItem.class, PathItemOrderMixin.class);
        yamlMapper.addMixIn(PathItem.class, PathItemOrderMixin.class);
    }

    /** Ordre global des verbes dans le JSON OpenAPI. */
    @JsonPropertyOrder({ "delete", "get", "post", "patch", "put", "options", "head", "trace" })
    private abstract static class PathItemOrderMixin {}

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
        if (paths == null) return;

        Map<String, PathItem> updated = new LinkedHashMap<>();
        paths.forEach((path, item) -> {
            String p = basePaths
                .stream()
                .filter(path::startsWith)
                .findFirst()
                .map(bp -> path.replaceFirst(Pattern.quote(bp), ""))
                .orElse(path);
            updated.put(p, item);
        });

        Paths newPaths = new Paths();
        updated.forEach(newPaths::addPathItem);
        openApi.setPaths(newPaths);
    }

    /** Tri des TAGS uniquement (x-order), sans toucher aux paths. */
    private OpenApiCustomizer sortTagsOnly() {
        return openApi -> {
            if (openApi.getTags() != null) {
                openApi.setTags(openApi.getTags().stream().sorted(Comparator.comparingInt(this::getTagOrder)).collect(Collectors.toList()));
            }
        };
    }

    private int getTagOrder(Tag tag) {
        Map<String, Object> ext = tag.getExtensions();
        if (ext != null && ext.containsKey(Constants.OPENAPI_ORDER_EXTENTION)) {
            try {
                Map<String, Object> orderProps = (Map<String, Object>) ext.get(Constants.OPENAPI_ORDER_EXTENTION);
                return Integer.parseInt(orderProps.get(Constants.OPENAPI_ORDER_PROPERTY).toString());
            } catch (Exception e) {
                log.warn("Erreur de parsing du tag order: {}", e.getMessage());
            }
        }
        return Integer.MAX_VALUE;
    }

    @Bean
    public OpenApiCustomizer orderAllV2Paths() {
        final List<Pattern> rules = buildV2OrderingRules();

        return openApi -> {
            if (openApi.getPaths() == null) return;

            Comparator<Map.Entry<String, PathItem>> cmp = Comparator.comparingInt((Map.Entry<String, PathItem> e) ->
                getPathItemOrder(e.getValue())
            )
                .thenComparingInt((Map.Entry<String, PathItem> e) -> rankByRules(e.getKey(), rules))
                .thenComparing(e -> e.getKey());

            Map<String, PathItem> sorted = openApi
                .getPaths()
                .entrySet()
                .stream()
                .sorted(cmp)
                .collect(LinkedHashMap::new, (m, e) -> m.put(e.getKey(), e.getValue()), Map::putAll);

            Paths newPaths = new Paths();
            sorted.forEach(newPaths::addPathItem);
            openApi.setPaths(newPaths);
        };
    }

    private int getPathItemOrder(PathItem item) {
        Integer fromPath = getXOrder(item.getExtensions());
        if (fromPath != null) return fromPath;

        List<io.swagger.v3.oas.models.Operation> ops = Arrays.asList(
            item.getDelete(),
            item.getGet(),
            item.getPost(),
            item.getPatch(),
            item.getPut(),
            item.getOptions(),
            item.getHead(),
            item.getTrace()
        );

        return ops
            .stream()
            .filter(Objects::nonNull)
            .map(op -> getXOrder(op.getExtensions()))
            .filter(Objects::nonNull)
            .min(Integer::compareTo)
            .orElse(Integer.MAX_VALUE);
    }

    @SuppressWarnings("unchecked")
    private Integer getXOrder(Map<String, Object> extensions) {
        if (extensions == null) return null;
        Object raw = extensions.get(Constants.OPENAPI_ORDER_EXTENTION);
        if (raw == null) return null;

        if (raw instanceof Map<?, ?> m) {
            Object pos = m.get(Constants.OPENAPI_ORDER_PROPERTY);
            if (pos != null) {
                try {
                    return Integer.parseInt(String.valueOf(pos));
                } catch (Exception e) {
                    log.warn("x-order invalide: {}", pos);
                }
            }
        } else if (raw instanceof Number n) {
            return n.intValue();
        } else if (raw instanceof String s) {
            try {
                return Integer.parseInt(s);
            } catch (Exception ignored) {}
        }
        return null;
    }

    private int rankByRules(String path, List<Pattern> rules) {
        for (int i = 0; i < rules.size(); i++) {
            if (rules.get(i).matcher(path).matches()) {
                return i;
            }
        }
        return 100000;
    }

    private List<Pattern> buildV2OrderingRules() {
        List<Pattern> r = new ArrayList<>();

        // Siren
        r.add(Pattern.compile("^/siren/recherche$"));
        r.add(Pattern.compile("^/siren/code-insee.*$"));
        r.add(Pattern.compile("^/siren/id-instance.*$"));

        // Siret
        r.add(Pattern.compile("^/siret/recherche$"));
        r.add(Pattern.compile("^/siret/code-insee.*$"));
        r.add(Pattern.compile("^/siret/id-instance.*$"));

        // Code routage
        r.add(Pattern.compile("^/code-routage$"));
        r.add(Pattern.compile("^/code-routage/recherche$"));
        r.add(Pattern.compile("^/code-routage/siret:.*?/code:.*$"));
        r.add(Pattern.compile("^/code-routage/id-instance:.*$"));

        // Ligne annuaire
        r.add(Pattern.compile("^/ligne-annuaire/recherche$"));
        r.add(Pattern.compile("^/ligne-annuaire$"));
        r.add(Pattern.compile("^/ligne-annuaire/code:\\{[^}]+\\}$"));
        r.add(Pattern.compile("^/ligne-annuaire/code:.*$"));

        // 4) /ligne-annuaire/id-instance:{id-instance} (puis DELETE → GET → PATCH → PUT via le mixin)
        r.add(Pattern.compile("^/ligne-annuaire/id-instance:.*$"));

        // Flux13
        r.add(Pattern.compile("^/lignes-annuaire-et-codes-routage$"));
        r.add(Pattern.compile("^/lignes-annuaire-et-codes-routage/[^/]+$"));

        // Superviseur / Version / Extensions
        r.add(Pattern.compile("^/healthcheck$"));
        r.add(Pattern.compile("^/versions$"));

        return r;
    }
}
