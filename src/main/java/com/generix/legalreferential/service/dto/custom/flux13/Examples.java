package com.generix.legalreferential.service.dto.custom.flux13;

public class Examples {

    public static final String REST_ERROR_EXAMPLE =
        "{\n" +
        "  \"type\": \"/chemin/url-de-reference\",\n" +
        "  \"titre\": \"Le titre de l’erreur\",\n" +
        "  \"statut\": 999,\n" +
        "  \"detail\": \"La description de l’erreur\",\n" +
        "  \"instance\": \"/chemin/url-de-reference#instance-du-contexte\"\n" +
        "}";

    public static final String ANNUAIRE_ACTUALISATION_REQUEST_DTO_EXAMPLE =
        "{\n" +
        "  \"codesRoutage\": [\n" +
        "    {\n" +
        "      \"natureEtablissement\": \"Privée\",\n" +
        "      \"identifiantRoutage\": \"dcsc456sdcsdcs556\",\n" +
        "      \"siret\": \"70204275500240\",\n" +
        "      \"typeIdentifiantRoutage\": \"0224\",\n" +
        "      \"libelleCodeRoutage\": \"Libellé Code routage\",\n" +
        "      \"gestionEngagementJuridique\": true,\n" +
        "      \"etatAdministratif\": \"A\",\n" +
        "      \"adresse\": {\n" +
        "        \"ligneAdresse1\": \"16 BIS RUE HENRI BARBUSSE\",\n" +
        "        \"ligneAdresse2\": \"CEDEX 1\",\n" +
        "        \"ligneAdresse3\": \"Bâtiment le Callipso\",\n" +
        "        \"codePostal\": \"38100\",\n" +
        "        \"subDivisionPays\": \"Bretagne\",\n" +
        "        \"localite\": \"Grenoble\",\n" +
        "        \"codePays\": \"FR\",\n" +
        "        \"libellePays\": \"France\"\n" +
        "      }\n" +
        "    }\n" +
        "  ],\n" +
        "  \"lignesAdressage\": [\n" +
        "    {\n" +
        "      \"periodeEffet\": {\n" +
        "        \"dateDebutEffet\": \"2023-01-01\",\n" +
        "        \"dateFinEffet\": \"2023-01-31\"\n" +
        "      },\n" +
        "      \"informationAdressage\": {\n" +
        "        \"siren\": \"702042755\",\n" +
        "        \"siret\": \"70204275500240\",\n" +
        "        \"identifiantRoutage\": \"dcsc456sdcsdcs556\",\n" +
        "        \"suffixeAdressage\": \"dcsc456sdcsdcs556\",\n" +
        "        \"matriculePlateforme\": \"0145\"\n" +
        "      },\n" +
        "      \"operation\": \"Creation\"\n" +
        "    }\n" +
        "  ]\n" +
        "}\n";

    public static final String ANNUAIRE_ACTUALISATION_UPDATE_STATUS_REQUEST_DTO_EXAMPLE =
        "{\n" + "  \"statut\": \"Pending\",\n" + "  \"raison\": \"string\"\n" + "}";

