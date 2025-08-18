package com.generix.legalreferential.dtov2.annuaire;

import static org.junit.jupiter.api.Assertions.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import com.generix.legalreferential.dtov2.enumeration.NatureEtablissement;
import com.generix.legalreferential.dtov2.enumeration.OperationEnum;
import com.generix.legalreferential.dtov2.enumeration.StatutFlux13;
import com.generix.legalreferential.dtov2.request.CreateCodeRoutageBody;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openapitools.jackson.nullable.JsonNullable;

public class BatchImportTest {

    private BatchImport batchImport;
    private UUID idRequete;
    private Date dateDepot;
    private Date dateMajEtat;
    private String commentaire;
    private BatchImportContent contenu;
    private StatutFlux13 etatDemande;
    private ObjectMapper objectMapper;
    private SimpleDateFormat sdf;

    private BatchImportContent createMockBatchImportContent() {
        BatchImportContent content = new BatchImportContent();

        // --- Mock codesRoutage ---
        CreateCodeRoutageBody codeRoutage = new CreateCodeRoutageBody();
        codeRoutage.setNatureEtablissement(NatureEtablissement.PUBLIC);
        codeRoutage.setIdentifiantRoutage("ID123");
        codeRoutage.setSiret("12345678900011");
        codeRoutage.setTypeIdentifiantRoutage("0224");
        codeRoutage.setLibelleCodeRoutage("Libellé routage");
        codeRoutage.setGestionEngagementJuridique(true);
        codeRoutage.setEtatAdministratif(EtatAdministratifCodeRoutage.A);

        AdresseWrite adresse = new AdresseWrite();
        adresse.setLigneAdresse1(JsonNullable.of("10 Rue Exemple"));
        adresse.setLigneAdresse2(JsonNullable.of("Bat A"));
        adresse.setLigneAdresse3(JsonNullable.undefined());
        adresse.setCodePostal(JsonNullable.of("75001"));
        adresse.setSubDivisionPays(JsonNullable.undefined());
        adresse.setLocalite(JsonNullable.of("Paris"));
        adresse.setCodePays(JsonNullable.of("FR"));

        codeRoutage.setAdresse(adresse);

        // --- Mock lignesAdressage ---
        LigneAnnuaireEtendueBody ligneAnnuaire = new LigneAnnuaireEtendueBody();

        CreateLigneAnnuaireBodyPeriodeEffet periodeEffet = new CreateLigneAnnuaireBodyPeriodeEffet();
        periodeEffet.setDateDebutEffet(LocalDate.of(2025, 8, 06));
        periodeEffet.setDateFinEffet(JsonNullable.of(LocalDate.of(2025, 8, 07)));

        CreateLigneAnnuaireBodyInformationAdressage infoAdressage = new CreateLigneAnnuaireBodyInformationAdressage();
        infoAdressage.setSiren("123456789");
        infoAdressage.setSiret("12345678900011");
        infoAdressage.setIdentifiantRoutage("ID123");
        infoAdressage.setSuffixeAdressage("SUF");
        infoAdressage.setMatriculePlateforme("0213");

        ligneAnnuaire.setPeriodeEffet(periodeEffet);
        ligneAnnuaire.setInformationAdressage(infoAdressage);
        ligneAnnuaire.setOperation(OperationEnum.CREATION);

        // Affecter les listes
        content.setCodesRoutage(List.of(codeRoutage));
        content.setLignesAdressage(List.of(ligneAnnuaire));

        return content;
    }

