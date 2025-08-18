package com.generix.legalreferential.dtov2.annuaire;

import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LigneAnnuairePayloadHistoUleEtaRouCodeRoutageTest {

  @Test
  void testGettersSettersAndBuilder() {
    AdresseRead adresse = new AdresseRead().ligneAdresse1("Test Adresse");
    EtatAdministratifCodeRoutage etatAdministratif = EtatAdministratifCodeRoutage.A;

    LigneAnnuairePayloadHistoUleEtaRouCodeRoutage codeRoutage1 =
        new LigneAnnuairePayloadHistoUleEtaRouCodeRoutage()
            .identifiantRoutage("Routage123")
            .typeIdentifiantRoutage("0224")
            .libelleCodeRoutage("Libelle Code routage")
            .gestionEngagementJuridique(true)
            .etatAdministratif(etatAdministratif)
            .adresse(adresse);

    // Vérification via getters
    assertThat(codeRoutage1.getIdentifiantRoutage()).isEqualTo("Routage123");
    assertThat(codeRoutage1.getTypeIdentifiantRoutage()).isEqualTo("0224");
    assertThat(codeRoutage1.getLibelleCodeRoutage()).isEqualTo("Libelle Code routage");
    assertThat(codeRoutage1.getGestionEngagementJuridique()).isTrue();
    assertThat(codeRoutage1.getEtatAdministratif()).isEqualTo(etatAdministratif);
    assertThat(codeRoutage1.getAdresse()).isEqualTo(adresse);

    // Vérification via setters classiques
    LigneAnnuairePayloadHistoUleEtaRouCodeRoutage codeRoutage2 = new LigneAnnuairePayloadHistoUleEtaRouCodeRoutage();
    codeRoutage2.setIdentifiantRoutage("Routage123");
    codeRoutage2.setTypeIdentifiantRoutage("0224");
    codeRoutage2.setLibelleCodeRoutage("Libelle Code routage");
    codeRoutage2.setGestionEngagementJuridique(true);
    codeRoutage2.setEtatAdministratif(etatAdministratif);
    codeRoutage2.setAdresse(adresse);

    // Vérification equals & hashCode
    assertThat(codeRoutage1).isEqualTo(codeRoutage2);
    assertThat(codeRoutage1.hashCode()).isEqualTo(codeRoutage2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    LigneAnnuairePayloadHistoUleEtaRouCodeRoutage codeRoutage =
        new LigneAnnuairePayloadHistoUleEtaRouCodeRoutage()
            .identifiantRoutage("Routage123")
            .libelleCodeRoutage("LibelleTest");

    String toString = codeRoutage.toString();
    assertThat(toString).contains("identifiantRoutage");
    assertThat(toString).contains("libelleCodeRoutage");
  }
}
