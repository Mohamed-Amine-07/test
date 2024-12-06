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
    public static final String identifiantRoutage = "identifiantRoutage";
    public static final String routingCodeID = "routingCodeID";
    public static final String SIRENROOT = "fkRoutingCodeSiret.fkSiretSiren.siren";

    public static final String typeIdentifiantRoutageCode = "224";



    private Constants() {}
}
