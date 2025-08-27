package com.generix.legalreferential.config;

import com.generix.legalreferential.shared.Constants;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.media.IntegerSchema;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.tags.Tag;
import java.util.HashMap;
import java.util.Map;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.stereotype.Component;

/**
 * Custom OpenAPI customizer for Flux14v2 to ensure schema names match the original contract.
 */
@Component
public class Flux14v2OpenApiCustomizer implements OpenApiCustomizer {

    @Override
    public void customise(OpenAPI openApi) {
        // Only customize if this is the flux14v2 group
        if (openApi.getInfo() != null && "B2B-GIS-Legal_Referential_PPF_Synchronization_V2".equals(openApi.getInfo().getTitle())) {
            addCustomSchemas(openApi);
            fixRoutingCodePutRequestSchema(openApi);
            fixFormatDateFields(openApi);
            customizeTagOrder(openApi);
        }
    }

    private void addCustomSchemas(OpenAPI openApi) {
        if (openApi.getComponents() == null) {
            openApi.components(new io.swagger.v3.oas.models.Components());
        }

        Map<String, Schema> schemas = openApi.getComponents().getSchemas();
        if (schemas == null) {
            schemas = new java.util.HashMap<>();
            openApi.getComponents().setSchemas(schemas);
        }

        // Add IdInstance schema
        Schema<?> idInstanceSchema = new IntegerSchema()
            .description("Correspond à l'identifiant de l'instance de la plateforme dans l'annuaire")
            .example(120)
            .format("int32");
        schemas.put("IdInstance", idInstanceSchema);

        // Add Siret schema
        Schema<?> siretSchema = new StringSchema()
            .description("Correspond au numéro SIRET (SIREN + extension).")
            .example("70204275500240")
            .pattern("^([0-9]{14})$")
            .maxLength(14);
        schemas.put("Siret", siretSchema);

        // Add IdentifiantRoutage schema
        Schema<?> identifiantRoutageSchema = new StringSchema()
            .description("Correspond à l'identifiant routage d'un code-routage.")
            .example("dcsc456sdcsdcs556")
            .pattern("^$|^(?!\\s*$).+")
            .maxLength(100);
        schemas.put("IdentifiantRoutage", identifiantRoutageSchema);

        // Add LibelleCodeRoutage schema
        Schema<?> libelleCodeRoutageSchema = new StringSchema()
            .description(
                "Correspond au libellé du code routage de la ligne d'annuaire. Cet attribut n'est retourné que si la ligne d'annuaire est définie à la maille SIREN / SIRET / Code routage."
            )
            .example("Libellé Code routage")
            .pattern("^(?!\\s*$).+")
            .maxLength(100);
        schemas.put("LibelleCodeRoutage", libelleCodeRoutageSchema);

        // Add Motif schema
        Schema<?> motifSchema = new StringSchema().description("Motif")._enum(java.util.Arrays.asList("C", "P", "S"));
        schemas.put("Motif", motifSchema);

        // Add Statut schema
        Schema<?> statutSchema = new StringSchema().description("Statut")._enum(java.util.Arrays.asList("A", "I"));
        schemas.put("Statut", statutSchema);

        // Add Adresse schema
        Schema<?> adresseSchema = new Schema<>()
            .type("object")
            .description("Adresse")
            .addProperty("ligneAdresse1", new StringSchema().description("Ligne d'adresse 1").maxLength(255))
            .addProperty("ligneAdresse2", new StringSchema().description("Ligne d'adresse 2").maxLength(255))
            .addProperty("ligneAdresse3", new StringSchema().description("Ligne d'adresse 3").maxLength(255))
            .addProperty("localite", new StringSchema().description("Localité").maxLength(255))
            .addProperty("codePostal", new StringSchema().description("Code postal").maxLength(10))
            .addProperty("subDivisionPays", new StringSchema().description("Subdivision du pays").maxLength(255))
            .addProperty("codePays", new StringSchema().description("Code pays ISO 3166-2"));
        schemas.put("Adresse", adresseSchema);

        // Add TypePlateforme schema (from original contract)
        Schema<?> typePlateformeSchema = new StringSchema()
            .description("Type de plateforme")
            ._enum(java.util.Arrays.asList("PPF", "PDP", "AP", "NA"));
        schemas.put("TypePlateforme", typePlateformeSchema);

        // Add MatriculePlateforme schema (from original contract)
        Schema<?> matriculePlateformeSchema = new StringSchema()
            .description("Correspond à l'immatriculation / matricule de la plateforme.")
            .example("0145")
            .pattern("[0-9]*")
            .maxLength(4);
        schemas.put("MatriculePlateforme", matriculePlateformeSchema);

        // Add RaisonSocialePlateforme schema (from original contract)
        Schema<?> raisonSocialePlateformeSchema = new StringSchema()
            .description("Correspond à la raison sociale de la plateforme de la ligne d'annuaire.")
            .example("Raison sociale plateforme")
            .maxLength(100);
        schemas.put("RaisonSocialePlateforme", raisonSocialePlateformeSchema);

        // Add FormatDate schema (from original contract) - simplified as direct date string
        Schema<?> formatDateSchema = new StringSchema()
            .description("Date au format YYYY-MM-DD")
            .example("2024-01-01")
            .format("date")
            .pattern("^\\d{4}-\\d{2}-\\d{2}$");
        schemas.put("FormatDate", formatDateSchema);

        // Add Siren schema (from original contract)
        Schema<?> sirenSchema = new StringSchema()
            .description("Correspond au numéro SIREN.")
            .example("702042755")
            .pattern("^([0-9]{9})$")
            .maxLength(9);
        schemas.put("Siren", sirenSchema);

        // Add MotifEtendu schema (from original contract)
        Schema<?> motifEtenduSchema = new StringSchema()
            .description("Motif étendu")
            ._enum(java.util.Arrays.asList("C", "V", "P", "S", "N"));
        schemas.put("MotifEtendu", motifEtenduSchema);

        // Add NatureLigneAnnuaire schema (from original contract)
        Schema<?> natureLigneAnnuaireSchema = new StringSchema()
            .description("Nature de la ligne d'annuaire")
            ._enum(java.util.Arrays.asList("D", "M"));
        schemas.put("NatureLigneAnnuaire", natureLigneAnnuaireSchema);

        // Add detailed schema for PlatformPutRequest with proper descriptions
        addPlatformPutRequestSchema(schemas);
    }

