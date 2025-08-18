package com.generix.legalreferential.dtov2.request;

import org.junit.jupiter.api.Test;
import org.openapitools.jackson.nullable.JsonNullable;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class UpdatePutLigneAnnuaireBodyTest {

  @Test
  void testGettersSettersAndBuilder() {
    // Arrange
    LocalDate dateFin = LocalDate.of(2027, 7, 20);
    String matricule = "0145";

    // Act
    UpdatePutLigneAnnuaireBody body1 = new UpdatePutLigneAnnuaireBody()
        .dateFinEffet(dateFin)
        .matriculePlateforme(matricule);

    // Assert via getters
    assertThat(body1.getDateFinEffet()).isEqualTo(JsonNullable.of(dateFin));
    assertThat(body1.getMatriculePlateforme()).isEqualTo(matricule);

    // Test setters séparément
    UpdatePutLigneAnnuaireBody body2 = new UpdatePutLigneAnnuaireBody();
    body2.setDateFinEffet(JsonNullable.of(dateFin));
    body2.setMatriculePlateforme(matricule);

    // Equals et HashCode
    assertThat(body1).isEqualTo(body2);
    assertThat(body1.hashCode()).isEqualTo(body2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    UpdatePutLigneAnnuaireBody body = new UpdatePutLigneAnnuaireBody()
        .matriculePlateforme("0145");

    String toString = body.toString();

    assertThat(toString).contains("matriculePlateforme");
  }

  @Test
  void testEqualsAndHashCodeWithDifferentValues() {
    UpdatePutLigneAnnuaireBody body1 = new UpdatePutLigneAnnuaireBody()
        .matriculePlateforme("0145");

    UpdatePutLigneAnnuaireBody body2 = new UpdatePutLigneAnnuaireBody()
        .matriculePlateforme("9999");

    assertThat(body1).isNotEqualTo(body2);
    assertThat(body1.hashCode()).isNotEqualTo(body2.hashCode());
  }
}
