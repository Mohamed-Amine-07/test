package com.generix.legalreferential.dtov2.search;

import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import com.generix.legalreferential.dtov2.enumeration.OperateurStrict;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SearchCodeRoutageFiltresEtatAdministratifTest {

  @Test
  void testGettersAndSetters() {
    SearchCodeRoutageFiltresEtatAdministratif filtre = new SearchCodeRoutageFiltresEtatAdministratif();

    filtre.setOp(OperateurStrict.STRICT);
    filtre.setValeur(EtatAdministratifCodeRoutage.A);

    assertEquals(OperateurStrict.STRICT, filtre.getOp());
    assertEquals(EtatAdministratifCodeRoutage.A, filtre.getValeur());
  }

  @Test
  void testBuilderStyleMethods() {
    SearchCodeRoutageFiltresEtatAdministratif filtre = new SearchCodeRoutageFiltresEtatAdministratif()
        .op(OperateurStrict.STRICT)
        .valeur(EtatAdministratifCodeRoutage.F);

    assertEquals(OperateurStrict.STRICT, filtre.getOp());
    assertEquals(EtatAdministratifCodeRoutage.F, filtre.getValeur());
  }

  @Test
  void testEqualsAndHashCode() {
    SearchCodeRoutageFiltresEtatAdministratif f1 = new SearchCodeRoutageFiltresEtatAdministratif()
        .op(OperateurStrict.STRICT)
        .valeur(EtatAdministratifCodeRoutage.A);

    SearchCodeRoutageFiltresEtatAdministratif f2 = new SearchCodeRoutageFiltresEtatAdministratif()
        .op(OperateurStrict.STRICT)
        .valeur(EtatAdministratifCodeRoutage.A);

    SearchCodeRoutageFiltresEtatAdministratif f3 = new SearchCodeRoutageFiltresEtatAdministratif()
        .op(OperateurStrict.STRICT)
        .valeur(EtatAdministratifCodeRoutage.F);

    assertEquals(f1, f2);
    assertEquals(f1.hashCode(), f2.hashCode());
    assertNotEquals(f1, f3);
  }

  @Test
  void testToString() {
    SearchCodeRoutageFiltresEtatAdministratif filtre = new SearchCodeRoutageFiltresEtatAdministratif()
        .op(OperateurStrict.STRICT)
        .valeur(EtatAdministratifCodeRoutage.F);

    String toString = filtre.toString();
    assertTrue(toString.contains("SearchCodeRoutageFiltresEtatAdministratif"));
    assertTrue(toString.contains("op"));
    assertTrue(toString.contains("valeur"));
  }
}