    private void fixRoutingCodePutRequestSchema(OpenAPI openApi) {
        if (openApi.getComponents() == null || openApi.getComponents().getSchemas() == null) {
            return;
        }

        Map<String, Schema> schemas = openApi.getComponents().getSchemas();

        // Fix RoutingCodePutRequest schema
        Schema<?> routingCodeSchema = schemas.get("RoutingCodePutRequest");
        if (routingCodeSchema != null && routingCodeSchema.getProperties() != null) {
            fixSchemaProperties(routingCodeSchema.getProperties());
        }

        // Fix PlatformPutRequest schema
        Schema<?> platformSchema = schemas.get("PlatformPutRequest");
        if (platformSchema != null && platformSchema.getProperties() != null) {
            fixPlatformSchemaProperties(platformSchema.getProperties());
        }

        // Fix AddressLinePutRequest schema
        Schema<?> addressLineSchema = schemas.get("AddressLinePutRequest");
        if (addressLineSchema != null && addressLineSchema.getProperties() != null) {
            fixAddressLineSchemaProperties(addressLineSchema.getProperties());
        }

        // Fix SirenPutRequest schema
        Schema<?> sirenSchema = schemas.get("SirenPutRequest");
        if (sirenSchema != null && sirenSchema.getProperties() != null) {
            fixSirenSchemaProperties(sirenSchema.getProperties());
        }

        // Fix SiretPutRequest schema
        Schema<?> siretSchema = schemas.get("SiretPutRequest");
        if (siretSchema != null && siretSchema.getProperties() != null) {
            fixSiretSchemaProperties(siretSchema.getProperties());
        }
    }

