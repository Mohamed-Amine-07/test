package com.generix.legalreferential.dtov2.search;

import com.generix.legalreferential.dtov2.enumeration.OperateurContient;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SearchCodeRoutageFiltresLibelleCodeRoutageTest {

  @Test
  void testGettersAndSetters() {
    SearchCodeRoutageFiltresLibelleCodeRoutage filtre = new SearchCodeRoutageFiltresLibelleCodeRoutage();

    filtre.setOp(OperateurContient.CONTIENT);
    filtre.setValeur("Libelle Code routage");

    assertEquals(OperateurContient.CONTIENT, filtre.getOp());
    assertEquals("Libelle Code routage", filtre.getValeur());
  }

  @Test
  void testBuilderStyleMethods() {
    SearchCodeRoutageFiltresLibelleCodeRoutage filtre =
        new SearchCodeRoutageFiltresLibelleCodeRoutage()
            .op(OperateurContient.CONTIENT)
            .valeur("Mon Code Routage");

    assertEquals(OperateurContient.CONTIENT, filtre.getOp());
    assertEquals("Mon Code Routage", filtre.getValeur());
  }

  @Test
  void testEqualsAndHashCode() {
    SearchCodeRoutageFiltresLibelleCodeRoutage f1 =
        new SearchCodeRoutageFiltresLibelleCodeRoutage()
            .op(OperateurContient.CONTIENT)
            .valeur("Code A");

    SearchCodeRoutageFiltresLibelleCodeRoutage f2 =
        new SearchCodeRoutageFiltresLibelleCodeRoutage()
            .op(OperateurContient.CONTIENT)
            .valeur("Code A");

    SearchCodeRoutageFiltresLibelleCodeRoutage f3 =
        new SearchCodeRoutageFiltresLibelleCodeRoutage()
            .op(OperateurContient.CONTIENT)
            .valeur("Code B");

    assertEquals(f1, f2);
    assertEquals(f1.hashCode(), f2.hashCode());
    assertNotEquals(f1, f3);
  }

  @Test
  void testToString() {
    SearchCodeRoutageFiltresLibelleCodeRoutage filtre =
        new SearchCodeRoutageFiltresLibelleCodeRoutage()
            .op(OperateurContient.CONTIENT)
            .valeur("Test Libelle");

    String toString = filtre.toString();
    assertTrue(toString.contains("SearchCodeRoutageFiltresLibelleCodeRoutage"));
    assertTrue(toString.contains("op"));
    assertTrue(toString.contains("valeur"));
    assertTrue(toString.contains("Test Libelle"));
  }
}
