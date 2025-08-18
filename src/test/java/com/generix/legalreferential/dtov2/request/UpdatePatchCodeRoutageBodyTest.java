package com.generix.legalreferential.dtov2.request;

import com.generix.legalreferential.dtov2.annuaire.AdresseWrite;
import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UpdatePatchCodeRoutageBodyTest {

  @Test
  void testGettersSettersAndBuilder() {
    // Arrange
    EtatAdministratifCodeRoutage etatAdministratif = EtatAdministratifCodeRoutage.A;
    AdresseWrite adresse = new AdresseWrite();

    // Act
    UpdatePatchCodeRoutageBody body1 = new UpdatePatchCodeRoutageBody()
        .typeIdentifiantRoutage("0224")
        .libelleCodeRoutage("Libelle Code routage")
        .etatAdministratif(etatAdministratif)
        .adresse(adresse);

    // Assert (vérification getters)
    assertThat(body1.getTypeIdentifiantRoutage()).isEqualTo("0224");
    assertThat(body1.getLibelleCodeRoutage()).isEqualTo("Libelle Code routage");
    assertThat(body1.getEtatAdministratif()).isEqualTo(etatAdministratif);
    assertThat(body1.getAdresse()).isEqualTo(adresse);

    // Vérification via setters classiques
    UpdatePatchCodeRoutageBody body2 = new UpdatePatchCodeRoutageBody();
    body2.setTypeIdentifiantRoutage("0224");
    body2.setLibelleCodeRoutage("Libelle Code routage");
    body2.setEtatAdministratif(etatAdministratif);
    body2.setAdresse(adresse);

    // Equals et HashCode
    assertThat(body1).isEqualTo(body2);
    assertThat(body1.hashCode()).isEqualTo(body2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    UpdatePatchCodeRoutageBody body = new UpdatePatchCodeRoutageBody()
        .typeIdentifiantRoutage("0224")
        .libelleCodeRoutage("Libelle Code routage");

    String toString = body.toString();
    assertThat(toString).contains("typeIdentifiantRoutage");
    assertThat(toString).contains("libelleCodeRoutage");
  }
}
