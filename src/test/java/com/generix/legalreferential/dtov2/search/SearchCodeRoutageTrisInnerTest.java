package com.generix.legalreferential.dtov2.search;

import com.generix.legalreferential.dtov2.enumeration.ChampCodeRoutage;
import com.generix.legalreferential.dtov2.enumeration.Ordre;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SearchCodeRoutageTrisInnerTest {

  @Test
  void testGettersAndSetters() {
    SearchCodeRoutageTrisInner tris = new SearchCodeRoutageTrisInner();

    tris.setChamp(ChampCodeRoutage.SIRET);
    tris.setOrdre(Ordre.ASCENDANT);

    assertEquals(ChampCodeRoutage.SIRET, tris.getChamp());
    assertEquals(Ordre.ASCENDANT, tris.getOrdre());
  }

  @Test
  void testFluentMethods() {
    SearchCodeRoutageTrisInner tris = new SearchCodeRoutageTrisInner()
        .champ(ChampCodeRoutage.LIBELLECODEROUTAGE)
        .ordre(Ordre.DESCENDANT);

    assertEquals(ChampCodeRoutage.LIBELLECODEROUTAGE, tris.getChamp());
    assertEquals(Ordre.DESCENDANT, tris.getOrdre());
  }

  @Test
  void testEqualsAndHashCode() {
    SearchCodeRoutageTrisInner tris1 = new SearchCodeRoutageTrisInner()
        .champ(ChampCodeRoutage.SIRET)
        .ordre(Ordre.ASCENDANT);

    SearchCodeRoutageTrisInner tris2 = new SearchCodeRoutageTrisInner()
        .champ(ChampCodeRoutage.SIRET)
        .ordre(Ordre.ASCENDANT);

    assertEquals(tris1, tris2);
    assertEquals(tris1.hashCode(), tris2.hashCode());

    tris2.setOrdre(Ordre.DESCENDANT);
    assertNotEquals(tris1, tris2);
  }

  @Test
  void testToStringContainsFields() {
    SearchCodeRoutageTrisInner tris = new SearchCodeRoutageTrisInner()
        .champ(ChampCodeRoutage.SIRET)
        .ordre(Ordre.ASCENDANT);

    String toString = tris.toString();
    assertTrue(toString.contains("champ"));
    assertTrue(toString.contains("ordre"));
    assertTrue(toString.contains(ChampCodeRoutage.SIRET.toString()));
    assertTrue(toString.contains(Ordre.ASCENDANT.toString()));
  }

}
