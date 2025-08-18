package com.generix.legalreferential.dtov2.annuaire;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class EtablissementPayloadHistoUleDonneesB2gComplementairesTest {

  @Test
  void testGettersSettersAndBuilder() {
    EtablissementPayloadHistoUleDonneesB2gComplementaires d1 =
        new EtablissementPayloadHistoUleDonneesB2gComplementaires()
            .moa(true)
            .moaUniquement(false)
            .gestionStatutMiseEnPaiement(true)
            .gestionEngagementJuridique(false)
            .gestionEngagementJuridiqueOuService(true)
            .gestionCodeService(false);

    assertThat(d1.getMoa()).isTrue();
    assertThat(d1.getMoaUniquement()).isFalse();
    assertThat(d1.getGestionStatutMiseEnPaiement()).isTrue();
    assertThat(d1.getGestionEngagementJuridique()).isFalse();
    assertThat(d1.getGestionEngagementJuridiqueOuService()).isTrue();
    assertThat(d1.getGestionCodeService()).isFalse();

    // Vérification avec setters classiques
    EtablissementPayloadHistoUleDonneesB2gComplementaires d2 =
        new EtablissementPayloadHistoUleDonneesB2gComplementaires();
    d2.setMoa(true);
    d2.setMoaUniquement(false);
    d2.setGestionStatutMiseEnPaiement(true);
    d2.setGestionEngagementJuridique(false);
    d2.setGestionEngagementJuridiqueOuService(true);
    d2.setGestionCodeService(false);

    assertThat(d1).isEqualTo(d2);
    assertThat(d1.hashCode()).isEqualTo(d2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    EtablissementPayloadHistoUleDonneesB2gComplementaires d =
        new EtablissementPayloadHistoUleDonneesB2gComplementaires().moa(true);

    String toString = d.toString();
    assertThat(toString).contains("moa");
    assertThat(toString).contains("gestionCodeService");
  }
}
