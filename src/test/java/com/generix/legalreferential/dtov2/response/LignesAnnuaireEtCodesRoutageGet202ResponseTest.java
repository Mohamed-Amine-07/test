package com.generix.legalreferential.dtov2.response;

import static org.junit.jupiter.api.Assertions.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LignesAnnuaireEtCodesRoutageGet202ResponseTest {

    private LignesAnnuaireEtCodesRoutageGet202Response response;
    private UUID idRequete;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        response = new LignesAnnuaireEtCodesRoutageGet202Response();
        idRequete = UUID.fromString("bb305617-51b4-4793-b7c4-aaad1656e6b0"); // Consistent with previous tests
        objectMapper = new ObjectMapper();
        objectMapper.setTimeZone(TimeZone.getTimeZone("GMT+01:00")); // Consistent with previous tests
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    @Test
    void testDefaultConstructor() {
        assertNull(response.getIdRequete());
    }

    @Test
    void testParameterizedConstructor() {
        LignesAnnuaireEtCodesRoutageGet202Response resp = new LignesAnnuaireEtCodesRoutageGet202Response(idRequete);
        assertEquals(idRequete, resp.getIdRequete());
    }

    @Test
    void testSettersAndGetters() {
        response.setIdRequete(idRequete);
        assertEquals(idRequete, response.getIdRequete());
    }

    @Test
    void testBuilderPattern() {
        LignesAnnuaireEtCodesRoutageGet202Response resp = new LignesAnnuaireEtCodesRoutageGet202Response().idRequete(idRequete);
        assertEquals(idRequete, resp.getIdRequete());
    }

    @Test
    void testEquals_SameObject() {
        assertTrue(response.equals(response));
    }

    @Test
    void testEquals_NullObject() {
        assertFalse(response.equals(null));
    }

    @Test
    void testEquals_DifferentClass() {
        assertFalse(response.equals(new Object()));
    }

    @Test
    void testEquals_SameValues() {
        LignesAnnuaireEtCodesRoutageGet202Response resp1 = new LignesAnnuaireEtCodesRoutageGet202Response(idRequete);
        LignesAnnuaireEtCodesRoutageGet202Response resp2 = new LignesAnnuaireEtCodesRoutageGet202Response(idRequete);

        assertTrue(resp1.equals(resp2));
        assertEquals(resp1.hashCode(), resp2.hashCode());
    }

    @Test
    void testEquals_DifferentValues() {
        LignesAnnuaireEtCodesRoutageGet202Response resp1 = new LignesAnnuaireEtCodesRoutageGet202Response(idRequete);
        LignesAnnuaireEtCodesRoutageGet202Response resp2 = new LignesAnnuaireEtCodesRoutageGet202Response(UUID.randomUUID());

        assertFalse(resp1.equals(resp2));
    }

    @Test
    void testHashCode_Consistency() {
        LignesAnnuaireEtCodesRoutageGet202Response resp = new LignesAnnuaireEtCodesRoutageGet202Response(idRequete);
        int hashCode1 = resp.hashCode();
        int hashCode2 = resp.hashCode();
        assertEquals(hashCode1, hashCode2);
    }

    @Test
    void testToString() {
        LignesAnnuaireEtCodesRoutageGet202Response resp = new LignesAnnuaireEtCodesRoutageGet202Response(idRequete);
        String result = resp.toString();

        assertTrue(result.contains("idRequete: " + idRequete));
    }

    @Test
    void testToString_NullIdRequete() {
        LignesAnnuaireEtCodesRoutageGet202Response resp = new LignesAnnuaireEtCodesRoutageGet202Response();
        String result = resp.toString();

        assertTrue(result.contains("idRequete: null"));
    }

    @Test
    void testJsonSerialization() throws Exception {
        LignesAnnuaireEtCodesRoutageGet202Response resp = new LignesAnnuaireEtCodesRoutageGet202Response(idRequete);
        String json = objectMapper.writeValueAsString(resp);

        Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);

        assertEquals(idRequete.toString(), jsonMap.get("idRequete"));

        String expectedJson = "{\n" + "  \"idRequete\" : \"" + idRequete + "\"\n" + "}";
        assertEquals(expectedJson.replaceAll("\\s", ""), json.replaceAll("\\s", ""));
    }

    @Test
    void testJsonDeserialization() throws Exception {
        String json = "{\n" + "  \"idRequete\" : \"" + idRequete + "\"\n" + "}";

        LignesAnnuaireEtCodesRoutageGet202Response resp = objectMapper.readValue(json, LignesAnnuaireEtCodesRoutageGet202Response.class);

        assertEquals(idRequete, resp.getIdRequete());
    }

    @Test
    void testJsonSerialization_NullIdRequete() throws Exception {
        LignesAnnuaireEtCodesRoutageGet202Response resp = new LignesAnnuaireEtCodesRoutageGet202Response();
        String json = objectMapper.writeValueAsString(resp);

        Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);
        assertTrue(jsonMap.isEmpty());
    }

    @Test
    void testJsonDeserialization_NullIdRequete() throws Exception {
        String json = "{}";

        LignesAnnuaireEtCodesRoutageGet202Response resp = objectMapper.readValue(json, LignesAnnuaireEtCodesRoutageGet202Response.class);

        assertNull(resp.getIdRequete());
    }

    @Test
    void testJsonDeserialization_InvalidUUID() {
        String json = "{\n" + "  \"idRequete\" : \"invalid-uuid\"\n" + "}";

        assertThrows(com.fasterxml.jackson.databind.exc.InvalidFormatException.class, () ->
            objectMapper.readValue(json, LignesAnnuaireEtCodesRoutageGet202Response.class)
        );
    }
}
