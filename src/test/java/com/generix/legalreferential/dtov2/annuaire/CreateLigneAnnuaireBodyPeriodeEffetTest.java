package com.generix.legalreferential.dtov2.annuaire;

import org.junit.jupiter.api.Test;
import org.openapitools.jackson.nullable.JsonNullable;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class CreateLigneAnnuaireBodyPeriodeEffetTest {

  @Test
  void testGettersSettersAndBuilder() {
    LocalDate debut = LocalDate.of(2025, 7, 25);
    LocalDate fin = LocalDate.of(2027, 7, 20);

    // Utilisation des setters et des méthodes builder
    CreateLigneAnnuaireBodyPeriodeEffet periode1 = new CreateLigneAnnuaireBodyPeriodeEffet()
        .dateDebutEffet(debut)
        .dateFinEffet(fin);

    assertThat(periode1.getDateDebutEffet()).isEqualTo(debut);
    assertThat(periode1.getDateFinEffet()).isEqualTo(JsonNullable.of(fin));

    // Test avec les setters directs
    CreateLigneAnnuaireBodyPeriodeEffet periode2 = new CreateLigneAnnuaireBodyPeriodeEffet();
    periode2.setDateDebutEffet(debut);
    periode2.setDateFinEffet(JsonNullable.of(fin));

    assertThat(periode1).isEqualTo(periode2);
    assertThat(periode1.hashCode()).isEqualTo(periode2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    CreateLigneAnnuaireBodyPeriodeEffet periode = new CreateLigneAnnuaireBodyPeriodeEffet()
        .dateDebutEffet(LocalDate.now())
        .dateFinEffet(LocalDate.now().plusDays(10));

    String toString = periode.toString();
    assertThat(toString).contains("dateDebutEffet");
    assertThat(toString).contains("dateFinEffet");
  }
}
