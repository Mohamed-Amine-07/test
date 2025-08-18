package com.generix.legalreferential.dtov2.request;

import com.generix.legalreferential.dtov2.annuaire.AdresseWrite;
import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UpdatePutCodeRoutageBodyTest {

  @Test
  void testGettersSettersAndBuilder() {
    // Arrange
    String typeIdentifiant = "0224";
    String libelle = "Libelle Code routage";
    EtatAdministratifCodeRoutage etat = EtatAdministratifCodeRoutage.A;
    AdresseWrite adresse = new AdresseWrite();

    // Act
    UpdatePutCodeRoutageBody body1 = new UpdatePutCodeRoutageBody()
        .typeIdentifiantRoutage(typeIdentifiant)
        .libelleCodeRoutage(libelle)
        .etatAdministratif(etat)
        .adresse(adresse);

    // Assert via getters
    assertThat(body1.getTypeIdentifiantRoutage()).isEqualTo(typeIdentifiant);
    assertThat(body1.getLibelleCodeRoutage()).isEqualTo(libelle);
    assertThat(body1.getEtatAdministratif()).isEqualTo(etat);
    assertThat(body1.getAdresse()).isEqualTo(adresse);

    // Test setters séparément
    UpdatePutCodeRoutageBody body2 = new UpdatePutCodeRoutageBody();
    body2.setTypeIdentifiantRoutage(typeIdentifiant);
    body2.setLibelleCodeRoutage(libelle);
    body2.setEtatAdministratif(etat);
    body2.setAdresse(adresse);

    // Equals et HashCode
    assertThat(body1).isEqualTo(body2);
    assertThat(body1.hashCode()).isEqualTo(body2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    UpdatePutCodeRoutageBody body = new UpdatePutCodeRoutageBody()
        .typeIdentifiantRoutage("0224")
        .libelleCodeRoutage("Libelle Code routage");

    String toString = body.toString();

    assertThat(toString).contains("typeIdentifiantRoutage");
    assertThat(toString).contains("libelleCodeRoutage");
  }
}