    public static final String GET_LIST_DEMANDES_REQUEST_DTO_EXAMPLE =
        "[\n" +
        "  {\n" +
        "    \"idRequete\": \"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\n" +
        "    \"dateDepot\": \"2025-02-13\",\n" +
        "    \"contenu\": {\n" +
        "      \"codesRoutage\": [\n" +
        "        {\n" +
        "          \"natureEtablissement\": \"Privée\",\n" +
        "          \"identifiantRoutage\": \"dcsc456sdcsdcs556\",\n" +
        "          \"siret\": \"70204275500240\",\n" +
        "          \"typeIdentifiantRoutage\": \"0224\",\n" +
        "          \"libelleCodeRoutage\": \"Libellé Code routage\",\n" +
        "          \"gestionEngagementJuridique\": true,\n" +
        "          \"etatAdministratif\": \"A\",\n" +
        "          \"adresse\": {\n" +
        "            \"ligneAdresse1\": \"16 BIS RUE HENRI BARBUSSE\",\n" +
        "            \"ligneAdresse2\": \"CEDEX 1\",\n" +
        "            \"ligneAdresse3\": \"Bâtiment le Callipso\",\n" +
        "            \"codePostal\": \"38100\",\n" +
        "            \"subDivisionPays\": \"Bretagne\",\n" +
        "            \"localite\": \"Grenoble\",\n" +
        "            \"codePays\": \"FR\"\n" +
        "          }\n" +
        "        }\n" +
        "      ],\n" +
        "      \"lignesAdressage\": [\n" +
        "        {\n" +
        "          \"periodeEffet\": {\n" +
        "            \"dateDebutEffet\": \"2023-01-01\",\n" +
        "            \"dateFinEffet\": \"2023-01-31\"\n" +
        "          },\n" +
        "          \"informationAdressage\": {\n" +
        "            \"siren\": \"702042755\",\n" +
        "            \"siret\": \"70204275500240\",\n" +
        "            \"identifiantRoutage\": \"dcsc456sdcsdcs556\",\n" +
        "            \"suffixeAdressage\": \"dcsc456sdcsdcs556\",\n" +
        "            \"matriculePlateforme\": \"0145\"\n" +
        "          },\n" +
        "          \"operation\": \"Creation\"\n" +
        "        }\n" +
        "      ]\n" +
        "    },\n" +
        "    \"etatDemande\": \"Pending\",\n" +
        "    \"dateMajEtat\": \"2025-03-07T11:11:50.31033\",\n" +
        "    \"commentaire\": \"string\"\n" +
        "  }\n" +
        "]";

    public static final String GET_DEMANDE_REQUEST_DTO_EXAMPLE =
        "{\n" +
        "  \"idRequete\": \"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\n" +
        "  \"dateDepot\": \"2025-02-14\",\n" +
        "  \"contenu\": {\n" +
        "    \"codesRoutage\": [\n" +
        "      {\n" +
        "        \"natureEtablissement\": \"Privée\",\n" +
        "        \"identifiantRoutage\": \"dcsc456sdcsdcs556\",\n" +
        "        \"siret\": \"70204275500240\",\n" +
        "        \"typeIdentifiantRoutage\": \"0224\",\n" +
        "        \"libelleCodeRoutage\": \"Libellé Code routage\",\n" +
        "        \"gestionEngagementJuridique\": true,\n" +
        "        \"etatAdministratif\": \"A\",\n" +
        "        \"adresse\": {\n" +
        "          \"ligneAdresse1\": \"16 BIS RUE HENRI BARBUSSE\",\n" +
        "          \"ligneAdresse2\": \"CEDEX 1\",\n" +
        "          \"ligneAdresse3\": \"Bâtiment le Callipso\",\n" +
        "          \"codePostal\": \"38100\",\n" +
        "          \"subDivisionPays\": \"Bretagne\",\n" +
        "          \"localite\": \"Grenoble\",\n" +
        "          \"codePays\": \"FR\"\n" +
        "        }\n" +
        "      }\n" +
        "    ],\n" +
        "    \"lignesAdressage\": [\n" +
        "      {\n" +
        "        \"periodeEffet\": {\n" +
        "          \"dateDebutEffet\": \"2023-01-01\",\n" +
        "          \"dateFinEffet\": \"2023-01-31\"\n" +
        "        },\n" +
        "        \"informationAdressage\": {\n" +
        "          \"siren\": \"702042755\",\n" +
        "          \"siret\": \"70204275500240\",\n" +
        "          \"identifiantRoutage\": \"dcsc456sdcsdcs556\",\n" +
        "          \"suffixeAdressage\": \"dcsc456sdcsdcs556\",\n" +
        "          \"matriculePlateforme\": \"0145\"\n" +
        "        },\n" +
        "        \"operation\": \"Creation\"\n" +
        "      }\n" +
        "    ]\n" +
        "  },\n" +
        "  \"etatDemande\": \"Pending\",\n" +
        "  \"dateMajEtat\": \"2025-03-07T11:11:50.31033\",\n" +
        "  \"commentaire\": \"string\"\n" +
        "}";
    public static final String VERSION_DTO_EXAMPLE =
        "{\n" +
        "  \"apiVersion\": \"1.2\",\n" +
        "  \"buildVersion\": \"3.7.5-SNAPSHOT\",\n" +
        "  \"buildDate\": \"2025-03-12T01:07:37.918Z\",\n" +
        "  \"buildNumber\": \"546739\"\n" +
        "}";

