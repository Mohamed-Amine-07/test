package com.generix.legalreferential.dtov2.annuaire;

import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifUniteLegale;
import com.generix.legalreferential.dtov2.enumeration.StatutDiffusion;
import com.generix.legalreferential.dtov2.enumeration.TypeEntite;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UniteLegalePayloadIncludedTest {

  @Test
  void testGettersSettersAndBuilder() {
    // Arrange
    TypeEntite typeEntite = TypeEntite.PRIV_E_ASSUJETTIE;
    EtatAdministratifUniteLegale etatAdministratif = EtatAdministratifUniteLegale.A;
    StatutDiffusion statutDiffusion = StatutDiffusion.O;

    // Act
    UniteLegalePayloadIncluded unite1 = new UniteLegalePayloadIncluded()
        .siren("702042755")
        .raisonSociale("Boulangerie Pascale")
        .typeEntite(typeEntite)
        .etatAdministratif(etatAdministratif)
        .diffusible(statutDiffusion);

    // Assert Getters
    assertThat(unite1.getSiren()).isEqualTo("702042755");
    assertThat(unite1.getRaisonSociale()).isEqualTo("Boulangerie Pascale");
    assertThat(unite1.getTypeEntite()).isEqualTo(typeEntite);
    assertThat(unite1.getEtatAdministratif()).isEqualTo(etatAdministratif);
    assertThat(unite1.getDiffusible()).isEqualTo(statutDiffusion);

    // Vérification via setters classiques
    UniteLegalePayloadIncluded unite2 = new UniteLegalePayloadIncluded();
    unite2.setSiren("702042755");
    unite2.setRaisonSociale("Boulangerie Pascale");
    unite2.setTypeEntite(typeEntite);
    unite2.setEtatAdministratif(etatAdministratif);
    unite2.setDiffusible(statutDiffusion);

    // Equals et HashCode
    assertThat(unite1).isEqualTo(unite2);
    assertThat(unite1.hashCode()).isEqualTo(unite2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    UniteLegalePayloadIncluded unite = new UniteLegalePayloadIncluded()
        .siren("702042755")
        .raisonSociale("Boulangerie Pascale");

    String toString = unite.toString();
    assertThat(toString).contains("siren");
    assertThat(toString).contains("raisonSociale");
  }
}