    @BeforeEach
    void setUp() throws Exception {
        sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setTimeZone(TimeZone.getTimeZone("GMT+01:00"));

        idRequete = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        dateDepot = sdf.parse("2025-08-06");
        dateMajEtat = sdf.parse("2025-08-07");
        commentaire = "Commentaire de test";
        contenu = createMockBatchImportContent();
        etatDemande = StatutFlux13.PENDING;
        batchImport = new BatchImport();

        objectMapper = new ObjectMapper();
        objectMapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd"));
        objectMapper.setTimeZone(TimeZone.getTimeZone("GMT+01:00"));
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    @Test
    void testDefaultConstructor() {
        assertNull(batchImport.getIdRequete());
        assertNull(batchImport.getDateDepot());
        assertNull(batchImport.getContenu());
        assertNull(batchImport.getEtatDemande());
        assertNull(batchImport.getDateMajEtat());
        assertNull(batchImport.getCommentaire());
    }

    @Test
    void testParameterizedConstructor() {
        BatchImport batch = new BatchImport(idRequete, dateDepot, contenu, etatDemande, dateMajEtat, commentaire);

        assertEquals(idRequete, batch.getIdRequete());
        assertEquals(dateDepot, batch.getDateDepot());
        assertEquals(contenu, batch.getContenu());
        assertEquals(etatDemande, batch.getEtatDemande());
        assertEquals(dateMajEtat, batch.getDateMajEtat());
        assertEquals(commentaire, batch.getCommentaire());
    }

    @Test
    void testBuilderPattern() {
        BatchImport batch = new BatchImport()
            .idRequete(idRequete)
            .dateDepot(dateDepot)
            .contenu(contenu)
            .etatDemande(etatDemande)
            .dateMajEtat(dateMajEtat)
            .commentaire(commentaire);

        assertEquals(idRequete, batch.getIdRequete());
        assertEquals(dateDepot, batch.getDateDepot());
        assertEquals(contenu, batch.getContenu());
        assertEquals(etatDemande, batch.getEtatDemande());
        assertEquals(dateMajEtat, batch.getDateMajEtat());
        assertEquals(commentaire, batch.getCommentaire());
    }

    @Test
    void testSettersAndGetters() {
        batchImport.setIdRequete(idRequete);
        batchImport.setDateDepot(dateDepot);
        batchImport.setContenu(contenu);
        batchImport.setEtatDemande(etatDemande);
        batchImport.setDateMajEtat(dateMajEtat);
        batchImport.setCommentaire(commentaire);

        assertEquals(idRequete, batchImport.getIdRequete());
        assertEquals(dateDepot, batchImport.getDateDepot());
        assertEquals(contenu, batchImport.getContenu());
        assertEquals(etatDemande, batchImport.getEtatDemande());
        assertEquals(dateMajEtat, batchImport.getDateMajEtat());
        assertEquals(commentaire, batchImport.getCommentaire());
    }

    @Test
    void testEquals_SameObject() {
        assertEquals(batchImport, batchImport);
    }

    @Test
    void testEquals_NullObject() {
        assertNotEquals(null, batchImport);
    }

    @Test
    void testEquals_DifferentClass() {
        assertNotEquals(new Object(), batchImport);
    }

    @Test
    void testEquals_SameValues() {
        BatchImport batch1 = new BatchImport(idRequete, dateDepot, contenu, etatDemande, dateMajEtat, commentaire);
        BatchImport batch2 = new BatchImport(idRequete, dateDepot, contenu, etatDemande, dateMajEtat, commentaire);

        assertEquals(batch1, batch2);
        assertEquals(batch1.hashCode(), batch2.hashCode());
    }

    @Test
    void testEquals_DifferentValues() {
        BatchImport batch1 = new BatchImport(idRequete, dateDepot, contenu, etatDemande, dateMajEtat, commentaire);
        BatchImport batch2 = new BatchImport(
            UUID.randomUUID(),
            new Date(),
            new BatchImportContent(),
            null,
            new Date(),
            "Different comment"
        );

        assertNotEquals(batch1, batch2);
    }

    @Test
    void testHashCode_Consistency() {
        BatchImport batch = new BatchImport(idRequete, dateDepot, contenu, etatDemande, dateMajEtat, commentaire);
        int hashCode1 = batch.hashCode();
        int hashCode2 = batch.hashCode();
        assertEquals(hashCode1, hashCode2);
    }

    @Test
    void testToString() {
        BatchImport batch = new BatchImport(idRequete, dateDepot, contenu, etatDemande, dateMajEtat, commentaire);
        String result = batch.toString();

        assertTrue(result.contains("idRequete: " + idRequete));
        assertTrue(result.contains("dateDepot: " + dateDepot));
        String expectedContent =
            "contenu: class BatchImportContent {\n" +
            "        codesRoutage: [class CreateCodeRoutageBody {\n" +
            "            natureEtablissement: Public\n" +
            "            identifiantRoutage: ID123\n" +
            "            siret: 12345678900011\n" +
            "            typeIdentifiantRoutage: 0224\n" +
            "            libelleCodeRoutage: Libellé routage\n" +
            "            gestionEngagementJuridique: true\n" +
            "            etatAdministratif: A\n" +
            "            adresse: class AdresseWrite {\n" +
            "                ligneAdresse1: JsonNullable[10 Rue Exemple]\n" +
            "                ligneAdresse2: JsonNullable[Bat A]\n" +
            "                ligneAdresse3: JsonNullable.undefined\n" +
            "                codePostal: JsonNullable[75001]\n" +
            "                subDivisionPays: JsonNullable.undefined\n" +
            "                localite: JsonNullable[Paris]\n" +
            "                codePays: JsonNullable[FR]\n" +
            "            }\n" +
            "        }]\n" +
            "        lignesAdressage: [class LigneAnnuaireEtendueBody {\n" +
            "            periodeEffet: class CreateLigneAnnuaireBodyPeriodeEffet {\n" +
            "                dateDebutEffet: 2025-08-06\n" +
            "                dateFinEffet: JsonNullable[2025-08-07]\n" +
            "            }\n" +
            "            informationAdressage: class CreateLigneAnnuaireBodyInformationAdressage {\n" +
            "                siren: 123456789\n" +
            "                siret: 12345678900011\n" +
            "                identifiantRoutage: ID123\n" +
            "                suffixeAdressage: SUF\n" +
            "                matriculePlateforme: 0213\n" +
            "            }\n" +
            "            operation: Creation\n" +
            "        }]\n" +
            "    }";

        assertTrue(result.replaceAll("\\s", "").contains(expectedContent.replaceAll("\\s", "")));
        assertTrue(result.contains("etatDemande: " + StatutFlux13.PENDING));
        assertTrue(result.contains("dateMajEtat: " + dateMajEtat));
        assertTrue(result.contains("commentaire: " + commentaire));
    }

    @Test
    void testJsonSerialization() throws Exception {
        BatchImport batch = new BatchImport(idRequete, dateDepot, contenu, etatDemande, dateMajEtat, commentaire);
        String json = objectMapper.writeValueAsString(batch);

        // Parse JSON to verify structure
        Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);

        assertEquals(idRequete.toString(), jsonMap.get("idRequete"));
        assertEquals("2025-08-06", jsonMap.get("dateDepot"));
        assertEquals("2025-08-07", jsonMap.get("dateMajEtat"));
        assertEquals(commentaire, jsonMap.get("commentaire"));
        assertEquals(etatDemande.getValue(), jsonMap.get("etatDemande"));

        Map<String, Object> contenuMap = (Map<String, Object>) jsonMap.get("contenu");
        assertNotNull(contenuMap);
        assertInstanceOf(List.class, contenuMap.get("codesRoutage"));
        assertFalse(((List<?>) contenuMap.get("codesRoutage")).isEmpty());
        assertInstanceOf(List.class, contenuMap.get("lignesAdressage"));
        assertFalse(((List<?>) contenuMap.get("lignesAdressage")).isEmpty());

        // Verify exact JSON string
        String expectedJson =
            "{\n" +
            "  \"idRequete\" : \"123e4567-e89b-12d3-a456-426614174000\",\n" +
            "  \"dateDepot\" : \"2025-08-06\",\n" +
            "  \"contenu\" : {\n" +
            "    \"codesRoutage\" : [ {\n" +
            "      \"natureEtablissement\" : \"Public\",\n" +
            "      \"identifiantRoutage\" : \"ID123\",\n" +
            "      \"siret\" : \"12345678900011\",\n" +
            "      \"typeIdentifiantRoutage\" : \"0224\",\n" +
            "      \"libelleCodeRoutage\" : \"Libellé routage\",\n" +
            "      \"gestionEngagementJuridique\" : true,\n" +
            "      \"etatAdministratif\" : \"A\",\n" +
            "      \"adresse\" : {\n" +
            "        \"ligneAdresse1\" : {\n" +
            "          \"present\" : true\n" +
            "        },\n" +
            "        \"ligneAdresse2\" : {\n" +
            "          \"present\" : true\n" +
            "        },\n" +
            "        \"ligneAdresse3\" : {\n" +
            "          \"present\" : false\n" +
            "        },\n" +
            "        \"codePostal\" : {\n" +
            "          \"present\" : true\n" +
            "        },\n" +
            "        \"subDivisionPays\" : {\n" +
            "          \"present\" : false\n" +
            "        },\n" +
            "        \"localite\" : {\n" +
            "          \"present\" : true\n" +
            "        },\n" +
            "        \"codePays\" : {\n" +
            "          \"present\" : true\n" +
            "        }\n" +
            "      }\n" +
            "    } ],\n" +
            "    \"lignesAdressage\" : [ {\n" +
            "      \"periodeEffet\" : {\n" +
            "        \"dateDebutEffet\" : \"2025-08-06\",\n" +
            "        \"dateFinEffet\" : {\n" +
            "          \"present\" : true\n" +
            "        }\n" +
            "      },\n" +
            "      \"informationAdressage\" : {\n" +
            "        \"siren\" : \"123456789\",\n" +
            "        \"siret\" : \"12345678900011\",\n" +
            "        \"identifiantRoutage\" : \"ID123\",\n" +
            "        \"suffixeAdressage\" : \"SUF\",\n" +
            "        \"matriculePlateforme\" : \"0213\"\n" +
            "      },\n" +
            "      \"operation\" : \"Creation\"\n" +
            "    } ]\n" +
            "  },\n" +
            "  \"etatDemande\" : \"Pending\",\n" +
            "  \"dateMajEtat\" : \"2025-08-07\",\n" +
            "  \"commentaire\" : \"Commentaire de test\"\n" +
            "}";
        assertEquals(expectedJson.replaceAll("\\s", ""), json.replaceAll("\\s", ""));
    }