    public static final String ANNUAIRE_CODE_ROUTAGE_REQUEST_EXAMPLE =
        "{\n" +
        "  \"natureEtablissement\": \"Privé\",\n" +
        "  \"identifiantRoutage\": \"dcsc456sdcsdcs556\",\n" +
        "  \"siret\": \"70204275500240\",\n" +
        "  \"typeIdentifiantRoutage\": \"0224\",\n" +
        "  \"libelleCodeRoutage\": \"Libelle Code routage\",\n" +
        "  \"gestionEngagementJuridique\": true,\n" +
        "  \"etatAdministratif\": \"A\",\n" +
        "  \"adresse\": {\n" +
        "    \"ligneAdresse1\": \"16 BIS RUE HENRI BARBUSSE\",\n" +
        "    \"ligneAdresse2\": \"CEDEX 1\",\n" +
        "    \"ligneAdresse3\": \"Bâtiment le Callipso\",\n" +
        "    \"codePostal\": \"38100\",\n" +
        "    \"subDivisionPays\": \"Bretagne\",\n" +
        "    \"localite\": \"Grenoble\",\n" +
        "    \"codePays\": \"FR\"\n" +
        "  }\n" +
        "}";

    public static final String ANNUAIRE_CODE_ROUTAGE_RESPONSE_EXAMPLE =
        "{\n" +
        "  \"idInstance\": 120,\n" +
        "  \"siret\": \"70204275500240\",\n" +
        "  \"identifiantRoutage\": \"dcsc456sdcsdcs556\"\n" +
        "}";

    public static final String ANNUAIRE_ROUTING_CODE_FILTRES_EXAMPLE =
        "{\n" +
        "  \"filtres\": {\n" +
        "    \"identifiantRoutage\": {\n" +
        "      \"op\": \"contient\",\n" +
        "      \"valeur\": \"dcsc456sdcsdcs556\"\n" +
        "    },\n" +
        "    \"siret\": {\n" +
        "      \"op\": \"contient\",\n" +
        "      \"valeur\": \"70204275500000\"\n" +
        "    },\n" +
        "    \"libelleCodeRoutage\": {\n" +
        "      \"op\": \"contient\",\n" +
        "      \"valeur\": \"Libelle Code routage\"\n" +
        "    },\n" +
        "    \"etatAdministratif\": {\n" +
        "      \"op\": \"strict\",\n" +
        "      \"valeur\": \"A\"\n" +
        "    },\n" +
        "    \"lignesAdresse\": {\n" +
        "      \"op\": \"contient\",\n" +
        "      \"valeur\": \"16 BIS RUE HENRI BARBUSSE - CEDEX 1 - Bâtiment le Callipso\"\n" +
        "    },\n" +
        "    \"codePostal\": {\n" +
        "      \"op\": \"contient\",\n" +
        "      \"valeur\": \"38100\"\n" +
        "    },\n" +
        "    \"localite\": {\n" +
        "      \"op\": \"contient\",\n" +
        "      \"valeur\": \"Grenoble\"\n" +
        "    }\n" +
        "  },\n" +
        "  \"tris\": [\n" +
        "    {\n" +
        "      \"champ\": \"siret\",\n" +
        "      \"ordre\": \"ascendant\"\n" +
        "    },\n" +
        "    {\n" +
        "      \"champ\": \"identifiantRoutage\",\n" +
        "      \"ordre\": \"ascendant\"\n" +
        "    }\n" +
        "  ],\n" +
        "  \"champs\": [\n" +
        "    \"siret\",\n" +
        "    \"typeIdentifiantRoutage\",\n" +
        "    \"libelleCodeRoutage\",\n" +
        "    \"identifiantRoutage\",\n" +
        "    \"gestionEngagementJuridique\",\n" +
        "    \"etatAdministratif\",\n" +
        "    \"adresse\",\n" +
        "    \"creePar\",\n" +
        "    \"masque\",\n" +
        "    \"idInstance\"\n" +
        "  ],\n" +
        "  \"inclure\": [\n" +
        "    \"siren\",\n" +
        "    \"siret\"\n" +
        "  ],\n" +
        "  \"limite\": 50,\n" +
        "  \"ignorer\": 0\n" +
        "}";

