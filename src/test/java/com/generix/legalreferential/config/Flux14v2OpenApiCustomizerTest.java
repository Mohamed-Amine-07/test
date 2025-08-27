package com.generix.legalreferential.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.Paths;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.tags.Tag;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class Flux14v2OpenApiCustomizerTest {

    private Flux14v2OpenApiCustomizer customizer;
    private OpenAPI openAPI;

    @BeforeEach
    void setUp() {
        customizer = new Flux14v2OpenApiCustomizer();
        openAPI = new OpenAPI();
        openAPI.setInfo(new Info().title("B2B-GIS-Legal_Referential_PPF_Synchronization_V2"));
        
        // Add tags
        List<Tag> tags = new ArrayList<>();
        tags.add(new Tag().name("Actualisation annuaire"));
        openAPI.setTags(tags);
        
        // Add paths in random order
        Paths paths = new Paths();
        paths.addPathItem("/ligne-adressage", new PathItem());
        paths.addPathItem("/siret", new PathItem());
        paths.addPathItem("/code-routage", new PathItem());
        paths.addPathItem("/plateforme", new PathItem());
        paths.addPathItem("/siren", new PathItem());
        openAPI.setPaths(paths);
    }

    @Test
    void shouldReorderPathsCorrectly() {
        // When
        customizer.customise(openAPI);
        
        // Then
        List<String> pathOrder = new ArrayList<>(openAPI.getPaths().keySet());
        
        assertThat(pathOrder).hasSize(5);
        assertThat(pathOrder.get(0)).isEqualTo("/siren");
        assertThat(pathOrder.get(1)).isEqualTo("/siret");
        assertThat(pathOrder.get(2)).isEqualTo("/code-routage");
        assertThat(pathOrder.get(3)).isEqualTo("/plateforme");
        assertThat(pathOrder.get(4)).isEqualTo("/ligne-adressage");
    }

    @Test
    void shouldAddOrderExtensionToTag() {
        // When
        customizer.customise(openAPI);
        
        // Then
        Tag actualisationTag = openAPI.getTags().stream()
            .filter(tag -> "Actualisation annuaire".equals(tag.getName()))
            .findFirst()
            .orElse(null);
            
        assertThat(actualisationTag).isNotNull();
        assertThat(actualisationTag.getExtensions()).isNotNull();
        assertThat(actualisationTag.getExtensions()).containsKey("x-order");
    }

    @Test
    void shouldNotCustomizeOtherOpenAPIGroups() {
        // Given
        openAPI.setInfo(new Info().title("Other API"));
        
        // When
        customizer.customise(openAPI);
        
        // Then - paths should remain in original order
        List<String> pathOrder = new ArrayList<>(openAPI.getPaths().keySet());
        assertThat(pathOrder.get(0)).isEqualTo("/ligne-adressage"); // Original order
    }
}
