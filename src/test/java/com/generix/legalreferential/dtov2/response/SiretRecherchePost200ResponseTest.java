package com.generix.legalreferential.dtov2.response;

import com.generix.legalreferential.dtov2.annuaire.EtablissementPayloadHistoUle;
import com.generix.legalreferential.dtov2.search.SearchSiret;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SiretRecherchePost200ResponseTest {

    @Test
    void testGettersAndSetters() {
        SiretRecherchePost200Response response = new SiretRecherchePost200Response();

        SearchSiret recherche = new SearchSiret();
        Integer totalResultats = 1500;
        List<EtablissementPayloadHistoUle> resultats = new ArrayList<>();
        resultats.add(new EtablissementPayloadHistoUle());

        response.setRecherche(recherche);
        response.setNombreTotalResultats(totalResultats);
        response.setResultats(resultats);

        assertEquals(recherche, response.getRecherche());
        assertEquals(totalResultats, response.getNombreTotalResultats());
        assertEquals(resultats, response.getResultats());
    }

    @Test
    void testBuilderStyleMethods() {
        SearchSiret recherche = new SearchSiret();
        EtablissementPayloadHistoUle etablissement = new EtablissementPayloadHistoUle();

        SiretRecherchePost200Response response = new SiretRecherchePost200Response()
            .recherche(recherche)
            .nombreTotalResultats(120)
            .addResultatsItem(etablissement);

        assertEquals(recherche, response.getRecherche());
        assertEquals(120, response.getNombreTotalResultats());
        assertTrue(response.getResultats().contains(etablissement));
    }

    @Test
    void testEqualsAndHashCode() {
        SearchSiret recherche = new SearchSiret();
        List<EtablissementPayloadHistoUle> resultats = new ArrayList<>();

        SiretRecherchePost200Response r1 =
            new SiretRecherchePost200Response().recherche(recherche).nombreTotalResultats(50).resultats(resultats);
        SiretRecherchePost200Response r2 =
            new SiretRecherchePost200Response().recherche(recherche).nombreTotalResultats(50).resultats(resultats);
        SiretRecherchePost200Response r3 =
            new SiretRecherchePost200Response().recherche(new SearchSiret()).nombreTotalResultats(100);

        assertEquals(r1, r2);
        assertEquals(r1.hashCode(), r2.hashCode());
        assertNotEquals(r1, r3);
    }

    @Test
    void testToString() {
        SiretRecherchePost200Response response =
            new SiretRecherchePost200Response().nombreTotalResultats(999);

        String toString = response.toString();
        assertTrue(toString.contains("999"));
        assertTrue(toString.contains("SiretRecherchePost200Response"));
    }
}
