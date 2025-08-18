package com.generix.legalreferential.dtov2.response;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CodeRoutagePost201ResponseTest {

    @Test
    void testGettersAndSetters() {
        CodeRoutagePost201Response response = new CodeRoutagePost201Response();

        response.setIdInstance(120);
        response.setSiret("70204275500240");
        response.setIdentifiantRoutage("dcsc456sdcsdcs556");

        assertEquals(120, response.getIdInstance());
        assertEquals("70204275500240", response.getSiret());
        assertEquals("dcsc456sdcsdcs556", response.getIdentifiantRoutage());
    }

    @Test
    void testBuilderStyleMethods() {
        CodeRoutagePost201Response response = new CodeRoutagePost201Response()
            .idInstance(999)
            .siret("12345678901234")
            .identifiantRoutage("ABC123");

        assertEquals(999, response.getIdInstance());
        assertEquals("12345678901234", response.getSiret());
        assertEquals("ABC123", response.getIdentifiantRoutage());
    }

    @Test
    void testEqualsAndHashCode() {
        CodeRoutagePost201Response r1 = new CodeRoutagePost201Response()
            .idInstance(1)
            .siret("11111111111111")
            .identifiantRoutage("ROUTAGE1");

        CodeRoutagePost201Response r2 = new CodeRoutagePost201Response()
            .idInstance(1)
            .siret("11111111111111")
            .identifiantRoutage("ROUTAGE1");

        CodeRoutagePost201Response r3 = new CodeRoutagePost201Response()
            .idInstance(2)
            .siret("22222222222222")
            .identifiantRoutage("ROUTAGE2");

        assertEquals(r1, r2);
        assertEquals(r1.hashCode(), r2.hashCode());
        assertNotEquals(r1, r3);
        assertNotEquals(r1.hashCode(), r3.hashCode());
    }

    @Test
    void testToString() {
        CodeRoutagePost201Response response = new CodeRoutagePost201Response()
            .idInstance(10)
            .siret("99999999999999")
            .identifiantRoutage("ROUTAGE_TEST");

        String toString = response.toString();
        assertTrue(toString.contains("10"));
        assertTrue(toString.contains("99999999999999"));
        assertTrue(toString.contains("ROUTAGE_TEST"));
    }
}