    private void fixSchemaProperties(Map<String, Schema> properties) {
        // Replace wrapper object properties with schema references for routing code
        if (properties.containsKey("idInstance")) {
            properties.put("idInstance", new Schema<>().$ref("#/components/schemas/IdInstance"));
        }
        if (properties.containsKey("motif")) {
            properties.put("motif", new Schema<>().$ref("#/components/schemas/Motif"));
        }
        if (properties.containsKey("statut")) {
            properties.put("statut", new Schema<>().$ref("#/components/schemas/Statut"));
        }
        if (properties.containsKey("siret")) {
            properties.put("siret", new Schema<>().$ref("#/components/schemas/Siret"));
        }
        if (properties.containsKey("identifiantRoutage")) {
            properties.put("identifiantRoutage", new Schema<>().$ref("#/components/schemas/IdentifiantRoutage"));
        }
        if (properties.containsKey("libelleCodeRoutage")) {
            properties.put("libelleCodeRoutage", new Schema<>().$ref("#/components/schemas/LibelleCodeRoutage"));
        }
        if (properties.containsKey("adresse")) {
            properties.put("adresse", new Schema<>().$ref("#/components/schemas/Adresse"));
        }
    }

    private void fixPlatformSchemaProperties(Map<String, Schema> properties) {
        // Replace wrapper object properties with schema references for platform
        if (properties.containsKey("idInstance")) {
            properties.put("idInstance", new Schema<>().$ref("#/components/schemas/IdInstance"));
        }
        if (properties.containsKey("motif")) {
            properties.put("motif", new Schema<>().$ref("#/components/schemas/Motif"));
        }
        if (properties.containsKey("statut")) {
            properties.put("statut", new Schema<>().$ref("#/components/schemas/Statut"));
        }
        if (properties.containsKey("typePlateforme")) {
            properties.put("typePlateforme", new Schema<>().$ref("#/components/schemas/TypePlateforme"));
        }
        if (properties.containsKey("matriculePlateforme")) {
            properties.put("matriculePlateforme", new Schema<>().$ref("#/components/schemas/MatriculePlateforme"));
        }
        if (properties.containsKey("sirenPlateforme")) {
            properties.put("sirenPlateforme", new Schema<>().$ref("#/components/schemas/Siren"));
        }
        if (properties.containsKey("raisonSociale")) {
            properties.put("raisonSociale", new Schema<>().$ref("#/components/schemas/RaisonSocialePlateforme"));
        }
        if (properties.containsKey("dateDebutImmatriculation")) {
            properties.put("dateDebutImmatriculation", new Schema<>().$ref("#/components/schemas/FormatDate"));
        }
        if (properties.containsKey("dateFinImmatriculation")) {
            properties.put("dateFinImmatriculation", new Schema<>().$ref("#/components/schemas/FormatDate"));
        }
    }

    private void fixAddressLineSchemaProperties(Map<String, Schema> properties) {
        // Replace wrapper object properties with schema references for address line
        if (properties.containsKey("idInstance")) {
            properties.put("idInstance", new Schema<>().$ref("#/components/schemas/IdInstance"));
        }
        if (properties.containsKey("matriculePlateforme")) {
            properties.put("matriculePlateforme", new Schema<>().$ref("#/components/schemas/MatriculePlateforme"));
        }
        if (properties.containsKey("periodeEffet")) {
            // Fix nested DatesEffet properties
            Schema<?> periodeEffetSchema = properties.get("periodeEffet");
            if (periodeEffetSchema != null && periodeEffetSchema.getProperties() != null) {
                Map<String, Schema> periodeEffetProperties = periodeEffetSchema.getProperties();
                if (periodeEffetProperties.containsKey("dateDebutEffet")) {
                    periodeEffetProperties.put("dateDebutEffet", new Schema<>().$ref("#/components/schemas/FormatDate"));
                }
                if (periodeEffetProperties.containsKey("dateFinEffet")) {
                    periodeEffetProperties.put("dateFinEffet", new Schema<>().$ref("#/components/schemas/FormatDate"));
                }
                if (periodeEffetProperties.containsKey("datefinEffective")) {
                    periodeEffetProperties.put("datefinEffective", new Schema<>().$ref("#/components/schemas/FormatDate"));
                }
            }
        }
        if (properties.containsKey("informationsAdressage")) {
            // Fix nested InformationsAdressage properties
            Schema<?> informationsAdressageSchema = properties.get("informationsAdressage");
            if (informationsAdressageSchema != null && informationsAdressageSchema.getProperties() != null) {
                Map<String, Schema> informationsAdressageProperties = informationsAdressageSchema.getProperties();
                if (informationsAdressageProperties.containsKey("sirenDestinataire")) {
                    informationsAdressageProperties.put("sirenDestinataire", new Schema<>().$ref("#/components/schemas/Siren"));
                }
                if (informationsAdressageProperties.containsKey("siretDestinataire")) {
                    informationsAdressageProperties.put("siretDestinataire", new Schema<>().$ref("#/components/schemas/Siret"));
                }
                if (informationsAdressageProperties.containsKey("identifiantRoutageDestinataire")) {
                    informationsAdressageProperties.put(
                        "identifiantRoutageDestinataire",
                        new Schema<>().$ref("#/components/schemas/IdentifiantRoutage")
                    );
                }
            }
        }
    }

