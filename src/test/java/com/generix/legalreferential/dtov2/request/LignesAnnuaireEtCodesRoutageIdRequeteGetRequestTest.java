package com.generix.legalreferential.dtov2.request;

import static org.junit.jupiter.api.Assertions.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.generix.legalreferential.dtov2.enumeration.StatutFlux13;
import java.util.Map;
import java.util.TimeZone;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LignesAnnuaireEtCodesRoutageIdRequeteGetRequestTest {

    private LignesAnnuaireEtCodesRoutageIdRequeteGetRequest request;
    private StatutFlux13 statut;
    private String raison;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        request = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest();
        statut = StatutFlux13.PENDING;
        raison = "Test reason";
        objectMapper = new ObjectMapper();
        objectMapper.setTimeZone(TimeZone.getTimeZone("GMT+01:00")); // Consistent with previous tests
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    @Test
    void testDefaultConstructor() {
        assertNull(request.getStatut());
        assertNull(request.getRaison());
    }

    @Test
    void testSettersAndGetters() {
        request.setStatut(statut);
        request.setRaison(raison);

        assertEquals(statut, request.getStatut());
        assertEquals(raison, request.getRaison());
    }

    @Test
    void testBuilderPattern() {
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest req = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest()
            .statut(statut)
            .raison(raison);

        assertEquals(statut, req.getStatut());
        assertEquals(raison, req.getRaison());
    }

    @Test
    void testEquals_SameObject() {
        assertTrue(request.equals(request));
    }

    @Test
    void testEquals_NullObject() {
        assertFalse(request.equals(null));
    }

    @Test
    void testEquals_DifferentClass() {
        assertFalse(request.equals(new Object()));
    }

    @Test
    void testEquals_SameValues() {
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest req1 = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest()
            .statut(statut)
            .raison(raison);
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest req2 = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest()
            .statut(statut)
            .raison(raison);

        assertTrue(req1.equals(req2));
        assertEquals(req1.hashCode(), req2.hashCode());
    }

    @Test
    void testEquals_DifferentValues() {
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest req1 = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest()
            .statut(statut)
            .raison(raison);
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest req2 = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest()
            .statut(StatutFlux13.REJECTED)
            .raison("Different reason");

        assertFalse(req1.equals(req2));
    }

    @Test
    void testHashCode_Consistency() {
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest req = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest()
            .statut(statut)
            .raison(raison);
        int hashCode1 = req.hashCode();
        int hashCode2 = req.hashCode();
        assertEquals(hashCode1, hashCode2);
    }

    @Test
    void testToString() {
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest req = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest()
            .statut(statut)
            .raison(raison);
        String result = req.toString();

        assertTrue(result.contains("statut: " + statut));
        assertTrue(result.contains("raison: " + raison));
    }

    @Test
    void testToString_NullFields() {
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest req = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest();
        String result = req.toString();

        assertTrue(result.contains("statut: null"));
        assertTrue(result.contains("raison: null"));
    }

    @Test
    void testJsonSerialization() throws Exception {
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest req = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest()
            .statut(statut)
            .raison(raison);
        String json = objectMapper.writeValueAsString(req);

        Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);

        assertEquals("Pending", jsonMap.get("statut"));
        assertEquals(raison, jsonMap.get("raison"));

        String expectedJson = "{\n" + "  \"statut\" : \"Pending\",\n" + "  \"raison\" : \"Test reason\"\n" + "}";
        assertEquals(expectedJson.replaceAll("\\s", ""), json.replaceAll("\\s", ""));
    }

    @Test
    void testJsonDeserialization() throws Exception {
        String json = "{\n" + "  \"statut\" : \"Pending\",\n" + "  \"raison\" : \"Test reason\"\n" + "}";

        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest req = objectMapper.readValue(
            json,
            LignesAnnuaireEtCodesRoutageIdRequeteGetRequest.class
        );

        assertEquals(StatutFlux13.PENDING, req.getStatut());
        assertEquals("Test reason", req.getRaison());
    }

    @Test
    void testJsonSerialization_NonNullFields() throws Exception {
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest req = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest().raison(raison);

        String json = objectMapper.writeValueAsString(req);

        Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);
        assertFalse(jsonMap.containsKey("statut"));
        assertEquals(raison, jsonMap.get("raison"));
    }

    @Test
    void testJsonSerialization_DifferentStatut() throws Exception {
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest req = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest()
            .statut(StatutFlux13.REJECTED)
            .raison(raison);
        String json = objectMapper.writeValueAsString(req);

        Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);
        assertEquals("Rejected", jsonMap.get("statut"));
        assertEquals(raison, jsonMap.get("raison"));
    }

    @Test
    void testJsonDeserialization_NullFields() throws Exception {
        String json = "{}";

        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest req = objectMapper.readValue(
            json,
            LignesAnnuaireEtCodesRoutageIdRequeteGetRequest.class
        );

        assertNull(req.getStatut());
        assertNull(req.getRaison());
    }

    @Test
    void testJsonSerialization_EmptyRaison() throws Exception {
        LignesAnnuaireEtCodesRoutageIdRequeteGetRequest req = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest()
            .statut(statut)
            .raison("");
        String json = objectMapper.writeValueAsString(req);

        Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);
        assertEquals("Pending", jsonMap.get("statut"));
        assertEquals("", jsonMap.get("raison"));
    }

    @Test
    void testJsonSerialization_AllStatutValues() throws Exception {
        for (StatutFlux13 statutValue : StatutFlux13.values()) {
            LignesAnnuaireEtCodesRoutageIdRequeteGetRequest req = new LignesAnnuaireEtCodesRoutageIdRequeteGetRequest()
                .statut(statutValue)
                .raison(raison);
            String json = objectMapper.writeValueAsString(req);

            Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);
            assertEquals(statutValue.toString(), jsonMap.get("statut"));
            assertEquals(raison, jsonMap.get("raison"));
        }
    }
}
