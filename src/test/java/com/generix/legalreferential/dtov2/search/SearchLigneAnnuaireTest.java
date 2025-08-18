package com.generix.legalreferential.dtov2.search;

import com.generix.legalreferential.dtov2.enumeration.ChampLigneAnnuaire;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SearchLigneAnnuaireTest {

  @Test
  void testGettersAndSetters() {
    SearchLigneAnnuaire search = new SearchLigneAnnuaire();

    // Préparation des données
    SearchLigneAnnuaireFiltres filtres = new SearchLigneAnnuaireFiltres();
    List<SearchLigneAnnuaireTrisInner> tris = new ArrayList<>();
    tris.add(new SearchLigneAnnuaireTrisInner());
    List<ChampLigneAnnuaire> champs = new ArrayList<>();
    champs.add(ChampLigneAnnuaire.siren);

    // Affectation des valeurs
    search.setFiltres(filtres);
    search.setTris(tris);
    search.setChamps(champs);
    search.setLimite(50);
    search.setIgnorer(10);

    // Assertions
    assertEquals(filtres, search.getFiltres());
    assertEquals(tris, search.getTris());
    assertEquals(champs, search.getChamps());
    assertEquals(50, search.getLimite());
    assertEquals(10, search.getIgnorer());
  }

  @Test
  void testBuilderStyleMethods() {
    SearchLigneAnnuaire search = new SearchLigneAnnuaire()
        .filtres(new SearchLigneAnnuaireFiltres())
        .tris(new ArrayList<>())
        .champs(new ArrayList<>())
        .limite(20)
        .ignorer(5);

    assertNotNull(search.getFiltres());
    assertNotNull(search.getTris());
    assertNotNull(search.getChamps());
    assertEquals(20, search.getLimite());
    assertEquals(5, search.getIgnorer());
  }

  @Test
  void testAddTrisItemAndAddChampsItem() {
    SearchLigneAnnuaire search = new SearchLigneAnnuaire();

    SearchLigneAnnuaireTrisInner triItem = new SearchLigneAnnuaireTrisInner();
    ChampLigneAnnuaire champItem = ChampLigneAnnuaire.matriculePlateforme;

    search.addTrisItem(triItem);
    search.addChampsItem(champItem);

    assertEquals(1, search.getTris().size());
    assertEquals(1, search.getChamps().size());
    assertEquals(triItem, search.getTris().get(0));
    assertEquals(champItem, search.getChamps().get(0));
  }

  @Test
  void testEqualsAndHashCode() {
    SearchLigneAnnuaire s1 = new SearchLigneAnnuaire()
        .limite(30)
        .ignorer(3);

    SearchLigneAnnuaire s2 = new SearchLigneAnnuaire()
        .limite(30)
        .ignorer(3);

    assertEquals(s1, s2);
    assertEquals(s1.hashCode(), s2.hashCode());

    s2.setIgnorer(99);
    assertNotEquals(s1, s2);
  }

  @Test
  void testToStringContainsFields() {
    SearchLigneAnnuaire search = new SearchLigneAnnuaire()
        .limite(15)
        .ignorer(2);

    String toString = search.toString();
    assertTrue(toString.contains("limite"));
    assertTrue(toString.contains("ignorer"));
  }
}
