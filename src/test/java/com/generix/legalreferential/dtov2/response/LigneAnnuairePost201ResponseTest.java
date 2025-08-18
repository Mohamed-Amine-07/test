package com.generix.legalreferential.dtov2.response;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class LigneAnnuairePost201ResponseTest {

    @Test
    void testGettersAndSetters() {
        LigneAnnuairePost201Response response = new LigneAnnuairePost201Response(null, null, null);

        Integer idInstance = 120;
        String identifiantAdressage = "dcsc456sdcsdcs556";
        LocalDate dateDebutEffet = LocalDate.of(2023, 1, 1);

        response.setIdInstance(idInstance);
        response.setIdentifiantAdressage(identifiantAdressage);
        response.setDateDebutEffet(dateDebutEffet);

        assertEquals(idInstance, response.getIdInstance());
        assertEquals(identifiantAdressage, response.getIdentifiantAdressage());
        assertEquals(dateDebutEffet, response.getDateDebutEffet());
    }

    @Test
    void testConstructorWithParameters() {
        Integer idInstance = 150;
        String identifiantAdressage = "AdressageTest";
        LocalDate dateDebutEffet = LocalDate.of(2025, 7, 25);

        LigneAnnuairePost201Response response =
            new LigneAnnuairePost201Response(idInstance, identifiantAdressage, dateDebutEffet);

        assertEquals(idInstance, response.getIdInstance());
        assertEquals(identifiantAdressage, response.getIdentifiantAdressage());
        assertEquals(dateDebutEffet, response.getDateDebutEffet());
    }

    @Test
    void testBuilderStyleMethods() {
        LigneAnnuairePost201Response response = new LigneAnnuairePost201Response(null, null, null)
            .idInstance(300)
            .identifiantAdressage("BuilderAdressage")
            .dateDebutEffet(LocalDate.of(2024, 12, 31));

        assertEquals(300, response.getIdInstance());
        assertEquals("BuilderAdressage", response.getIdentifiantAdressage());
        assertEquals(LocalDate.of(2024, 12, 31), response.getDateDebutEffet());
    }

    @Test
    void testEqualsAndHashCode() {
        LocalDate date = LocalDate.of(2023, 5, 5);

        LigneAnnuairePost201Response r1 = new LigneAnnuairePost201Response(1, "Adress1", date);
        LigneAnnuairePost201Response r2 = new LigneAnnuairePost201Response(1, "Adress1", date);
        LigneAnnuairePost201Response r3 = new LigneAnnuairePost201Response(2, "Adress2", date);

        assertEquals(r1, r2);
        assertEquals(r1.hashCode(), r2.hashCode());
        assertNotEquals(r1, r3);
    }

    @Test
    void testToString() {
        LigneAnnuairePost201Response response =
            new LigneAnnuairePost201Response(10, "ToStringAdressage", LocalDate.of(2023, 8, 15));

        String toString = response.toString();
        assertTrue(toString.contains("10"));
        assertTrue(toString.contains("ToStringAdressage"));
        assertTrue(toString.contains("2023-08-15"));
    }
}