    @Test
    void testJsonDeserialization() throws Exception {
        String json =
            "{\n" +
            "  \"idRequete\" : \"" +
            idRequete +
            "\",\n" +
            "  \"dateDepot\" : \"2025-08-06\",\n" +
            "  \"contenu\" : {\n" +
            "    \"codesRoutage\" : [ ],\n" +
            "    \"lignesAdressage\" : [ ]\n" +
            "  },\n" +
            "  \"etatDemande\" : \"Pending\",\n" +
            "  \"dateMajEtat\" : \"2025-08-07\",\n" +
            "  \"commentaire\" : \"Commentaire de test\"\n" +
            "}";

        BatchImport batch = objectMapper.readValue(json, BatchImport.class);

        assertEquals(idRequete, batch.getIdRequete());
        assertEquals(dateDepot, batch.getDateDepot());
        assertNotNull(batch.getContenu());
        assertTrue(batch.getContenu().getCodesRoutage().isEmpty());
        assertTrue(batch.getContenu().getLignesAdressage().isEmpty());
        assertEquals(etatDemande, batch.getEtatDemande());
        assertEquals(dateMajEtat, batch.getDateMajEtat());
        assertEquals(commentaire, batch.getCommentaire());
    }

    @Test
    void testJsonSerialization_NonNullFields() throws Exception {
        BatchImport batch = new BatchImport();
        batch.setIdRequete(idRequete);
        batch.setCommentaire(commentaire);

        String json = objectMapper.writeValueAsString(batch);

        Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);
        assertEquals(idRequete.toString(), jsonMap.get("idRequete"));
        assertEquals(commentaire, jsonMap.get("commentaire"));
        assertFalse(jsonMap.containsKey("dateDepot"));
        assertFalse(jsonMap.containsKey("contenu"));
        assertFalse(jsonMap.containsKey("etatDemande"));
        assertFalse(jsonMap.containsKey("dateMajEtat"));
    }
}
