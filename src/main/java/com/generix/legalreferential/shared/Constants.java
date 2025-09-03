package com.generix.legalreferential.shared;

import java.util.List;

/**
 * Application constants.
 */
public final class Constants {

    // Regex for acceptable logins
    public static final String LOGIN_REGEX = "^(?>[a-zA-Z0-9!$&*+=?^_`{|}~.-]+@[a-zA-Z0-9-]+(?:\\.[a-zA-Z0-9-]+)*)|(?>[_.@A-Za-z0-9-]+)$";

    public static final String SYSTEM = "system";
    public static final String DEFAULT_LANGUAGE = "fr";
    public static final String ORIGIN_INSERT_APP = "app";
    public static final String ORIGIN_INSERT_FAKE = "fake";
    public static final String ORIGIN_INSERT_LIQUIBASE = "liquibase";
    public static final String ORIGIN_INSERT_OTHER = "other";

    public static final int SIREN_INDEX = 0;
    public static final int SIRET_INDEX = 1;
    public static final int ROUTING_CODE_INDEX = 2;

    public static final String SIREN = "siren";

    public static final String SIRET = "siret";
    public static final String IDENTIFIANT_ROUTAGE = "identifiantRoutage";
    public static final String ETAT_ADMINISTRATIF = "etatAdministratif";
    public static final String STATUS = "status";

    public static final String ROUTING_CODE_ID = "routingCodeID";
    public static final String SIREN_ROOT = "fkRoutingCodeSiret.fkSiretSiren.siren";

    public static final String COMPANY_NAME = "companyName";
    public static final String ENTITY_TYPE = "entityType";
    public static final String RAISON_SOCIALE = "raisonSociale";
    public static final String TYPE_ENTITY = "typeEntite";
    public static final String DATEDEFINITION = "creationDate";
    public static final String DATEDEBUTEFFET = "effectBeginDate";
    public static final String MASQUE = "status";
    public static final String ID_INSTANCE = "instanceID";
    public static final String TYPE_IDENTIFIANT_ROUTAGE_CODE = "0224";
    public static final String TYPE_IDENTIFIANT_SIREN = "0002";
    public static final String TYPE_IDENTIFIANT_SIRET = "0009";

    public static final String OPENAPI_ORDER_EXTENTION = "x-order";
    public static final String OPENAPI_ORDER_PROPERTY = "position";

    public static final String LEGALREF_CUSTOMER = "LEGALREF_CUSTOMER";

    public static final String REQUEST_ID_HEADER_PARAM_NAME = "Request-Id";

    public static final String SIREN_IN_SIRET = "fkSiretSiren.siren";
    public static final String DENOMINATION = "denomination";
    public static final String ESTABLISHMENT_TYPE = "establishmentType";
    public static final String ADRESSE = "addressLine1";
    public static final String DIFFUSIBLE = "diffusible";
    public static final String B2G_MOA = "b2gMoa";
    public static final String B2G_MOA_ONLY = "b2gMoaOnly";
    public static final String B2G_PAYMENT_STATUS = "b2gPaymentStatusManagement";
    public static final String B2G_LEGAL_ENGAGEMENT = "b2gLegalEngagementManagement";
    public static final String B2G_LEGAL_OR_SERVICE_ENGAGEMENT = "b2gLegalOrServiceEngagementManagement";
    public static final String B2G_SERVICE_CODE = "b2gServiceCodeManagement";
    public static  final String GESTIONENGAGEMENTJURIDIQUE = "gestionEngagementJuridique";
    public static final OpenApiGroup DEFAULT_GROUP = new OpenApiGroup(
        "springdocDefault",
        "B2B-GIS-Legal_Referential",
        "2.1.0-WORKING",
        "/ppf/annuaire-public/v1/**",
        "/ppf/annuaire-public/v1",
        "Url d'accès au service d'annuaire",
        List.of("com.generix.legalreferential.web.rest.annuairepublic.v1", "com.generix.legalreferential.web.rest.version")
    );
    public static final OpenApiGroup FLUX14_GROUP = new OpenApiGroup(
        "flux14",
        "B2B-GIS-Legal_Referential_PPF_Synchronization",
        "1.0.0-WORKING",
        "/ppf/service-synchro/**",
        "/ppf/service-synchro/v1",
        "Url d'accès au service de syncho de l'annuaire",
        List.of("com.generix.legalreferential.web.rest.flux14.v1", "com.generix.legalreferential.web.rest.version")
    );
    public static final OpenApiGroup ANNUAIRE_V2_GROUP = new OpenApiGroup(
        "annuaire_public_v2",
        "B2B-GIS-Legal_Referential",
        "3.0.0-RC1",
        "/ppf/annuaire-public/v2/**",
        "/ppf/annuaire-public/v2",
        "Url d'accès au service d'annuaire",
        List.of("com.generix.legalreferential.web.rest.annuairepublic.v2", "com.generix.legalreferential.web.rest.version")
    );
    public static final OpenApiGroup FLUX14V2_GROUP = new OpenApiGroup(
        "flux14v2",
        "B2B-GIS-Legal_Referential_PPF_Synchronization_V2",
        "2.0.0-RC1",
        "/ppf/service-synchro/v2/**",
        "/ppf/service-synchro/v2",
        "Url d'accès au service de synchro de l'annuaire v2",
        List.of("com.generix.legalreferential.web.rest.flux14.v2", "com.generix.legalreferential.web.rest.version")
    );
    public static final String SIRET_PATH = "fkRoutingCodeSiret.siret";
    public static final String ROUTING_CODE_TYPE = "routingCodeType";
    public static final String ROUTING_CODE_LABEL = "routingCodeLabel";
    public static final String LEGAL_ENGAGEMENT_MANAGEMENT = "legalEngagementManagement";
    public static final String ADMINISTRATIVE_STATUS = "administrativeStatus";
    public static final String ADDRESS_LINE = "addressLine1";

    public static final int DEFAULT_IGNORER = 0;
    public static final int DEFAULT_LIMITE = 10;
    public static final String DEFAULT_TRI_CHAMP = "IDINSTANCE";
    public static final String DEFAULT_TRI_ORDER = "ASCENDANT";

    private Constants() {}
}
