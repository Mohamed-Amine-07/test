package com.generix.legalreferential.dtov2.search;

import com.generix.legalreferential.dtov2.enumeration.ChampCodeRoutage;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SearchCodeRoutageTest {

  @Test
  void testGettersAndSetters() {
    SearchCodeRoutage search = new SearchCodeRoutage();

    SearchCodeRoutageFiltres filtres = new SearchCodeRoutageFiltres();
    List<SearchCodeRoutageTrisInner> tris = new ArrayList<>();
    tris.add(new SearchCodeRoutageTrisInner());
    List<ChampCodeRoutage> champs = new ArrayList<>();
    champs.add(ChampCodeRoutage.SIRET);
    List<SearchCodeRoutage.InclureEnum> inclure = new ArrayList<>();
    inclure.add(SearchCodeRoutage.InclureEnum.SIREN);

    search.setFiltres(filtres);
    search.setTris(tris);
    search.setChamps(champs);
    search.setInclure(inclure);
    search.setLimite(100);
    search.setIgnorer(10);

    assertEquals(filtres, search.getFiltres());
    assertEquals(tris, search.getTris());
    assertEquals(champs, search.getChamps());
    assertEquals(inclure, search.getInclure());
    assertEquals(100, search.getLimite());
    assertEquals(10, search.getIgnorer());
  }

  @Test
  void testBuilderStyleMethods() {
    SearchCodeRoutageFiltres filtres = new SearchCodeRoutageFiltres();
    SearchCodeRoutageTrisInner tri = new SearchCodeRoutageTrisInner();

    SearchCodeRoutage search = new SearchCodeRoutage()
        .filtres(filtres)
        .addTrisItem(tri)
        .addChampsItem(ChampCodeRoutage.IDENTIFIANTROUTAGE)
        .addInclureItem(SearchCodeRoutage.InclureEnum.SIRET)
        .limite(50)
        .ignorer(5);

    assertEquals(filtres, search.getFiltres());
    assertTrue(search.getTris().contains(tri));
    assertTrue(search.getChamps().contains(ChampCodeRoutage.IDENTIFIANTROUTAGE));
    assertTrue(search.getInclure().contains(SearchCodeRoutage.InclureEnum.SIRET));
    assertEquals(50, search.getLimite());
    assertEquals(5, search.getIgnorer());
  }

  @Test
  void testInclureEnumFromValue() {
    assertEquals(SearchCodeRoutage.InclureEnum.SIREN, SearchCodeRoutage.InclureEnum.fromValue("siren"));
    assertEquals(SearchCodeRoutage.InclureEnum.SIRET, SearchCodeRoutage.InclureEnum.fromValue("siret"));
    assertThrows(IllegalArgumentException.class, () -> SearchCodeRoutage.InclureEnum.fromValue("invalid"));
  }

  @Test
  void testEqualsAndHashCode() {
    SearchCodeRoutage s1 = new SearchCodeRoutage().limite(10).ignorer(2);
    SearchCodeRoutage s2 = new SearchCodeRoutage().limite(10).ignorer(2);
    SearchCodeRoutage s3 = new SearchCodeRoutage().limite(99).ignorer(1);

    assertEquals(s1, s2);
    assertEquals(s1.hashCode(), s2.hashCode());
    assertNotEquals(s1, s3);
  }

  @Test
  void testToString() {
    SearchCodeRoutage search = new SearchCodeRoutage().limite(123);
    String toString = search.toString();
    assertTrue(toString.contains("123"));
    assertTrue(toString.contains("SearchCodeRoutage"));
  }
}
