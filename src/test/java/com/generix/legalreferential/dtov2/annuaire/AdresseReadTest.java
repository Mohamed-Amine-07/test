package com.generix.legalreferential.dtov2.annuaire;

import org.junit.jupiter.api.Test;
import org.openapitools.jackson.nullable.JsonNullable;

import static org.assertj.core.api.Assertions.assertThat;

class AdresseReadTest {

  @Test
  void testGettersAndSetters() {
    AdresseRead adresse = new AdresseRead();

    adresse.setLigneAdresse1(JsonNullable.of("16 BIS RUE HENRI BARBUSSE"));
    adresse.setLigneAdresse2(JsonNullable.of("CEDEX 1"));
    adresse.setLigneAdresse3(JsonNullable.of("Bâtiment le Callipso"));
    adresse.setCodePostal(JsonNullable.of("38100"));
    adresse.setSubDivisionPays(JsonNullable.of("Bretagne"));
    adresse.setLocalite(JsonNullable.of("Grenoble"));
    adresse.setCodePays(JsonNullable.of("FR"));
    adresse.setLibellePays("France");

    assertThat(adresse.getLigneAdresse1()).isEqualTo(JsonNullable.of("16 BIS RUE HENRI BARBUSSE"));
    assertThat(adresse.getLigneAdresse2()).isEqualTo(JsonNullable.of("CEDEX 1"));
    assertThat(adresse.getLigneAdresse3()).isEqualTo(JsonNullable.of("Bâtiment le Callipso"));
    assertThat(adresse.getCodePostal()).isEqualTo(JsonNullable.of("38100"));
    assertThat(adresse.getSubDivisionPays()).isEqualTo(JsonNullable.of("Bretagne"));
    assertThat(adresse.getLocalite()).isEqualTo(JsonNullable.of("Grenoble"));
    assertThat(adresse.getCodePays()).isEqualTo(JsonNullable.of("FR"));
    assertThat(adresse.getLibellePays()).isEqualTo("France");
  }

  @Test
  void testBuilderMethods() {
    AdresseRead adresse = new AdresseRead()
        .ligneAdresse1("16 BIS RUE HENRI BARBUSSE")
        .ligneAdresse2("CEDEX 1")
        .ligneAdresse3("Bâtiment le Callipso")
        .codePostal("38100")
        .subDivisionPays("Bretagne")
        .localite("Grenoble")
        .codePays("FR")
        .libellePays("France");

    assertThat(adresse.getLigneAdresse1()).isEqualTo(JsonNullable.of("16 BIS RUE HENRI BARBUSSE"));
    assertThat(adresse.getLigneAdresse2()).isEqualTo(JsonNullable.of("CEDEX 1"));
    assertThat(adresse.getLigneAdresse3()).isEqualTo(JsonNullable.of("Bâtiment le Callipso"));
    assertThat(adresse.getCodePostal()).isEqualTo(JsonNullable.of("38100"));
    assertThat(adresse.getSubDivisionPays()).isEqualTo(JsonNullable.of("Bretagne"));
    assertThat(adresse.getLocalite()).isEqualTo(JsonNullable.of("Grenoble"));
    assertThat(adresse.getCodePays()).isEqualTo(JsonNullable.of("FR"));
    assertThat(adresse.getLibellePays()).isEqualTo("France");
  }

  @Test
  void testEqualsAndHashCode() {
    AdresseRead adresse1 = new AdresseRead()
        .ligneAdresse1("16 BIS RUE HENRI BARBUSSE")
        .ligneAdresse2("CEDEX 1")
        .ligneAdresse3("Bâtiment le Callipso")
        .codePostal("38100")
        .subDivisionPays("Bretagne")
        .localite("Grenoble")
        .codePays("FR")
        .libellePays("France");

    AdresseRead adresse2 = new AdresseRead()
        .ligneAdresse1("16 BIS RUE HENRI BARBUSSE")
        .ligneAdresse2("CEDEX 1")
        .ligneAdresse3("Bâtiment le Callipso")
        .codePostal("38100")
        .subDivisionPays("Bretagne")
        .localite("Grenoble")
        .codePays("FR")
        .libellePays("France");

    assertThat(adresse1).isEqualTo(adresse2);
    assertThat(adresse1.hashCode()).isEqualTo(adresse2.hashCode());
  }

  @Test
  void testNotEquals() {
    AdresseRead adresse1 = new AdresseRead().ligneAdresse1("Rue A");
    AdresseRead adresse2 = new AdresseRead().ligneAdresse1("Rue B");

    assertThat(adresse1).isNotEqualTo(adresse2);
  }

  @Test
  void testToStringContainsAllFields() {
    AdresseRead adresse = new AdresseRead()
        .ligneAdresse1("16 BIS RUE HENRI BARBUSSE")
        .ligneAdresse2("CEDEX 1")
        .ligneAdresse3("Bâtiment le Callipso")
        .codePostal("38100")
        .subDivisionPays("Bretagne")
        .localite("Grenoble")
        .codePays("FR")
        .libellePays("France");

    String toStringResult = adresse.toString();
    assertThat(toStringResult).contains("ligneAdresse1");
    assertThat(toStringResult).contains("ligneAdresse2");
    assertThat(toStringResult).contains("codePostal");
    assertThat(toStringResult).contains("libellePays");
  }

  @Test
  void testDefaultValuesAreUndefined() {
    AdresseRead adresse = new AdresseRead();
    assertThat(adresse.getLigneAdresse1().isPresent()).isFalse();
    assertThat(adresse.getLigneAdresse2().isPresent()).isFalse();
    assertThat(adresse.getLigneAdresse3().isPresent()).isFalse();
    assertThat(adresse.getCodePostal().isPresent()).isFalse();
    assertThat(adresse.getSubDivisionPays().isPresent()).isFalse();
    assertThat(adresse.getLocalite().isPresent()).isFalse();
    assertThat(adresse.getCodePays().isPresent()).isFalse();
    assertThat(adresse.getLibellePays()).isNull();
  }
}