    /**
     * Add a detailed PlatformPutRequest schema that matches the original contract
     */
    private void addPlatformPutRequestSchema(Map<String, Schema> schemas) {
        Schema<?> platformPutRequestSchema = new Schema<>()
            .type("object")
            .description("Requête de mise à jour d'une plateforme")
            .required(
                java.util.Arrays.asList(
                    "dateDebutImmatriculation",
                    "idInstance",
                    "matriculePlateforme",
                    "motif",
                    "raisonSociale",
                    "statut",
                    "typePlateforme"
                )
            );

        // Add properties with detailed descriptions from original contract
        platformPutRequestSchema.addProperty("idInstance", new Schema<>().$ref("#/components/schemas/IdInstance"));

        platformPutRequestSchema.addProperty("motif", new Schema<>().$ref("#/components/schemas/Motif"));

        platformPutRequestSchema.addProperty("statut", new Schema<>().$ref("#/components/schemas/Statut"));

        platformPutRequestSchema.addProperty("typePlateforme", new Schema<>().$ref("#/components/schemas/TypePlateforme"));

        platformPutRequestSchema.addProperty("matriculePlateforme", new Schema<>().$ref("#/components/schemas/MatriculePlateforme"));

        platformPutRequestSchema.addProperty("sirenPlateforme", new Schema<>().$ref("#/components/schemas/Siren"));

        platformPutRequestSchema.addProperty("raisonSociale", new Schema<>().$ref("#/components/schemas/RaisonSocialePlateforme"));

        platformPutRequestSchema.addProperty(
            "appellationCommerciale",
            new StringSchema().description("Appellation commerciale de la plateforme").maxLength(99)
        );

        platformPutRequestSchema.addProperty(
            "contactPlateforme",
            new StringSchema().description("Contact de la plateforme (email ou URL)").maxLength(100)
        );

        platformPutRequestSchema.addProperty("dateDebutImmatriculation", new Schema<>().$ref("#/components/schemas/FormatDate"));

        platformPutRequestSchema.addProperty("dateFinImmatriculation", new Schema<>().$ref("#/components/schemas/FormatDate"));

        schemas.put("PlatformPutRequest", platformPutRequestSchema);
    }

    private void fixSirenSchemaProperties(Map<String, Schema> properties) {
        // Replace wrapper object properties with schema references for SIREN
        if (properties.containsKey("idInstance")) {
            properties.put("idInstance", new Schema<>().$ref("#/components/schemas/IdInstance"));
        }
        if (properties.containsKey("motif")) {
            properties.put("motif", new Schema<>().$ref("#/components/schemas/Motif"));
        }
        if (properties.containsKey("siren")) {
            properties.put("siren", new Schema<>().$ref("#/components/schemas/Siren"));
        }
    }

    private void fixSiretSchemaProperties(Map<String, Schema> properties) {
        // Replace wrapper object properties with schema references for SIRET
        if (properties.containsKey("idInstance")) {
            properties.put("idInstance", new Schema<>().$ref("#/components/schemas/IdInstance"));
        }
        if (properties.containsKey("motif")) {
            properties.put("motif", new Schema<>().$ref("#/components/schemas/Motif"));
        }
        if (properties.containsKey("siret")) {
            properties.put("siret", new Schema<>().$ref("#/components/schemas/Siret"));
        }
    }

