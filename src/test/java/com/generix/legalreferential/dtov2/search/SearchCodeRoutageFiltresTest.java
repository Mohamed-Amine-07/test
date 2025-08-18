package com.generix.legalreferential.dtov2.search;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SearchCodeRoutageFiltresTest {

  @Test
  void testGettersAndSetters() {
    SearchCodeRoutageFiltres filtres = new SearchCodeRoutageFiltres();

    SearchCodeRoutageFiltresIdentifiantRoutage identifiantRoutage = new SearchCodeRoutageFiltresIdentifiantRoutage();
    SearchSiretFiltresSiret siret = new SearchSiretFiltresSiret();
    SearchCodeRoutageFiltresLibelleCodeRoutage libelle = new SearchCodeRoutageFiltresLibelleCodeRoutage();
    SearchCodeRoutageFiltresEtatAdministratif etatAdmin = new SearchCodeRoutageFiltresEtatAdministratif();
    SearchSiretFiltresLignesAdresse lignesAdresse = new SearchSiretFiltresLignesAdresse();
    SearchSiretFiltresCodePostal codePostal = new SearchSiretFiltresCodePostal();
    SearchSiretFiltresLocalite localite = new SearchSiretFiltresLocalite();
    SearchSirenFiltresHistorisation historisation = new SearchSirenFiltresHistorisation();

    filtres.setIdentifiantRoutage(identifiantRoutage);
    filtres.setSiret(siret);
    filtres.setLibelleCodeRoutage(libelle);
    filtres.setEtatAdministratif(etatAdmin);
    filtres.setLignesAdresse(lignesAdresse);
    filtres.setCodePostal(codePostal);
    filtres.setLocalite(localite);
    filtres.setHistorisation(historisation);

    assertEquals(identifiantRoutage, filtres.getIdentifiantRoutage());
    assertEquals(siret, filtres.getSiret());
    assertEquals(libelle, filtres.getLibelleCodeRoutage());
    assertEquals(etatAdmin, filtres.getEtatAdministratif());
    assertEquals(lignesAdresse, filtres.getLignesAdresse());
    assertEquals(codePostal, filtres.getCodePostal());
    assertEquals(localite, filtres.getLocalite());
    assertEquals(historisation, filtres.getHistorisation());
  }

  @Test
  void testBuilderStyleMethods() {
    SearchCodeRoutageFiltresIdentifiantRoutage identifiantRoutage = new SearchCodeRoutageFiltresIdentifiantRoutage();
    SearchSiretFiltresSiret siret = new SearchSiretFiltresSiret();

    SearchCodeRoutageFiltres filtres = new SearchCodeRoutageFiltres()
        .identifiantRoutage(identifiantRoutage)
        .siret(siret)
        .libelleCodeRoutage(new SearchCodeRoutageFiltresLibelleCodeRoutage())
        .etatAdministratif(new SearchCodeRoutageFiltresEtatAdministratif())
        .lignesAdresse(new SearchSiretFiltresLignesAdresse())
        .codePostal(new SearchSiretFiltresCodePostal())
        .localite(new SearchSiretFiltresLocalite())
        .historisation(new SearchSirenFiltresHistorisation());

    assertEquals(identifiantRoutage, filtres.getIdentifiantRoutage());
    assertEquals(siret, filtres.getSiret());
    assertNotNull(filtres.getLibelleCodeRoutage());
    assertNotNull(filtres.getEtatAdministratif());
    assertNotNull(filtres.getLignesAdresse());
    assertNotNull(filtres.getCodePostal());
    assertNotNull(filtres.getLocalite());
    assertNotNull(filtres.getHistorisation());
  }

  @Test
  void testEqualsAndHashCode() {
    SearchCodeRoutageFiltres f1 = new SearchCodeRoutageFiltres();
    f1.setSiret(new SearchSiretFiltresSiret());
    SearchCodeRoutageFiltres f2 = new SearchCodeRoutageFiltres();
    f2.setSiret(new SearchSiretFiltresSiret());
    SearchCodeRoutageFiltres f3 = new SearchCodeRoutageFiltres();

    assertEquals(f1, f2);
    assertEquals(f1.hashCode(), f2.hashCode());
    assertNotEquals(f1, f3);
  }

  @Test
  void testToString() {
    SearchCodeRoutageFiltres filtres = new SearchCodeRoutageFiltres();
    filtres.setCodePostal(new SearchSiretFiltresCodePostal());
    String toString = filtres.toString();

    assertTrue(toString.contains("SearchCodeRoutageFiltres"));
    assertTrue(toString.contains("codePostal"));
  }
}
