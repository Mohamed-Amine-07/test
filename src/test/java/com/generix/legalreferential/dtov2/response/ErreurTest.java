package com.generix.legalreferential.dtov2.response;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ErreurTest {

    @Test
    void testGettersAndSetters() {
        Erreur erreur = new Erreur();
        erreur.setType("https://api.test.com/error");
        erreur.setTitre("Erreur de validation");
        erreur.setStatut(400);
        erreur.setDetail("Le champ 'siret' est invalide");
        erreur.setInstance("/api/v1/resource/12345");

        assertEquals("https://api.test.com/error", erreur.getType());
        assertEquals("Erreur de validation", erreur.getTitre());
        assertEquals(400, erreur.getStatut());
        assertEquals("Le champ 'siret' est invalide", erreur.getDetail());
        assertEquals("/api/v1/resource/12345", erreur.getInstance());
    }

    @Test
    void testBuilderStyleMethods() {
        Erreur erreur = new Erreur()
            .type("about:blank")
            .titre("Ressource non trouvée")
            .statut(404)
            .detail("L'élément demandé n'existe pas")
            .instance("/api/v1/resource/99999");

        assertEquals("about:blank", erreur.getType());
        assertEquals("Ressource non trouvée", erreur.getTitre());
        assertEquals(404, erreur.getStatut());
        assertEquals("L'élément demandé n'existe pas", erreur.getDetail());
        assertEquals("/api/v1/resource/99999", erreur.getInstance());
    }

    @Test
    void testEqualsAndHashCode() {
        Erreur e1 = new Erreur()
            .type("about:blank")
            .titre("Erreur serveur")
            .statut(500)
            .detail("Erreur interne")
            .instance("/api/v1/error");

        Erreur e2 = new Erreur()
            .type("about:blank")
            .titre("Erreur serveur")
            .statut(500)
            .detail("Erreur interne")
            .instance("/api/v1/error");

        Erreur e3 = new Erreur().statut(400);

        assertEquals(e1, e2);
        assertEquals(e1.hashCode(), e2.hashCode());
        assertNotEquals(e1, e3);
    }

    @Test
    void testToString() {
        Erreur erreur = new Erreur()
            .type("about:blank")
            .statut(403);

        String toString = erreur.toString();
        assertTrue(toString.contains("about:blank"));
        assertTrue(toString.contains("403"));
    }
}
