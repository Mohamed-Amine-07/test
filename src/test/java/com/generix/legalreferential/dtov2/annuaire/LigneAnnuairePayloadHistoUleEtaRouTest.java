package com.generix.legalreferential.dtov2.annuaire;

import org.junit.jupiter.api.Test;
import org.openapitools.jackson.nullable.JsonNullable;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class LigneAnnuairePayloadHistoUleEtaRouTest {

  @Test
  void testGettersSettersAndBuilder() {
    HistorisationRead historisation = new HistorisationRead().idInstance(120);
    LigneAnnuairePayloadHistoUleEtaRouCodeRoutage codeRoutage = new LigneAnnuairePayloadHistoUleEtaRouCodeRoutage();
    LigneAnnuairePayloadHistoUleEtaRouPlateforme plateforme = new LigneAnnuairePayloadHistoUleEtaRouPlateforme();
    UniteLegalePayloadIncluded uniteLegale = new UniteLegalePayloadIncluded().siren("702042755");
    EtablissementPayloadIncluded etablissement = new EtablissementPayloadIncluded().siret("70204275500240");

    LocalDate dateFinEffective = LocalDate.of(2025, 7, 25);
    LocalDate dateFinEffetValue = LocalDate.of(2027, 7, 20);

    LigneAnnuairePayloadHistoUleEtaRou ligne1 = new LigneAnnuairePayloadHistoUleEtaRou()
        .matriculePlateforme("0145")
        .identifiantRoutage("Routage123")
        .identifiantAdressage("Adressage789")
        .siren("702042755")
        .siret("70204275500240")
        .suffixeAdressage("SuffixeTest")
        .dateFinEffet(dateFinEffetValue)
        .dateFinEffective(dateFinEffective)
        .historisation(historisation)
        .codeRoutage(codeRoutage)
        .plateforme(plateforme)
        .uniteLegale(uniteLegale)
        .etablissement(etablissement);

    // Vérification via getters
    assertThat(ligne1.getMatriculePlateforme()).isEqualTo("0145");
    assertThat(ligne1.getIdentifiantRoutage()).isEqualTo("Routage123");
    assertThat(ligne1.getIdentifiantAdressage()).isEqualTo("Adressage789");
    assertThat(ligne1.getSiren()).isEqualTo("702042755");
    assertThat(ligne1.getSiret()).isEqualTo("70204275500240");
    assertThat(ligne1.getSuffixeAdressage()).isEqualTo("SuffixeTest");
    assertThat(ligne1.getDateFinEffet()).isEqualTo(JsonNullable.of(dateFinEffetValue));
    assertThat(ligne1.getDateFinEffective()).isEqualTo(dateFinEffective);
    assertThat(ligne1.getHistorisation()).isEqualTo(historisation);
    assertThat(ligne1.getCodeRoutage()).isEqualTo(codeRoutage);
    assertThat(ligne1.getPlateforme()).isEqualTo(plateforme);
    assertThat(ligne1.getUniteLegale()).isEqualTo(uniteLegale);
    assertThat(ligne1.getEtablissement()).isEqualTo(etablissement);

    // Vérification via setters classiques
    LigneAnnuairePayloadHistoUleEtaRou ligne2 = new LigneAnnuairePayloadHistoUleEtaRou();
    ligne2.setMatriculePlateforme("0145");
    ligne2.setIdentifiantRoutage("Routage123");
    ligne2.setIdentifiantAdressage("Adressage789");
    ligne2.setSiren("702042755");
    ligne2.setSiret("70204275500240");
    ligne2.setSuffixeAdressage("SuffixeTest");
    ligne2.setDateFinEffet(JsonNullable.of(dateFinEffetValue));
    ligne2.setDateFinEffective(dateFinEffective);
    ligne2.setHistorisation(historisation);
    ligne2.setCodeRoutage(codeRoutage);
    ligne2.setPlateforme(plateforme);
    ligne2.setUniteLegale(uniteLegale);
    ligne2.setEtablissement(etablissement);

    // Vérification equals & hashCode
    assertThat(ligne1).isEqualTo(ligne2);
    assertThat(ligne1.hashCode()).isEqualTo(ligne2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    LigneAnnuairePayloadHistoUleEtaRou ligne = new LigneAnnuairePayloadHistoUleEtaRou()
        .matriculePlateforme("0145")
        .siren("702042755");

    String toString = ligne.toString();
    assertThat(toString).contains("matriculePlateforme");
    assertThat(toString).contains("siren");
  }
}
