package com.generix.legalreferential.dtov2.annuaire;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CreateLigneAnnuaireBodyInformationAdressageTest {

  @Test
  void testGettersSettersAndBuilder() {
    CreateLigneAnnuaireBodyInformationAdressage info1 = new CreateLigneAnnuaireBodyInformationAdressage()
        .siren("702042755")
        .siret("70204275500240")
        .identifiantRoutage("dcsc456sdcsdcs556")
        .suffixeAdressage("SUFFIXE123")
        .matriculePlateforme("0145");

    assertThat(info1.getSiren()).isEqualTo("702042755");
    assertThat(info1.getSiret()).isEqualTo("70204275500240");
    assertThat(info1.getIdentifiantRoutage()).isEqualTo("dcsc456sdcsdcs556");
    assertThat(info1.getSuffixeAdressage()).isEqualTo("SUFFIXE123");
    assertThat(info1.getMatriculePlateforme()).isEqualTo("0145");

    // Vérification via setters standards
    CreateLigneAnnuaireBodyInformationAdressage info2 = new CreateLigneAnnuaireBodyInformationAdressage();
    info2.setSiren("702042755");
    info2.setSiret("70204275500240");
    info2.setIdentifiantRoutage("dcsc456sdcsdcs556");
    info2.setSuffixeAdressage("SUFFIXE123");
    info2.setMatriculePlateforme("0145");

    assertThat(info1).isEqualTo(info2);
    assertThat(info1.hashCode()).isEqualTo(info2.hashCode());
  }

  @Test
  void testToStringContainsFields() {
    CreateLigneAnnuaireBodyInformationAdressage info = new CreateLigneAnnuaireBodyInformationAdressage()
        .siren("702042755")
        .matriculePlateforme("0145");

    String toString = info.toString();
    assertThat(toString).contains("siren");
    assertThat(toString).contains("matriculePlateforme");
  }
}
