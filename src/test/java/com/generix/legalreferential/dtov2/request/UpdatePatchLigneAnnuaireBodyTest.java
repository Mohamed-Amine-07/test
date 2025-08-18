package com.generix.legalreferential.dtov2.request;

import org.junit.jupiter.api.Test;
import org.openapitools.jackson.nullable.JsonNullable;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class UpdatePatchLigneAnnuaireBodyTest {

  @Test
  void testGettersSettersAndBuilder() {
    // Arrange
    LocalDate dateFin = LocalDate.of(2027, 7, 20);
    String matricule = "0145";

    // Act
    UpdatePatchLigneAnnuaireBody body1 = new UpdatePatchLigneAnnuaireBody()
        .dateFinEffet(dateFin)
        .matriculePlateforme(matricule);

    // Assert via getters
    assertThat(body1.getDateFinEffet()).isEqualTo(JsonNullable.of(dateFin));
    assertThat(body1.getMatriculePlateforme()).isEqualTo(matricule);

    // Test setters séparément
    UpdatePatchLigneAnnuaireBody body2 = new UpdatePatchLigneAnnuaireBody();
    body2.setDateFinEffet(JsonNullable.of(dateFin));
    body2.setMatriculePlateforme(matricule);

    // Equals et HashCode
    assertThat(body1).isEqualTo(body2);
    assertThat(body1.hashCode()).isEqualTo(body2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    UpdatePatchLigneAnnuaireBody body = new UpdatePatchLigneAnnuaireBody()
        .matriculePlateforme("0145");
    String toString = body.toString();
    assertThat(toString).contains("matriculePlateforme");
  }
}
