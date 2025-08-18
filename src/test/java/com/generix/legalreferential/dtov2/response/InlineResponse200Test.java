package com.generix.legalreferential.dtov2.response;

import com.generix.legalreferential.dtov2.annuaire.*;
import org.junit.jupiter.api.Test;
import org.openapitools.jackson.nullable.JsonNullable;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class InlineResponse200Test {

    @Test
    void testGettersAndSetters() {
        InlineResponse200 response = new InlineResponse200();

        HistorisationRead historisation = new HistorisationRead();
        LigneAnnuairePayloadHistoUleEtaRouCodeRoutage codeRoutage = new LigneAnnuairePayloadHistoUleEtaRouCodeRoutage();
        LigneAnnuairePayloadHistoUleEtaRouPlateforme plateforme = new LigneAnnuairePayloadHistoUleEtaRouPlateforme();
        UniteLegalePayloadIncluded uniteLegale = new UniteLegalePayloadIncluded();
        EtablissementPayloadIncluded etablissement = new EtablissementPayloadIncluded();

        LocalDate now = LocalDate.now();

        response.setMatriculePlateforme("1234");
        response.setIdentifiantRoutage("ABC123");
        response.setIdentifiantAdressage("Adress-999");
        response.setSiren("123456789");
        response.setSiret("12345678901234");
        response.setSuffixeAdressage("SuffixeTest");
        response.setDateFinEffet(JsonNullable.of(now));
        response.setDateFinEffective(now);
        response.setHistorisation(historisation);
        response.setCodeRoutage(codeRoutage);
        response.setPlateforme(plateforme);
        response.setUniteLegale(uniteLegale);
        response.setEtablissement(etablissement);

        assertEquals("1234", response.getMatriculePlateforme());
        assertEquals("ABC123", response.getIdentifiantRoutage());
        assertEquals("Adress-999", response.getIdentifiantAdressage());
        assertEquals("123456789", response.getSiren());
        assertEquals("12345678901234", response.getSiret());
        assertEquals("SuffixeTest", response.getSuffixeAdressage());
        assertTrue(response.getDateFinEffet().isPresent());
        assertEquals(now, response.getDateFinEffet().get());
        assertEquals(now, response.getDateFinEffective());
        assertEquals(historisation, response.getHistorisation());
        assertEquals(codeRoutage, response.getCodeRoutage());
        assertEquals(plateforme, response.getPlateforme());
        assertEquals(uniteLegale, response.getUniteLegale());
        assertEquals(etablissement, response.getEtablissement());
    }

    @Test
    void testBuilderStyleMethods() {
        LocalDate now = LocalDate.of(2025, 7, 25);

        InlineResponse200 response = new InlineResponse200()
            .matriculePlateforme("9999")
            .identifiantRoutage("RoutageTest")
            .identifiantAdressage("AdressageTest")
            .siren("987654321")
            .siret("98765432109876")
            .suffixeAdressage("SuffixeXYZ")
            .dateFinEffet(now)
            .dateFinEffective(now)
            .historisation(new HistorisationRead())
            .codeRoutage(new LigneAnnuairePayloadHistoUleEtaRouCodeRoutage())
            .plateforme(new LigneAnnuairePayloadHistoUleEtaRouPlateforme())
            .uniteLegale(new UniteLegalePayloadIncluded())
            .etablissement(new EtablissementPayloadIncluded());

        assertEquals("9999", response.getMatriculePlateforme());
        assertEquals("RoutageTest", response.getIdentifiantRoutage());
        assertEquals("AdressageTest", response.getIdentifiantAdressage());
        assertEquals("987654321", response.getSiren());
        assertEquals("98765432109876", response.getSiret());
        assertEquals("SuffixeXYZ", response.getSuffixeAdressage());
        assertTrue(response.getDateFinEffet().isPresent());
        assertEquals(now, response.getDateFinEffective());
    }

    @Test
    void testEqualsAndHashCode() {
        LocalDate now = LocalDate.of(2025, 7, 25);

        InlineResponse200 r1 = new InlineResponse200()
            .matriculePlateforme("1111")
            .siret("11112222333344")
            .dateFinEffet(now);

        InlineResponse200 r2 = new InlineResponse200()
            .matriculePlateforme("1111")
            .siret("11112222333344")
            .dateFinEffet(now);

        InlineResponse200 r3 = new InlineResponse200().matriculePlateforme("2222");

        assertEquals(r1, r2);
        assertEquals(r1.hashCode(), r2.hashCode());
        assertNotEquals(r1, r3);
    }

    @Test
    void testToString() {
        InlineResponse200 response = new InlineResponse200()
            .matriculePlateforme("4444")
            .siret("44445555666677");

        String toString = response.toString();
        assertTrue(toString.contains("4444"));
        assertTrue(toString.contains("44445555666677"));
    }
}