    public static final String SEARCH_ANNUAIRE_ROUTING_CODE_LIST_RESPONSE_EXAMPLE =
        "{\n" +
        "  \"recherche\": {\n" +
        "    \"filtres\": {\n" +
        "      \"identifiantRoutage\": {\n" +
        "        \"op\": \"contient\",\n" +
        "        \"valeur\": \"dcsc456sdcsdcs556\"\n" +
        "      },\n" +
        "      \"siret\": {\n" +
        "        \"op\": \"contient\",\n" +
        "        \"valeur\": \"70204275500000\"\n" +
        "      },\n" +
        "      \"libelleCodeRoutage\": {\n" +
        "        \"op\": \"contient\",\n" +
        "        \"valeur\": \"Libelle Code routage\"\n" +
        "      },\n" +
        "      \"etatAdministratif\": {\n" +
        "        \"op\": \"strict\",\n" +
        "        \"valeur\": \"A\"\n" +
        "      },\n" +
        "      \"lignesAdresse\": {\n" +
        "        \"op\": \"contient\",\n" +
        "        \"valeur\": \"16 BIS RUE HENRI BARBUSSE - CEDEX 1 - Bâtiment le Callipso\"\n" +
        "      },\n" +
        "      \"codePostal\": {\n" +
        "        \"op\": \"contient\",\n" +
        "        \"valeur\": \"38100\"\n" +
        "      },\n" +
        "      \"localite\": {\n" +
        "        \"op\": \"contient\",\n" +
        "        \"valeur\": \"Grenoble\"\n" +
        "      },\n" +
        "      \"historisation\": {\n" +
        "        \"dateObservation\": {\n" +
        "          \"op\": \"strict\",\n" +
        "          \"valeur\": \"2024-01-01\"\n" +
        "        },\n" +
        "        \"dateDebutRecherche\": {\n" +
        "          \"op\": \"strict\",\n" +
        "          \"valeur\": \"2024-01-01\"\n" +
        "        },\n" +
        "        \"dateFinRecherche\": {\n" +
        "          \"op\": \"strict\",\n" +
        "          \"valeur\": \"2024-02-01\"\n" +
        "        },\n" +
        "        \"creePar\": {\n" +
        "          \"op\": \"contient\",\n" +
        "          \"valeur\": \"duponta\"\n" +
        "        },\n" +
        "        \"modeAudit\": {\n" +
        "          \"op\": \"strict\",\n" +
        "          \"valeur\": true\n" +
        "        }\n" +
        "      }\n" +
        "    },\n" +
        "    \"tris\": [\n" +
        "      {\n" +
        "        \"champ\": \"siret\",\n" +
        "        \"ordre\": \"ascendant\"\n" +
        "      },\n" +
        "      {\n" +
        "        \"champ\": \"identifiantRoutage\",\n" +
        "        \"ordre\": \"ascendant\"\n" +
        "      }\n" +
        "    ],\n" +
        "    \"champs\": [\n" +
        "      \"siret\",\n" +
        "      \"typeIdentifiantRoutage\",\n" +
        "      \"libelleCodeRoutage\",\n" +
        "      \"identifiantRoutage\",\n" +
        "      \"gestionEngagementJuridique\",\n" +
        "      \"etatAdministratif\",\n" +
        "      \"adresse\",\n" +
        "      \"creePar\",\n" +
        "      \"masque\",\n" +
        "      \"idInstance\"\n" +
        "    ],\n" +
        "    \"inclure\": [\n" +
        "      \"siren\",\n" +
        "      \"siret\"\n" +
        "    ],\n" +
        "    \"limite\": 50,\n" +
        "    \"ignorer\": 20\n" +
        "  },\n" +
        "  \"nombre_total_resultats\": 1500,\n" +
        "  \"resultats\": [\n" +
        "    {\n" +
        "      \"identifiantRoutage\": \"dcsc456sdcsdcs556\",\n" +
        "      \"siret\": \"70204275500240\",\n" +
        "      \"typeIdentifiantRoutage\": \"0224\",\n" +
        "      \"libelleCodeRoutage\": \"Libelle Code routage\",\n" +
        "      \"gestionEngagementJuridique\": true,\n" +
        "      \"etatAdministratif\": \"A\",\n" +
        "      \"adresse\": {\n" +
        "        \"ligneAdresse1\": \"16 BIS RUE HENRI BARBUSSE\",\n" +
        "        \"ligneAdresse2\": \"CEDEX 1\",\n" +
        "        \"ligneAdresse3\": \"Bâtiment le Callipso\",\n" +
        "        \"codePostal\": \"38100\",\n" +
        "        \"subDivisionPays\": \"Bretagne\",\n" +
        "        \"localite\": \"Grenoble\",\n" +
        "        \"codePays\": \"FR\",\n" +
        "        \"libellePays\": \"France\"\n" +
        "      },\n" +
        "      \"historisation\": {\n" +
        "        \"dateDefinition\": \"2025-07-14T10:36:54.919Z\",\n" +
        "        \"dateDebutEffet\": \"2023-01-01\",\n" +
        "        \"creePar\": \"duponta\",\n" +
        "        \"masque\": true,\n" +
        "        \"idInstance\": 120\n" +
        "      },\n" +
        "      \"uniteLegale\": {\n" +
        "        \"siren\": \"702042755\",\n" +
        "        \"raisonSociale\": \"Boulangerie Pascale\",\n" +
        "        \"typeEntite\": \"Publique\",\n" +
        "        \"etatAdministratif\": \"A\",\n" +
        "        \"diffusible\": \"O\"\n" +
        "      },\n" +
        "      \"etablissement\": {\n" +
        "        \"siret\": \"70204275500240\",\n" +
        "        \"siren\": \"702042755\",\n" +
        "        \"denomination\": \"Boulangerie Pascale\",\n" +
        "        \"typeEtablissement\": \"P\",\n" +
        "        \"diffusible\": \"O\",\n" +
        "        \"etatAdministratif\": \"A\",\n" +
        "        \"adresse\": {\n" +
        "          \"ligneAdresse1\": \"16 BIS RUE HENRI BARBUSSE\",\n" +
        "          \"ligneAdresse2\": \"CEDEX 1\",\n" +
        "          \"ligneAdresse3\": \"Bâtiment le Callipso\",\n" +
        "          \"codePostal\": \"38100\",\n" +
        "          \"subDivisionPays\": \"Bretagne\",\n" +
        "          \"localite\": \"Grenoble\",\n" +
        "          \"codePays\": \"FR\",\n" +
        "          \"libellePays\": \"France\"\n" +
        "        },\n" +
        "        \"donneesB2gComplementaires\": {\n" +
        "          \"moa\": true,\n" +
        "          \"moaUniquement\": true,\n" +
        "          \"gestionStatutMiseEnPaiement\": true,\n" +
        "          \"gestionEngagementJuridique\": true,\n" +
        "          \"gestionEngagementJuridiqueOuService\": true,\n" +
        "          \"gestionCodeService\": true\n" +
        "        }\n" +
        "      }\n" +
        "    }\n" +
        "  ]\n" +
        "}";

