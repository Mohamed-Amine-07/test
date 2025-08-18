package com.generix.legalreferential.dtov2.response;

import com.generix.legalreferential.dtov2.annuaire.LigneAnnuairePayloadHistoUleEtaRou;
import com.generix.legalreferential.dtov2.search.SearchLigneAnnuaire;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LigneAnnuaireRecherchePost200ResponseTest {

    @Test
    void testGettersAndSetters() {
        LigneAnnuaireRecherchePost200Response response =
            new LigneAnnuaireRecherchePost200Response(null, null, null);

        SearchLigneAnnuaire recherche = new SearchLigneAnnuaire();
        Integer nombreTotalResultats = 1500;
        List<LigneAnnuairePayloadHistoUleEtaRou> resultats = new ArrayList<>();
        resultats.add(new LigneAnnuairePayloadHistoUleEtaRou());

        response.setRecherche(recherche);
        response.setNombreTotalResultats(nombreTotalResultats);
        response.setResultats(resultats);

        assertEquals(recherche, response.getRecherche());
        assertEquals(nombreTotalResultats, response.getNombreTotalResultats());
        assertEquals(resultats, response.getResultats());
    }

    @Test
    void testConstructorWithParameters() {
        SearchLigneAnnuaire recherche = new SearchLigneAnnuaire();
        Integer nombreTotalResultats = 200;
        List<LigneAnnuairePayloadHistoUleEtaRou> resultats = new ArrayList<>();
        resultats.add(new LigneAnnuairePayloadHistoUleEtaRou());

        LigneAnnuaireRecherchePost200Response response =
            new LigneAnnuaireRecherchePost200Response(recherche, nombreTotalResultats, resultats);

        assertEquals(recherche, response.getRecherche());
        assertEquals(nombreTotalResultats, response.getNombreTotalResultats());
        assertEquals(resultats, response.getResultats());
    }

    @Test
    void testBuilderStyleMethods() {
        LigneAnnuaireRecherchePost200Response response = new LigneAnnuaireRecherchePost200Response(null, null, null);

        SearchLigneAnnuaire recherche = new SearchLigneAnnuaire();
        LigneAnnuairePayloadHistoUleEtaRou resultItem = new LigneAnnuairePayloadHistoUleEtaRou();

        response.recherche(recherche)
            .nombreTotalResultats(999)
            .addResultatsItem(resultItem);

        assertEquals(recherche, response.getRecherche());
        assertEquals(999, response.getNombreTotalResultats());
        assertTrue(response.getResultats().contains(resultItem));
    }

    @Test
    void testEqualsAndHashCode() {
        SearchLigneAnnuaire recherche = new SearchLigneAnnuaire();
        List<LigneAnnuairePayloadHistoUleEtaRou> resultats = new ArrayList<>();

        LigneAnnuaireRecherchePost200Response r1 =
            new LigneAnnuaireRecherchePost200Response(recherche, 10, resultats);
        LigneAnnuaireRecherchePost200Response r2 =
            new LigneAnnuaireRecherchePost200Response(recherche, 10, resultats);
        LigneAnnuaireRecherchePost200Response r3 =
            new LigneAnnuaireRecherchePost200Response(new SearchLigneAnnuaire(), 20, new ArrayList<>());

        assertEquals(r1, r2);
        assertEquals(r1.hashCode(), r2.hashCode());
        assertNotEquals(r1, r3);
    }

    @Test
    void testToString() {
        LigneAnnuaireRecherchePost200Response response =
            new LigneAnnuaireRecherchePost200Response(new SearchLigneAnnuaire(), 50, new ArrayList<>());

        String toString = response.toString();
        assertTrue(toString.contains("50"));
        assertTrue(toString.contains("recherche"));
    }
}