    /**
     * Customizes the tag order for Flux14v2 APIs to ensure the desired order in Swagger UI.
     * Order: 1. Unite legale, 2. Etablissement, 3. Code routage, 4. Plateformes PDP, 5. Ligne d'adressage
     */
    private void customizeTagOrder(OpenAPI openApi) {
        if (openApi.getTags() != null) {
            for (Tag tag : openApi.getTags()) {
                if ("Actualisation annuaire".equals(tag.getName())) {
                    // Set order extension for the tag
                    Map<String, Object> extensions = tag.getExtensions();
                    if (extensions == null) {
                        extensions = new HashMap<>();
                        tag.setExtensions(extensions);
                    }

                    Map<String, Object> orderProperties = new HashMap<>();
                    orderProperties.put(Constants.OPENAPI_ORDER_PROPERTY, "1");
                    extensions.put(Constants.OPENAPI_ORDER_EXTENTION, orderProperties);
                }
            }
        }

        // Customize operation order within the tag by setting custom operationId
        if (openApi.getPaths() != null) {
            openApi.getPaths().forEach((path, pathItem) -> {
                pathItem.readOperations().forEach(operation -> {
                    if (operation.getTags() != null && operation.getTags().contains("Actualisation annuaire")) {
                        // Set custom operationId based on path to control order
                        String customOperationId = getCustomOperationId(path);
                        if (customOperationId != null) {
                            operation.setOperationId(customOperationId);
                        }
                    }
                });
            });
        }
    }

    /**
     * Returns a custom operation ID based on the path to control the order in Swagger UI.
     */
    private String getCustomOperationId(String path) {
        switch (path) {
            case "/siren":
                return "01_putSiren";
            case "/siret":
                return "02_putSiret";
            case "/code-routage":
                return "03_putCodeRoutage";
            case "/plateforme":
                return "04_putPlateforme";
            case "/ligne-adressage":
                return "05_putLigneAdressage";
            default:
                return null;
        }
    }

    /**
     * Fixes FormatDate fields to accept direct date strings instead of wrapper objects.
     * This simplifies the API usage by allowing "2024-01-01" instead of {"value":"2024-01-01"}
     */
    private void fixFormatDateFields(OpenAPI openApi) {
        if (openApi.getComponents() == null || openApi.getComponents().getSchemas() == null) {
            return;
        }

        Map<String, Schema> schemas = openApi.getComponents().getSchemas();

        // Fix PlatformPutRequest date fields
        if (schemas.containsKey("PlatformPutRequest")) {
            Schema<?> platformSchema = schemas.get("PlatformPutRequest");
            if (platformSchema.getProperties() != null) {
                Map<String, Schema> properties = platformSchema.getProperties();

                // Replace FormatDate references with direct date strings
                if (properties.containsKey("dateDebutImmatriculation")) {
                    properties.put("dateDebutImmatriculation", new StringSchema()
                        .description("Date de début d'immatriculation au format YYYY-MM-DD")
                        .example("2024-01-01")
                        .format("date")
                        .pattern("^\\d{4}-\\d{2}-\\d{2}$"));
                }

                if (properties.containsKey("dateFinImmatriculation")) {
                    properties.put("dateFinImmatriculation", new StringSchema()
                        .description("Date de fin d'immatriculation au format YYYY-MM-DD")
                        .example("2024-12-31")
                        .format("date")
                        .pattern("^\\d{4}-\\d{2}-\\d{2}$"));
                }
            }
        }

        // Fix AddressLinePutRequest nested date fields in DatesEffet
        if (schemas.containsKey("DatesEffet")) {
            Schema<?> datesEffetSchema = schemas.get("DatesEffet");
            if (datesEffetSchema.getProperties() != null) {
                Map<String, Schema> properties = datesEffetSchema.getProperties();

                // These are already String fields, but ensure they have proper format
                if (properties.containsKey("dateDebutEffet")) {
                    properties.put("dateDebutEffet", new StringSchema()
                        .description("Date de début d'effet au format YYYY-MM-DD")
                        .example("2024-01-01")
                        .format("date")
                        .pattern("^\\d{4}-\\d{2}-\\d{2}$"));
                }

                if (properties.containsKey("dateFinEffet")) {
                    properties.put("dateFinEffet", new StringSchema()
                        .description("Date de fin d'effet au format YYYY-MM-DD")
                        .example("2024-12-31")
                        .format("date")
                        .pattern("^\\d{4}-\\d{2}-\\d{2}$"));
                }

                if (properties.containsKey("datefinEffective")) {
                    properties.put("datefinEffective", new StringSchema()
                        .description("Date de fin effective au format YYYY-MM-DD")
                        .example("2024-12-31")
                        .format("date")
                        .pattern("^\\d{4}-\\d{2}-\\d{2}$"));
                }
            }
        }
    }
}