    public static final String SEARCH_ANNUAIRE_ROUTING_CODE_RESPONSE_EXAMPLE =
        "{\n" +
        "  \"identifiantRoutage\": \"dcsc456sdcsdcs556\",\n" +
        "  \"siret\": \"70204275500240\",\n" +
        "  \"typeIdentifiantRoutage\": \"0224\",\n" +
        "  \"libelleCodeRoutage\": \"Libelle Code routage\",\n" +
        "  \"gestionEngagementJuridique\": true,\n" +
        "  \"etatAdministratif\": \"A\",\n" +
        "  \"adresse\": {\n" +
        "    \"ligneAdresse1\": \"16 BIS RUE HENRI BARBUSSE\",\n" +
        "    \"ligneAdresse2\": \"CEDEX 1\",\n" +
        "    \"ligneAdresse3\": \"Bâtiment le Callipso\",\n" +
        "    \"codePostal\": \"38100\",\n" +
        "    \"subDivisionPays\": \"Bretagne\",\n" +
        "    \"localite\": \"Grenoble\",\n" +
        "    \"codePays\": \"FR\",\n" +
        "    \"libellePays\": \"France\"\n" +
        "  },\n" +
        "  \"historisation\": {\n" +
        "    \"dateDefinition\": \"2025-07-14T17:41:01.740Z\",\n" +
        "    \"dateDebutEffet\": \"2023-01-01\",\n" +
        "    \"creePar\": \"duponta\",\n" +
        "    \"masque\": true,\n" +
        "    \"idInstance\": 120\n" +
        "  },\n" +
        "  \"uniteLegale\": {\n" +
        "    \"siren\": \"702042755\",\n" +
        "    \"raisonSociale\": \"Boulangerie Pascale\",\n" +
        "    \"typeEntite\": \"Publique\",\n" +
        "    \"etatAdministratif\": \"A\",\n" +
        "    \"diffusible\": \"O\"\n" +
        "  },\n" +
        "  \"etablissement\": {\n" +
        "    \"siret\": \"70204275500240\",\n" +
        "    \"siren\": \"702042755\",\n" +
        "    \"denomination\": \"Boulangerie Pascale\",\n" +
        "    \"typeEtablissement\": \"P\",\n" +
        "    \"diffusible\": \"O\",\n" +
        "    \"etatAdministratif\": \"A\",\n" +
        "    \"adresse\": {\n" +
        "      \"ligneAdresse1\": \"16 BIS RUE HENRI BARBUSSE\",\n" +
        "      \"ligneAdresse2\": \"CEDEX 1\",\n" +
        "      \"ligneAdresse3\": \"Bâtiment le Callipso\",\n" +
        "      \"codePostal\": \"38100\",\n" +
        "      \"subDivisionPays\": \"Bretagne\",\n" +
        "      \"localite\": \"Grenoble\",\n" +
        "      \"codePays\": \"FR\",\n" +
        "      \"libellePays\": \"France\"\n" +
        "    },\n" +
        "    \"donneesB2gComplementaires\": {\n" +
        "      \"moa\": true,\n" +
        "      \"moaUniquement\": true,\n" +
        "      \"gestionStatutMiseEnPaiement\": true,\n" +
        "      \"gestionEngagementJuridique\": true,\n" +
        "      \"gestionEngagementJuridiqueOuService\": true,\n" +
        "      \"gestionCodeService\": true\n" +
        "    }\n" +
        "  }\n" +
        "}";

