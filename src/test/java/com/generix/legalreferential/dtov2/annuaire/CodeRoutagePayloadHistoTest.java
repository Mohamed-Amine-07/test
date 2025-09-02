package com.generix.legalreferential.dtov2.annuaire;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import com.generix.legalreferential.web.rest.errors.InvalidEnumValueException;
import org.junit.jupiter.api.Test;

class CodeRoutagePayloadHistoTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void testGettersAndSetters() {
        AdresseRead adresse = new AdresseRead().ligneAdresse1("16 BIS RUE HENRI BARBUSSE");
        HistorisationRead historisation = new HistorisationRead();
        EtatAdministratifCodeRoutage etat = EtatAdministratifCodeRoutage.A;

        CodeRoutagePayloadHisto payload = new CodeRoutagePayloadHisto();
        payload.setIdentifiantRoutage("dcsc456sdcsdcs556");
        payload.setSiret("70204275500240");
        payload.setTypeIdentifiantRoutage("0224");
        payload.setLibelleCodeRoutage("Libelle Code routage");
        payload.setGestionEngagementJuridique(true);
        payload.setEtatAdministratif(etat);
        payload.setAdresse(adresse);
        payload.setHistorisation(historisation);

        assertThat(payload.getIdentifiantRoutage()).isEqualTo("dcsc456sdcsdcs556");
        assertThat(payload.getSiret()).isEqualTo("70204275500240");
        assertThat(payload.getTypeIdentifiantRoutage()).isEqualTo("0224");
        assertThat(payload.getLibelleCodeRoutage()).isEqualTo("Libelle Code routage");
        assertThat(payload.getGestionEngagementJuridique()).isTrue();
        assertThat(payload.getEtatAdministratif()).isEqualTo(EtatAdministratifCodeRoutage.A);
        assertThat(payload.getAdresse()).isEqualTo(adresse);
        assertThat(payload.getHistorisation()).isEqualTo(historisation);
    }

    @Test
    void testBuilderMethods() {
        AdresseRead adresse = new AdresseRead().ligneAdresse1("16 BIS RUE HENRI BARBUSSE");
        HistorisationRead historisation = new HistorisationRead();

        CodeRoutagePayloadHisto payload = new CodeRoutagePayloadHisto()
            .identifiantRoutage("id1")
            .siret("70204275500240")
            .typeIdentifiantRoutage("0224")
            .libelleCodeRoutage("Libelle Code routage")
            .gestionEngagementJuridique(false)
            .etatAdministratif(EtatAdministratifCodeRoutage.F)
            .adresse(adresse)
            .historisation(historisation);

        assertThat(payload.getEtatAdministratif()).isEqualTo(EtatAdministratifCodeRoutage.F);
        assertThat(payload.getAdresse()).isEqualTo(adresse);
        assertThat(payload.getHistorisation()).isEqualTo(historisation);
    }

    @Test
    void testEqualsAndHashCode() {
        AdresseRead adresse = new AdresseRead().ligneAdresse1("Rue A");
        HistorisationRead historisation = new HistorisationRead();

        CodeRoutagePayloadHisto payload1 = new CodeRoutagePayloadHisto()
            .identifiantRoutage("id1")
            .siret("70204275500240")
            .typeIdentifiantRoutage("0224")
            .libelleCodeRoutage("Libelle")
            .gestionEngagementJuridique(true)
            .etatAdministratif(EtatAdministratifCodeRoutage.A)
            .adresse(adresse)
            .historisation(historisation);

        CodeRoutagePayloadHisto payload2 = new CodeRoutagePayloadHisto()
            .identifiantRoutage("id1")
            .siret("70204275500240")
            .typeIdentifiantRoutage("0224")
            .libelleCodeRoutage("Libelle")
            .gestionEngagementJuridique(true)
            .etatAdministratif(EtatAdministratifCodeRoutage.A)
            .adresse(adresse)
            .historisation(historisation);

        assertThat(payload1).isEqualTo(payload2);
        assertThat(payload1.hashCode()).isEqualTo(payload2.hashCode());
    }

    @Test
    void testNotEquals() {
        CodeRoutagePayloadHisto payload1 = new CodeRoutagePayloadHisto().identifiantRoutage("id1");
        CodeRoutagePayloadHisto payload2 = new CodeRoutagePayloadHisto().identifiantRoutage("id2");
        assertThat(payload1).isNotEqualTo(payload2);
    }

    @Test
    void testToStringContainsAllFields() {
        CodeRoutagePayloadHisto payload = new CodeRoutagePayloadHisto()
            .identifiantRoutage("id1")
            .siret("70204275500240")
            .typeIdentifiantRoutage("0224")
            .libelleCodeRoutage("Libelle Code routage")
            .gestionEngagementJuridique(true)
            .etatAdministratif(EtatAdministratifCodeRoutage.A);

        String result = payload.toString();
        assertThat(result).contains("identifiantRoutage");
        assertThat(result).contains("siret");
        assertThat(result).contains("etatAdministratif");
    }

    /* ==== ✅ TESTS SPÉCIFIQUES A L'ENUM EtatAdministratifCodeRoutage ==== */

    @Test
    void testEnumGetValueAndToString() {
        assertThat(EtatAdministratifCodeRoutage.A.getValue()).isEqualTo("A");
        assertThat(EtatAdministratifCodeRoutage.F.toString()).isEqualTo("F");
    }

    @Test
    void testEnumFromValueValid() throws InvalidFormatException {
        assertThat(EtatAdministratifCodeRoutage.fromValue("A")).isEqualTo(EtatAdministratifCodeRoutage.A);
        assertThat(EtatAdministratifCodeRoutage.fromValue("F")).isEqualTo(EtatAdministratifCodeRoutage.F);
    }

    @Test
    void testEnumFromValueInvalidThrowsException() {
        assertThrows(InvalidEnumValueException.class, () -> EtatAdministratifCodeRoutage.fromValue("X"));
    }

    /* ==== ✅ TESTS DE SÉRIALISATION/DÉSÉRIALISATION JACKSON ==== */

    @Test
    void testJacksonSerializationAndDeserialization() throws Exception {
        CodeRoutagePayloadHisto payload = new CodeRoutagePayloadHisto()
            .identifiantRoutage("id1")
            .etatAdministratif(EtatAdministratifCodeRoutage.A);

        String json = objectMapper.writeValueAsString(payload);
        assertThat(json).contains("\"etatAdministratif\":\"A\"");

        CodeRoutagePayloadHisto deserialized = objectMapper.readValue(json, CodeRoutagePayloadHisto.class);
        assertThat(deserialized.getEtatAdministratif()).isEqualTo(EtatAdministratifCodeRoutage.A);
    }
}
