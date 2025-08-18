package com.generix.legalreferential.dtov2.annuaire;

import com.generix.legalreferential.dtov2.enumeration.*;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class EtablissementPayloadIncludedTest {

  @Test
  void testGettersSettersAndBuilder() {
    AdresseRead adresse = new AdresseRead().ligneAdresse1("16 BIS RUE HENRI BARBUSSE");
    EtablissementPayloadHistoUleDonneesB2gComplementaires donnees =
        new EtablissementPayloadHistoUleDonneesB2gComplementaires().moa(true);

    EtablissementPayloadIncluded e1 = new EtablissementPayloadIncluded()
        .siret("70204275500240")
        .siren("702042755")
        .denomination("Boulangerie Pascale")
        .typeEtablissement(TypeEtablissement.S)
        .diffusible(StatutDiffusion.P)
        .etatAdministratif(EtatAdministratifEtablissement.A)
        .adresse(adresse)
        .donneesB2gComplementaires(donnees);

    assertThat(e1.getSiret()).isEqualTo("70204275500240");
    assertThat(e1.getSiren()).isEqualTo("702042755");
    assertThat(e1.getDenomination()).isEqualTo("Boulangerie Pascale");
    assertThat(e1.getTypeEtablissement()).isEqualTo(TypeEtablissement.S);
    assertThat(e1.getDiffusible()).isEqualTo(StatutDiffusion.P);
    assertThat(e1.getEtatAdministratif()).isEqualTo(EtatAdministratifEtablissement.A);
    assertThat(e1.getAdresse()).isEqualTo(adresse);
    assertThat(e1.getDonneesB2gComplementaires()).isEqualTo(donnees);

    // Vérification via setters classiques
    EtablissementPayloadIncluded e2 = new EtablissementPayloadIncluded();
    e2.setSiret("70204275500240");
    e2.setSiren("702042755");
    e2.setDenomination("Boulangerie Pascale");
    e2.setTypeEtablissement(TypeEtablissement.S);
    e2.setDiffusible(StatutDiffusion.P);
    e2.setEtatAdministratif(EtatAdministratifEtablissement.A);
    e2.setAdresse(adresse);
    e2.setDonneesB2gComplementaires(donnees);

    assertThat(e1).isEqualTo(e2);
    assertThat(e1.hashCode()).isEqualTo(e2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    EtablissementPayloadIncluded e = new EtablissementPayloadIncluded()
        .siret("70204275500240")
        .denomination("Boulangerie Pascale");

    String toString = e.toString();
    assertThat(toString).contains("siret");
    assertThat(toString).contains("denomination");
    assertThat(toString).contains("donneesB2gComplementaires");
  }
}