    public static final String SEARCH_ANNUAIRE_ROUTING_CODE_BY_INSTANCE_ID_RESPONSE_EXAMPLE =
        "{\n" +
        "  \"identifiantRoutage\": \"dcsc456sdcsdcs556\",\n" +
        "  \"siret\": \"70204275500240\",\n" +
        "  \"typeIdentifiantRoutage\": \"0224\",\n" +
        "  \"libelleCodeRoutage\": \"Libelle Code routage\",\n" +
        "  \"gestionEngagementJuridique\": true,\n" +
        "  \"etatAdministratif\": \"A\",\n" +
        "  \"adresse\": {\n" +
        "    \"ligneAdresse1\": \"16 BIS RUE HENRI BARBUSSE\",\n" +
        "    \"ligneAdresse2\": \"CEDEX 1\",\n" +
        "    \"ligneAdresse3\": \"Bâtiment le Callipso\",\n" +
        "    \"codePostal\": \"38100\",\n" +
        "    \"subDivisionPays\": \"Bretagne\",\n" +
        "    \"localite\": \"Grenoble\",\n" +
        "    \"codePays\": \"FR\",\n" +
        "    \"libellePays\": \"France\"\n" +
        "  },\n" +
        "  \"historisation\": {\n" +
        "    \"dateDefinition\": \"2025-07-14T18:51:48.208Z\",\n" +
        "    \"dateDebutEffet\": \"2023-01-01\",\n" +
        "    \"creePar\": \"duponta\",\n" +
        "    \"masque\": true,\n" +
        "    \"idInstance\": 120\n" +
        "  }\n" +
        "}";
    public static final String PUT_ANNUAIRE_ROUTING_CODE_RESPONSE_EXAMPLE =
        "{\n" +
        "  \"idInstance\": 120,\n" +
        "  \"siret\": \"70204275500240\",\n" +
        "  \"identifiantRoutage\": \"dcsc456sdcsdcs556\"\n" +
        "}";
}
