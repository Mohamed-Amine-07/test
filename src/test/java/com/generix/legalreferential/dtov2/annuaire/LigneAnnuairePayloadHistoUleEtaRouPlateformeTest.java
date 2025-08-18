package com.generix.legalreferential.dtov2.annuaire;

import com.generix.legalreferential.dtov2.enumeration.StatutPlateforme;
import com.generix.legalreferential.dtov2.enumeration.TypePlateforme;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LigneAnnuairePayloadHistoUleEtaRouPlateformeTest {

  @Test
  void testGettersSettersAndBuilder() {
    TypePlateforme typePlateforme = TypePlateforme.PPF; // Exemple d'énumération
    StatutPlateforme statutPlateforme = StatutPlateforme.ACTIF; // Exemple d'énumération

    LigneAnnuairePayloadHistoUleEtaRouPlateforme plateforme1 =
        new LigneAnnuairePayloadHistoUleEtaRouPlateforme()
            .typePlateforme(typePlateforme)
            .matriculePlateforme("0145")
            .raisonSocialePlateforme("Raison Sociale Test")
            .nomCommercialPlateforme("Nom Commercial Test")
            .contactOuUrlPlateforme("contact@plateforme.test")
            .statutPlateforme(statutPlateforme);

    // Vérification des getters
    assertThat(plateforme1.getTypePlateforme()).isEqualTo(typePlateforme);
    assertThat(plateforme1.getMatriculePlateforme()).isEqualTo("0145");
    assertThat(plateforme1.getRaisonSocialePlateforme()).isEqualTo("Raison Sociale Test");
    assertThat(plateforme1.getNomCommercialPlateforme()).isEqualTo("Nom Commercial Test");
    assertThat(plateforme1.getContactOuUrlPlateforme()).isEqualTo("contact@plateforme.test");
    assertThat(plateforme1.getStatutPlateforme()).isEqualTo(statutPlateforme);

    // Vérification via setters classiques
    LigneAnnuairePayloadHistoUleEtaRouPlateforme plateforme2 = new LigneAnnuairePayloadHistoUleEtaRouPlateforme();
    plateforme2.setTypePlateforme(typePlateforme);
    plateforme2.setMatriculePlateforme("0145");
    plateforme2.setRaisonSocialePlateforme("Raison Sociale Test");
    plateforme2.setNomCommercialPlateforme("Nom Commercial Test");
    plateforme2.setContactOuUrlPlateforme("contact@plateforme.test");
    plateforme2.setStatutPlateforme(statutPlateforme);

    // Vérification equals & hashCode
    assertThat(plateforme1).isEqualTo(plateforme2);
    assertThat(plateforme1.hashCode()).isEqualTo(plateforme2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    LigneAnnuairePayloadHistoUleEtaRouPlateforme plateforme =
        new LigneAnnuairePayloadHistoUleEtaRouPlateforme()
            .matriculePlateforme("0145")
            .raisonSocialePlateforme("Raison Sociale Test");

    String toString = plateforme.toString();
    assertThat(toString).contains("matriculePlateforme");
    assertThat(toString).contains("raisonSocialePlateforme");
  }
}
