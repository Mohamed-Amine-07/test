package com.generix.legalreferential.dtov2.request;

import com.generix.legalreferential.dtov2.annuaire.AdresseWrite;
import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import com.generix.legalreferential.dtov2.enumeration.NatureEtablissement;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CreateCodeRoutageBodyTest {

  @Test
  void testGettersSettersAndBuilder() {
    // Arrange
    NatureEtablissement natureEtablissement = NatureEtablissement.PRIV_;
    EtatAdministratifCodeRoutage etatAdministratif = EtatAdministratifCodeRoutage.A;
    AdresseWrite adresse = new AdresseWrite(); // objet vide pour test

    // Act
    CreateCodeRoutageBody body1 = new CreateCodeRoutageBody()
        .natureEtablissement(natureEtablissement)
        .identifiantRoutage("dcsc456sdcsdcs556")
        .siret("70204275500240")
        .typeIdentifiantRoutage("0224")
        .libelleCodeRoutage("Libelle Code routage")
        .gestionEngagementJuridique(true)
        .etatAdministratif(etatAdministratif)
        .adresse(adresse);

    // Assert (vérification getters)
    assertThat(body1.getNatureEtablissement()).isEqualTo(natureEtablissement);
    assertThat(body1.getIdentifiantRoutage()).isEqualTo("dcsc456sdcsdcs556");
    assertThat(body1.getSiret()).isEqualTo("70204275500240");
    assertThat(body1.getTypeIdentifiantRoutage()).isEqualTo("0224");
    assertThat(body1.getLibelleCodeRoutage()).isEqualTo("Libelle Code routage");
    assertThat(body1.getGestionEngagementJuridique()).isTrue();
    assertThat(body1.getEtatAdministratif()).isEqualTo(etatAdministratif);
    assertThat(body1.getAdresse()).isEqualTo(adresse);

    // Vérification via setters classiques
    CreateCodeRoutageBody body2 = new CreateCodeRoutageBody();
    body2.setNatureEtablissement(natureEtablissement);
    body2.setIdentifiantRoutage("dcsc456sdcsdcs556");
    body2.setSiret("70204275500240");
    body2.setTypeIdentifiantRoutage("0224");
    body2.setLibelleCodeRoutage("Libelle Code routage");
    body2.setGestionEngagementJuridique(true);
    body2.setEtatAdministratif(etatAdministratif);
    body2.setAdresse(adresse);

    // Equals et HashCode
    assertThat(body1).isEqualTo(body2);
    assertThat(body1.hashCode()).isEqualTo(body2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    CreateCodeRoutageBody body = new CreateCodeRoutageBody()
        .identifiantRoutage("dcsc456sdcsdcs556")
        .siret("70204275500240")
        .libelleCodeRoutage("Libelle Code routage");

    String toString = body.toString();
    assertThat(toString).contains("identifiantRoutage");
    assertThat(toString).contains("siret");
    assertThat(toString).contains("libelleCodeRoutage");
  }
}
