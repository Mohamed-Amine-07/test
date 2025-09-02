package com.generix.legalreferential.servicev2.impl;

import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import com.generix.legalreferential.dtov2.request.CreateCodeRoutageBody;
import org.junit.jupiter.api.Test;
import org.openapitools.jackson.nullable.JsonNullable;
import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.Collections;

import static com.generix.legalreferential.shared.Constants.TYPE_IDENTIFIANT_ROUTAGE_CODE;
import static com.generix.legalreferential.shared.Constants.TYPE_IDENTIFIANT_SIREN;
import static com.generix.legalreferential.shared.Constants.TYPE_IDENTIFIANT_SIRET;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ExtentionFlux13XmlGeneratorTest {

    // Helper to parse XML file to Document
    private Document parseXmlFile(File file) throws Exception {
        return DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file);
    }

    @Test
    public void convertBatchImportContentToXml_createsFileWithCorrectStructure() throws Exception {
        BatchImportContent content = new BatchImportContent();

        // Setup some codes routage
        CreateCodeRoutageBody code = new CreateCodeRoutageBody();
        code.setEtatAdministratif(EtatAdministratifCodeRoutage.A);
        code.setSiret("12345678901234");
        code.setIdentifiantRoutage("ID_ROUT");
        code.setLibelleCodeRoutage("Libelle");
        AdresseWrite adresse = mock(AdresseWrite.class);
        when(adresse.getLigneAdresse1()).thenReturn(JsonNullable.of("Line1"));
        when(adresse.getLigneAdresse2()).thenReturn(JsonNullable.of("Line2"));
        when(adresse.getLigneAdresse3()).thenReturn(JsonNullable.of("Line3"));
        when(adresse.getLocalite()).thenReturn(JsonNullable.of("Locality"));
        when(adresse.getCodePostal()).thenReturn(JsonNullable.of("CP123"));
        when(adresse.getSubDivisionPays()).thenReturn(JsonNullable.of("SubDiv"));
        when(adresse.getCodePays()).thenReturn(JsonNullable.of("CodePays"));
        code.setAdresse(adresse);

        content.setCodesRoutage(Collections.singletonList(code));

        // Setup some lignes adressage
        LigneAnnuaireEtendueBody line = new LigneAnnuaireEtendueBody();
        line.setOperation(OperationEnum.CREATION);

        CreateLigneAnnuaireBodyPeriodeEffet periode = new CreateLigneAnnuaireBodyPeriodeEffet();
        periode.setDateDebutEffet(LocalDate.of(2023, 1, 1));
        periode.setDateFinEffet(JsonNullable.of(LocalDate.of(2023, 12, 31)));
        line.setPeriodeEffet(periode);

        CreateLigneAnnuaireBodyInformationAdressage info = new CreateLigneAnnuaireBodyInformationAdressage();
        info.setSiren("123456789");
        info.setSiret("12345678901234");
        info.setIdentifiantRoutage("ID_ROUT");
        info.setSuffixeAdressage("A");
        info.setMatriculePlateforme("PLT1");
        line.setInformationAdressage(info);

        content.setLignesAdressage(Collections.singletonList(line));

        String tempFilePath = Files.createTempFile("testFlux13", ".xml").toFile().getAbsolutePath();

        File file = ExtentionFlux13XmlGenerator.convertBatchImportContentToXml(content, tempFilePath);
        assertTrue(file.exists());

        Document doc = parseXmlFile(file);
        Element root = doc.getDocumentElement();

        assertEquals("AnnuaireActualisation", root.getTagName());
        assertEquals("annuaire-common", root.getAttribute("xmlns:ac"));
        assertEquals("http://www.w3.org/2001/XMLSchema-instance", root.getAttribute("xmlns:xsi"));

        // Check BlocCodesRoutage
        NodeList blocCodesList = root.getElementsByTagName("BlocCodesRoutage");
        assertEquals(1, blocCodesList.getLength());

        NodeList codesRoutageNodes = ((Element) blocCodesList.item(0)).getElementsByTagName("CodesRoutage");
        assertEquals(1, codesRoutageNodes.getLength());

        Element codeElement = (Element) codesRoutageNodes.item(0);
        assertEquals("A", getChildElementText(codeElement, "Statut"));
        assertEquals("12345678901234", getChildElementText(codeElement, "IdSIRET"));
        assertEquals("ID_ROUT", getChildElementText(codeElement, "IdRoutage"));
        assertEquals("Libelle", getChildElementText(codeElement, "Nom"));
        assertEquals("Line1", getChildElementText(codeElement, "LigneAdresse1"));
        assertEquals("Line2", getChildElementText(codeElement, "LigneAdresse2"));
        assertEquals("Line3", getChildElementText(codeElement, "LigneAdresse3"));
        assertEquals("Locality", getChildElementText(codeElement, "Localite"));
        assertEquals("CP123", getChildElementText(codeElement, "CP"));
        assertEquals("SubDiv", getChildElementText(codeElement, "SubdivisionPays"));
        assertEquals("CodePays", getChildElementText(codeElement, "CodePays"));

        // Check BlocLignesAnnuaire
        NodeList blocLignesList = root.getElementsByTagName("BlocLignesAnnuaire");
        assertEquals(1, blocLignesList.getLength());

        NodeList lignesNodes = ((Element) blocLignesList.item(0)).getElementsByTagName("LigneAnnuaire");
        assertEquals(1, lignesNodes.getLength());

        Element ligneElement = (Element) lignesNodes.item(0);
        assertEquals("D", getChildElementText(ligneElement, "Nature")); // CREATION mapped to D
        assertEquals("PLT1", getChildElementText(ligneElement, "IdPlateforme"));

        // Check DateEffet
        Element dateEffetEl = (Element) ligneElement.getElementsByTagName("DateEffet").item(0);
        assertEquals("20230101", getChildElementText(dateEffetEl, "DateDebut"));
        assertEquals("20231231", getChildElementText(dateEffetEl, "DateFin"));

        // Check InfoAdressage
        Element infoAdressageEl = (Element) ligneElement.getElementsByTagName("InfoAdressage").item(0);
        Element identifiantEl = (Element) infoAdressageEl.getElementsByTagName("Identifiant").item(0);
        assertEquals("123456789", getChildElementTextWithQualifier(identifiantEl, "IdLinSIREN", "qualifiant", TYPE_IDENTIFIANT_SIREN));
        assertEquals("12345678901234", getChildElementTextWithQualifier(identifiantEl, "IdLinSIRET", "qualifiant", TYPE_IDENTIFIANT_SIRET));
        assertEquals(
            "ID_ROUT",
            getChildElementTextWithQualifier(identifiantEl, "IdLinRoutage", "qualifiant", TYPE_IDENTIFIANT_ROUTAGE_CODE)
        );
        assertEquals("A", getChildElementText(identifiantEl, "Suffixe"));

        // Clean up temp file
        file.delete();
    }

    @Test
    public void convertBatchImportContentToXml_handlesEmptyContentGracefully() throws Exception {
        BatchImportContent content = new BatchImportContent();
        content.setCodesRoutage(Collections.emptyList());
        content.setLignesAdressage(Collections.emptyList());

        String tempFilePath = Files.createTempFile("emptyFlux13", ".xml").toFile().getAbsolutePath();
        File file = ExtentionFlux13XmlGenerator.convertBatchImportContentToXml(content, tempFilePath);

        assertTrue(file.exists());

        Document doc = parseXmlFile(file);
        Element root = doc.getDocumentElement();

        assertEquals("AnnuaireActualisation", root.getTagName());

        // Should have no BlocCodesRoutage or BlocLignesAnnuaire nodes
        assertEquals(0, root.getElementsByTagName("BlocCodesRoutage").getLength());
        assertEquals(0, root.getElementsByTagName("BlocLignesAnnuaire").getLength());

        file.delete();
    }

    @Test
    public void formatDate_shouldConvertCorrectly() throws Exception {
        var method = ExtentionFlux13XmlGenerator.class.getDeclaredMethod("formatDate", String.class);
        method.setAccessible(true);

        assertEquals("20230805", method.invoke(null, "2023-08-05"));
        //        assertNull(method.invoke(null, null));
        assertNull(method.invoke(null, ""));
        assertNull(method.invoke(null, "invalid-date"));
    }

    @Test
    public void mapNature_shouldReturnCorrectString() throws Exception {
        var method = ExtentionFlux13XmlGenerator.class.getDeclaredMethod("mapNature", OperationEnum.class);
        method.setAccessible(true);

        assertEquals("D", method.invoke(null, OperationEnum.CREATION));
        assertEquals("D", method.invoke(null, OperationEnum.MODIFICATION));
        assertEquals("M", method.invoke(null, OperationEnum.ANNULATION));
        assertNull(method.invoke(null, (Object) null));
    }

    // Helper to get child element text content
    private String getChildElementText(Element parent, String childName) {
        NodeList nodes = parent.getElementsByTagName(childName);
        if (nodes.getLength() == 0) return null;
        return nodes.item(0).getTextContent();
    }

    // Helper to get child element text content if attribute qualifier matches expected
    private String getChildElementTextWithQualifier(Element parent, String childName, String qualifierName, String qualifierValue) {
        NodeList nodes = parent.getElementsByTagName(childName);
        for (int i = 0; i < nodes.getLength(); i++) {
            Element el = (Element) nodes.item(i);
            if (qualifierValue.equals(el.getAttribute(qualifierName))) {
                return el.getTextContent();
            }
        }
        return null;
    }
}
