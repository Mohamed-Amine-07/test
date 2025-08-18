package com.generix.legalreferential.dtov2.annuaire;

import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CodeRoutagePayloadHistoUleEtaTest {

  @Test
  void testGettersSettersAndBuilder() {
    AdresseRead adresse = new AdresseRead().ligneAdresse1("16 BIS RUE HENRI BARBUSSE");
    HistorisationRead historisation = new HistorisationRead();
    UniteLegalePayloadIncluded uniteLegale = new UniteLegalePayloadIncluded();
    EtablissementPayloadIncluded etablissement = new EtablissementPayloadIncluded();

    CodeRoutagePayloadHistoUleEta c1 = new CodeRoutagePayloadHistoUleEta()
        .identifiantRoutage("dcsc456sdcsdcs556")
        .siret("70204275500240")
        .typeIdentifiantRoutage("0224")
        .libelleCodeRoutage("Libelle Code routage")
        .gestionEngagementJuridique(true)
        .etatAdministratif(EtatAdministratifCodeRoutage.A)
        .adresse(adresse)
        .historisation(historisation)
        .uniteLegale(uniteLegale)
        .etablissement(etablissement);

    assertThat(c1.getIdentifiantRoutage()).isEqualTo("dcsc456sdcsdcs556");
    assertThat(c1.getSiret()).isEqualTo("70204275500240");
    assertThat(c1.getTypeIdentifiantRoutage()).isEqualTo("0224");
    assertThat(c1.getLibelleCodeRoutage()).isEqualTo("Libelle Code routage");
    assertThat(c1.getGestionEngagementJuridique()).isTrue();
    assertThat(c1.getEtatAdministratif()).isEqualTo(EtatAdministratifCodeRoutage.A);
    assertThat(c1.getAdresse()).isEqualTo(adresse);
    assertThat(c1.getHistorisation()).isEqualTo(historisation);
    assertThat(c1.getUniteLegale()).isEqualTo(uniteLegale);
    assertThat(c1.getEtablissement()).isEqualTo(etablissement);

    // Test via setters standards
    CodeRoutagePayloadHistoUleEta c2 = new CodeRoutagePayloadHistoUleEta();
    c2.setIdentifiantRoutage("dcsc456sdcsdcs556");
    c2.setSiret("70204275500240");
    c2.setTypeIdentifiantRoutage("0224");
    c2.setLibelleCodeRoutage("Libelle Code routage");
    c2.setGestionEngagementJuridique(true);
    c2.setEtatAdministratif(EtatAdministratifCodeRoutage.A);
    c2.setAdresse(adresse);
    c2.setHistorisation(historisation);
    c2.setUniteLegale(uniteLegale);
    c2.setEtablissement(etablissement);

    assertThat(c1).isEqualTo(c2);
    assertThat(c1.hashCode()).isEqualTo(c2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    CodeRoutagePayloadHistoUleEta c = new CodeRoutagePayloadHistoUleEta()
        .identifiantRoutage("dcsc456sdcsdcs556")
        .siret("70204275500240");

    String toString = c.toString();
    assertThat(toString).contains("identifiantRoutage");
    assertThat(toString).contains("siret");
    assertThat(toString).contains("etablissement");
  }
}
