package com.generix.legalreferential.dtov2.annuaire;

import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifUniteLegale;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
import com.generix.legalreferential.dtov2.enumeration.TypeEntite;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UniteLegalePayloadHistoTest {

  @Test
  void testGettersSettersAndBuilder() {
    TypeEntite typeEntite = TypeEntite.PUBLIQUE;
    EtatAdministratifUniteLegale etatAdministratif = EtatAdministratifUniteLegale.A; // Exemple d'énumération
    StatutDiffusion statutDiffusion = StatutDiffusion.P;

    HistorisationRead historisation = new HistorisationRead().idInstance(123);

    UniteLegalePayloadHisto unite1 = new UniteLegalePayloadHisto()
        .siren("702042755")
        .raisonSociale("Boulangerie Pascale")
        .typeEntite(typeEntite)
        .etatAdministratif(etatAdministratif)
        .diffusible(statutDiffusion)
        .historisation(historisation);

    // Vérification des getters
    assertThat(unite1.getSiren()).isEqualTo("702042755");
    assertThat(unite1.getRaisonSociale()).isEqualTo("Boulangerie Pascale");
    assertThat(unite1.getTypeEntite()).isEqualTo(typeEntite);
    assertThat(unite1.getEtatAdministratif()).isEqualTo(etatAdministratif);
    assertThat(unite1.getDiffusible()).isEqualTo(statutDiffusion);
    assertThat(unite1.getHistorisation()).isEqualTo(historisation);

    // Vérification via setters classiques
    UniteLegalePayloadHisto unite2 = new UniteLegalePayloadHisto();
    unite2.setSiren("702042755");
    unite2.setRaisonSociale("Boulangerie Pascale");
    unite2.setTypeEntite(typeEntite);
    unite2.setEtatAdministratif(etatAdministratif);
    unite2.setDiffusible(statutDiffusion);
    unite2.setHistorisation(historisation);

    // Vérification equals & hashCode
    assertThat(unite1).isEqualTo(unite2);
    assertThat(unite1.hashCode()).isEqualTo(unite2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    UniteLegalePayloadHisto unite = new UniteLegalePayloadHisto()
        .siren("702042755")
        .raisonSociale("Boulangerie Pascale");

    String toString = unite.toString();
    assertThat(toString).contains("siren");
    assertThat(toString).contains("raisonSociale");
  }
}
