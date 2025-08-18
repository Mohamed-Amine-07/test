package com.generix.legalreferential.dtov2.search;

import com.generix.legalreferential.dtov2.enumeration.OperateurContient;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SearchCodeRoutageFiltresIdentifiantRoutageTest {

  @Test
  void testGettersAndSetters() {
    SearchCodeRoutageFiltresIdentifiantRoutage filtre = new SearchCodeRoutageFiltresIdentifiantRoutage();

    filtre.setOp(OperateurContient.CONTIENT);
    filtre.setValeur("dcsc456sdcsdcs556");

    assertEquals(OperateurContient.CONTIENT, filtre.getOp());
    assertEquals("dcsc456sdcsdcs556", filtre.getValeur());
  }

  @Test
  void testBuilderStyleMethods() {
    SearchCodeRoutageFiltresIdentifiantRoutage filtre = new SearchCodeRoutageFiltresIdentifiantRoutage()
        .op(OperateurContient.CONTIENT)
        .valeur("abc123");

    assertEquals(OperateurContient.CONTIENT, filtre.getOp());
    assertEquals("abc123", filtre.getValeur());
  }

  @Test
  void testEqualsAndHashCode() {
    SearchCodeRoutageFiltresIdentifiantRoutage f1 = new SearchCodeRoutageFiltresIdentifiantRoutage()
        .op(OperateurContient.CONTIENT)
        .valeur("test123");

    SearchCodeRoutageFiltresIdentifiantRoutage f2 = new SearchCodeRoutageFiltresIdentifiantRoutage()
        .op(OperateurContient.CONTIENT)
        .valeur("test123");

    SearchCodeRoutageFiltresIdentifiantRoutage f3 = new SearchCodeRoutageFiltresIdentifiantRoutage()
        .op(OperateurContient.CONTIENT)
        .valeur("different");

    assertEquals(f1, f2);
    assertEquals(f1.hashCode(), f2.hashCode());
    assertNotEquals(f1, f3);
  }

  @Test
  void testToString() {
    SearchCodeRoutageFiltresIdentifiantRoutage filtre = new SearchCodeRoutageFiltresIdentifiantRoutage()
        .op(OperateurContient.CONTIENT)
        .valeur("abc123");

    String toString = filtre.toString();
    assertTrue(toString.contains("SearchCodeRoutageFiltresIdentifiantRoutage"));
    assertTrue(toString.contains("op"));
    assertTrue(toString.contains("valeur"));
  }
}
