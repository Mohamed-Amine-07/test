package com.generix.legalreferential.config;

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

    public static final String TYPE_IDENTIFIANT_ROUTAGE_CODE = "0224";
    public static final String TYPE_IDENTIFIANT_SIREN = "0002";
    public static final String TYPE_IDENTIFIANT_SIRET = "0009";
    public static final String POST_FLUX13_BODY_EXAMPLE =
        "{\"codesRoutage\":[{\"natureEtablissement\":\"Privée\",\"identifiantRoutage\":\"dcsc456sdcsdcs556\",\"siret\":\"70204275500240\",\"typeIdentifiantRoutage\":\"0224\",\"libelleCodeRoutage\":\"Libellé Code routage\",\"gestionEngagementJuridique\":true,\"etatAdministratif\":\"A\",\"adresse\":{\"ligneAdresse1\":\"16 BIS RUE HENRI BARBUSSE\",\"ligneAdresse2\":\"CEDEX 1\",\"ligneAdresse3\":\"Bâtiment le Callipso\",\"codePostal\":\"38100\",\"subDivisionPays\":\"Bretagne\",\"localite\":\"Grenoble\",\"codePays\":\"FR\"}}],\"lignesAdressage\":[{\"periodeEffet\":{\"dateDebutEffet\":\"2023-01-01\",\"dateFinEffet\":\"2023-01-31\"},\"informationAdressage\":{\"siren\":\"702042755\",\"siret\":\"70204275500240\",\"identifiantRoutage\":\"dcsc456sdcsdcs556\",\"suffixeAdressage\":\"dcsc456sdcsdcs556\",\"matriculePlateforme\":\"0145\"},\"operation\":\"Creation\"}]}\n";

    private Constants() {}
}
