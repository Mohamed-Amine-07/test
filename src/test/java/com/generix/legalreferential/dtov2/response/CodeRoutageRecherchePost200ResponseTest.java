package com.generix.legalreferential.dtov2.response;

import com.generix.legalreferential.dtov2.annuaire.CodeRoutagePayloadHistoUleEta;
import com.generix.legalreferential.dtov2.search.SearchCodeRoutage;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CodeRoutageRecherchePost200ResponseTest {

    @Test
    void testGettersAndSetters() {
        SearchCodeRoutage recherche = new SearchCodeRoutage();
        List<CodeRoutagePayloadHistoUleEta> resultats = new ArrayList<>();
        CodeRoutagePayloadHistoUleEta item = new CodeRoutagePayloadHistoUleEta();
        resultats.add(item);

        CodeRoutageRecherchePost200Response response = new CodeRoutageRecherchePost200Response();
        response.setRecherche(recherche);
        response.setNombreTotalResultats(1500);
        response.setResultats(resultats);

        assertEquals(recherche, response.getRecherche());
        assertEquals(1500, response.getNombreTotalResultats());
        assertEquals(1, response.getResultats().size());
        assertTrue(response.getResultats().contains(item));
    }

    @Test
    void testBuilderStyleMethods() {
        SearchCodeRoutage recherche = new SearchCodeRoutage();
        CodeRoutagePayloadHistoUleEta item1 = new CodeRoutagePayloadHistoUleEta();
        CodeRoutagePayloadHistoUleEta item2 = new CodeRoutagePayloadHistoUleEta();

        CodeRoutageRecherchePost200Response response = new CodeRoutageRecherchePost200Response()
            .recherche(recherche)
            .nombreTotalResultats(42)
            .addResultatsItem(item1)
            .addResultatsItem(item2);

        assertEquals(recherche, response.getRecherche());
        assertEquals(42, response.getNombreTotalResultats());
        assertEquals(2, response.getResultats().size());
    }

    @Test
    void testEqualsAndHashCode() {
        SearchCodeRoutage recherche = new SearchCodeRoutage();
        CodeRoutagePayloadHistoUleEta item = new CodeRoutagePayloadHistoUleEta();
        List<CodeRoutagePayloadHistoUleEta> list = new ArrayList<>();
        list.add(item);

        CodeRoutageRecherchePost200Response r1 = new CodeRoutageRecherchePost200Response()
            .recherche(recherche)
            .nombreTotalResultats(10)
            .resultats(list);

        CodeRoutageRecherchePost200Response r2 = new CodeRoutageRecherchePost200Response()
            .recherche(recherche)
            .nombreTotalResultats(10)
            .resultats(list);

        CodeRoutageRecherchePost200Response r3 = new CodeRoutageRecherchePost200Response()
            .nombreTotalResultats(20);

        assertEquals(r1, r2);
        assertEquals(r1.hashCode(), r2.hashCode());
        assertNotEquals(r1, r3);
    }

    @Test
    void testToString() {
        CodeRoutageRecherchePost200Response response = new CodeRoutageRecherchePost200Response()
            .nombreTotalResultats(123);

        String toString = response.toString();
        assertTrue(toString.contains("123"));
    }
}
