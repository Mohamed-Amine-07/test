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
}
