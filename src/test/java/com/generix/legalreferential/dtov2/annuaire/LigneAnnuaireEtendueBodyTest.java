package com.generix.legalreferential.dtov2.annuaire;

import static org.junit.jupiter.api.Assertions.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.generix.legalreferential.dtov2.enumeration.OperationEnum;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Map;
import java.util.TimeZone;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openapitools.jackson.nullable.JsonNullable;
import org.openapitools.jackson.nullable.JsonNullableModule;

public class LigneAnnuaireEtendueBodyTest {

    private LigneAnnuaireEtendueBody ligneAnnuaireEtendueBody;
    private CreateLigneAnnuaireBodyPeriodeEffet periodeEffet;
    private CreateLigneAnnuaireBodyInformationAdressage informationAdressage;
    private OperationEnum operation;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        ligneAnnuaireEtendueBody = new LigneAnnuaireEtendueBody();
        periodeEffet = new CreateLigneAnnuaireBodyPeriodeEffet();
        periodeEffet.setDateDebutEffet(LocalDate.of(2025, 8, 6));
        periodeEffet.setDateFinEffet(JsonNullable.of(LocalDate.of(2025, 12, 31)));
        informationAdressage = new CreateLigneAnnuaireBodyInformationAdressage();
        informationAdressage.setSiren("123456789");
        informationAdressage.setSiret("12345678900012");
        informationAdressage.setIdentifiantRoutage("ROUTE123");
        informationAdressage.setSuffixeAdressage("SUF123");
        informationAdressage.setMatriculePlateforme("PLAT456");
        operation = OperationEnum.CREATION;
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd"));
        objectMapper.setTimeZone(TimeZone.getTimeZone("GMT+01:00"));
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        objectMapper.registerModule(new JsonNullableModule());
    }

    @Test
    void testDefaultConstructor() {
        assertNull(ligneAnnuaireEtendueBody.getPeriodeEffet());
        assertNull(ligneAnnuaireEtendueBody.getInformationAdressage());
        assertEquals(OperationEnum.CREATION, ligneAnnuaireEtendueBody.getOperation());
    }

    @Test
    void testSettersAndGetters() {
        ligneAnnuaireEtendueBody.setPeriodeEffet(periodeEffet);
        ligneAnnuaireEtendueBody.setInformationAdressage(informationAdressage);
        ligneAnnuaireEtendueBody.setOperation(operation);

        assertEquals(periodeEffet, ligneAnnuaireEtendueBody.getPeriodeEffet());
        assertEquals(informationAdressage, ligneAnnuaireEtendueBody.getInformationAdressage());
        assertEquals(operation, ligneAnnuaireEtendueBody.getOperation());
    }

    @Test
    void testBuilderPattern() {
        LigneAnnuaireEtendueBody body = new LigneAnnuaireEtendueBody()
            .periodeEffet(periodeEffet)
            .informationAdressage(informationAdressage)
            .operation(operation);

        assertEquals(periodeEffet, body.getPeriodeEffet());
        assertEquals(informationAdressage, body.getInformationAdressage());
        assertEquals(operation, body.getOperation());
    }

    @Test
    void testEquals_SameObject() {
        assertTrue(ligneAnnuaireEtendueBody.equals(ligneAnnuaireEtendueBody));
    }

    @Test
    void testEquals_NullObject() {
        assertFalse(ligneAnnuaireEtendueBody.equals(null));
    }

    @Test
    void testEquals_DifferentClass() {
        assertFalse(ligneAnnuaireEtendueBody.equals(new Object()));
    }

    @Test
    void testEquals_SameValues() {
        LigneAnnuaireEtendueBody body1 = new LigneAnnuaireEtendueBody()
            .periodeEffet(periodeEffet)
            .informationAdressage(informationAdressage)
            .operation(operation);
        LigneAnnuaireEtendueBody body2 = new LigneAnnuaireEtendueBody()
            .periodeEffet(periodeEffet)
            .informationAdressage(informationAdressage)
            .operation(operation);

        assertTrue(body1.equals(body2));
        assertEquals(body1.hashCode(), body2.hashCode());
    }

    @Test
    void testEquals_DifferentValues() {
        LigneAnnuaireEtendueBody body1 = new LigneAnnuaireEtendueBody()
            .periodeEffet(periodeEffet)
            .informationAdressage(informationAdressage)
            .operation(operation);
        LigneAnnuaireEtendueBody body2 = new LigneAnnuaireEtendueBody()
            .periodeEffet(new CreateLigneAnnuaireBodyPeriodeEffet())
            .informationAdressage(new CreateLigneAnnuaireBodyInformationAdressage())
            .operation(OperationEnum.MODIFICATION);

        assertFalse(body1.equals(body2));
    }

    @Test
    void testHashCode_Consistency() {
        LigneAnnuaireEtendueBody body = new LigneAnnuaireEtendueBody()
            .periodeEffet(periodeEffet)
            .informationAdressage(informationAdressage)
            .operation(operation);
        int hashCode1 = body.hashCode();
        int hashCode2 = body.hashCode();
        assertEquals(hashCode1, hashCode2);
    }

    @Test
    void testToString() {
        LigneAnnuaireEtendueBody body = new LigneAnnuaireEtendueBody()
            .periodeEffet(periodeEffet)
            .informationAdressage(informationAdressage)
            .operation(operation);
        String result = body.toString();

        assertTrue(result.replaceAll("\\s+", "").contains("periodeEffet:" + periodeEffet.toString().replaceAll("\\s+", "")));
        assertTrue(
            result.replaceAll("\\s+", "").contains("informationAdressage:" + informationAdressage.toString().replaceAll("\\s+", ""))
        );
        assertTrue(result.contains("operation: " + operation));
    }

    @Test
    void testJsonSerialization() throws Exception {
        LigneAnnuaireEtendueBody body = new LigneAnnuaireEtendueBody()
            .periodeEffet(periodeEffet)
            .informationAdressage(informationAdressage)
            .operation(operation);
        String json = objectMapper.writeValueAsString(body);

        Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);

        assertEquals("2025-08-06", ((Map<String, String>) jsonMap.get("periodeEffet")).get("dateDebutEffet"));
        assertEquals("2025-12-31", ((Map<String, String>) jsonMap.get("periodeEffet")).get("dateFinEffet"));
        assertEquals("123456789", ((Map<String, String>) jsonMap.get("informationAdressage")).get("siren"));
        assertEquals("12345678900012", ((Map<String, String>) jsonMap.get("informationAdressage")).get("siret"));
        assertEquals("ROUTE123", ((Map<String, String>) jsonMap.get("informationAdressage")).get("identifiantRoutage"));
        assertEquals("SUF123", ((Map<String, String>) jsonMap.get("informationAdressage")).get("suffixeAdressage"));
        assertEquals("PLAT456", ((Map<String, String>) jsonMap.get("informationAdressage")).get("matriculePlateforme"));
        assertEquals("Creation", jsonMap.get("operation"));

        String expectedJson =
            "{\n" +
            "  \"periodeEffet\" : {\n" +
            "    \"dateDebutEffet\" : \"2025-08-06\",\n" +
            "    \"dateFinEffet\" : \"2025-12-31\"\n" +
            "  },\n" +
            "  \"informationAdressage\" : {\n" +
            "    \"siren\" : \"123456789\",\n" +
            "    \"siret\" : \"12345678900012\",\n" +
            "    \"identifiantRoutage\" : \"ROUTE123\",\n" +
            "    \"suffixeAdressage\" : \"SUF123\",\n" +
            "    \"matriculePlateforme\" : \"PLAT456\"\n" +
            "  },\n" +
            "  \"operation\" : \"Creation\"\n" +
            "}";
        assertEquals(expectedJson.replaceAll("\\s", ""), json.replaceAll("\\s", ""));
    }

    @Test
    void testJsonDeserialization() throws Exception {
        String json =
            "{\n" +
            "  \"periodeEffet\" : {\n" +
            "    \"dateDebutEffet\" : \"2025-08-06\",\n" +
            "    \"dateFinEffet\" : \"2025-12-31\"\n" +
            "  },\n" +
            "  \"informationAdressage\" : {\n" +
            "    \"siren\" : \"123456789\",\n" +
            "    \"siret\" : \"12345678900012\",\n" +
            "    \"identifiantRoutage\" : \"ROUTE123\",\n" +
            "    \"suffixeAdressage\" : \"SUF123\",\n" +
            "    \"matriculePlateforme\" : \"PLAT456\"\n" +
            "  },\n" +
            "  \"operation\" : \"Creation\"\n" +
            "}";

        LigneAnnuaireEtendueBody body = objectMapper.readValue(json, LigneAnnuaireEtendueBody.class);

        assertEquals(LocalDate.of(2025, 8, 6), body.getPeriodeEffet().getDateDebutEffet());
        assertEquals(LocalDate.of(2025, 12, 31), body.getPeriodeEffet().getDateFinEffet().get());
        assertEquals("123456789", body.getInformationAdressage().getSiren());
        assertEquals("12345678900012", body.getInformationAdressage().getSiret());
        assertEquals("ROUTE123", body.getInformationAdressage().getIdentifiantRoutage());
        assertEquals("SUF123", body.getInformationAdressage().getSuffixeAdressage());
        assertEquals("PLAT456", body.getInformationAdressage().getMatriculePlateforme());
        assertEquals(OperationEnum.CREATION, body.getOperation());
    }

    @Test
    void testJsonSerialization_NonNullFields() throws Exception {
        LigneAnnuaireEtendueBody body = new LigneAnnuaireEtendueBody();
        body.setOperation(OperationEnum.MODIFICATION);

        String json = objectMapper.writeValueAsString(body);

        Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);
        assertFalse(jsonMap.containsKey("periodeEffet"));
        assertFalse(jsonMap.containsKey("informationAdressage"));
        assertEquals("Modification", jsonMap.get("operation"));
    }

    @Test
    void testJsonSerialization_NullDateFinEffet() throws Exception {
        periodeEffet.setDateFinEffet(JsonNullable.undefined());
        LigneAnnuaireEtendueBody body = new LigneAnnuaireEtendueBody()
            .periodeEffet(periodeEffet)
            .informationAdressage(informationAdressage)
            .operation(operation);
        String json = objectMapper.writeValueAsString(body);

        Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);
        Map<String, Object> periodeEffetMap = (Map<String, Object>) jsonMap.get("periodeEffet");
        assertEquals("2025-08-06", periodeEffetMap.get("dateDebutEffet"));
        assertFalse(periodeEffetMap.containsKey("dateFinEffet"));
    }

    @Test
    void testJsonDeserialization_NullDateFinEffet() throws Exception {
        String json =
            "{\n" +
            "  \"periodeEffet\" : {\n" +
            "    \"dateDebutEffet\" : \"2025-08-06\"\n" +
            "  },\n" +
            "  \"informationAdressage\" : {\n" +
            "    \"siren\" : \"123456789\",\n" +
            "    \"siret\" : \"12345678900012\",\n" +
            "    \"identifiantRoutage\" : \"ROUTE123\",\n" +
            "    \"suffixeAdressage\" : \"SUF123\",\n" +
            "    \"matriculePlateforme\" : \"PLAT456\"\n" +
            "  },\n" +
            "  \"operation\" : \"Creation\"\n" +
            "}";

        LigneAnnuaireEtendueBody body = objectMapper.readValue(json, LigneAnnuaireEtendueBody.class);

        assertEquals(LocalDate.of(2025, 8, 6), body.getPeriodeEffet().getDateDebutEffet());
        assertEquals(body.getPeriodeEffet().getDateFinEffet(), JsonNullable.undefined());
    }

    @Test
    void testJsonSerialization_DifferentOperation() throws Exception {
        LigneAnnuaireEtendueBody body = new LigneAnnuaireEtendueBody()
            .periodeEffet(periodeEffet)
            .informationAdressage(informationAdressage)
            .operation(OperationEnum.MODIFICATION);
        String json = objectMapper.writeValueAsString(body);

        Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);
        assertEquals("Modification", jsonMap.get("operation"));
    }
}
