package com.generix.legalreferential.servicev2.impl;

import static com.generix.legalreferential.shared.Constants.*;

import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.OperationEnum;
import com.generix.legalreferential.dtov2.request.CreateCodeRoutageBody;
import jakarta.validation.Valid;
import java.io.BufferedWriter;
import java.io.File;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

@Component
public class ExtentionFlux13XmlGenerator {

    /**
     * Converts the provided BatchImportContent object into an XML file and writes it to the specified file path. The generated XML includes
     * structured data from the BatchImportContent object, such as routing codes and address lines.
     *
     * @param content  the BatchImportContent object containing data to be converted to XML
     * @param filePath the path of the file where the XML content will be written
     * @return the File object referencing the created XML file
     * @throws Exception if an error occurs during the XML creation or file writing process
     */
    public static File convertBatchImportContentToXml(BatchImportContent content, String filePath) throws Exception {
        Document doc = createDocument();
        Element root = createRootElement(doc);
        doc.appendChild(root);

        appendBlocCodesRoutage(doc, root, content);
        appendBlocLignesAnnuaire(doc, root, content);

        return writeDocumentToFile(doc, filePath);
    }

    // 1. Init Document
    private static Document createDocument() throws Exception {
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        return builder.newDocument();
    }

    // 2. Create root <AnnuaireActualisation>
    private static Element createRootElement(Document doc) {
        Element root = doc.createElement("AnnuaireActualisation");
        root.setAttribute("xmlns:ac", "annuaire-common");
        root.setAttribute("xmlns:xsi", "http://www.w3.org/2001/XMLSchema-instance");
        return root;
    }

    // 3. Append BlocCodesRoutage
    private static void appendBlocCodesRoutage(Document doc, Element parent, BatchImportContent content) {
        if (content.getCodesRoutage() == null || content.getCodesRoutage().isEmpty()) return;

        Element blocCodes = doc.createElement("BlocCodesRoutage");
        for (CreateCodeRoutageBody code : content.getCodesRoutage()) {
            blocCodes.appendChild(createCodeRoutageElement(doc, code));
        }
        parent.appendChild(blocCodes);
    }

    // 4. Append BlocLignesAnnuaire
    private static void appendBlocLignesAnnuaire(Document doc, Element parent, BatchImportContent content) {
        if (CollectionUtils.isEmpty(content.getLignesAdressage())) return;

        Element blocLignes = doc.createElement("BlocLignesAnnuaire");
        for (LigneAnnuaireEtendueBody line : content.getLignesAdressage()) {
            blocLignes.appendChild(createLigneAnnuaireElement(doc, line));
        }
        parent.appendChild(blocLignes);
    }

    // 5. Create <CodesRoutage> element
    private static Element createCodeRoutageElement(Document doc, CreateCodeRoutageBody code) {
        Element el = doc.createElement("CodesRoutage");

        addElement(doc, el, "Statut", code.getEtatAdministratif() != null ? code.getEtatAdministratif().name() : null);
        addElementWithQualifier(doc, el, "IdSIRET", code.getSiret(), TYPE_IDENTIFIANT_SIRET);
        addElementWithQualifier(doc, el, "IdRoutage", code.getIdentifiantRoutage(), TYPE_IDENTIFIANT_ROUTAGE_CODE);
        addElement(doc, el, "Nom", code.getLibelleCodeRoutage());

        if (code.getAdresse() != null) {
            AdresseWrite adresse = code.getAdresse();
            adresse.getLigneAdresse1().ifPresent(val -> addElement(doc, el, "LigneAdresse1", val));
            adresse.getLigneAdresse2().ifPresent(val -> addElement(doc, el, "LigneAdresse2", val));
            adresse.getLigneAdresse3().ifPresent(val -> addElement(doc, el, "LigneAdresse3", val));
            adresse.getLocalite().ifPresent(val -> addElement(doc, el, "Localite", val));
            adresse.getCodePostal().ifPresent(val -> addElement(doc, el, "CP", val));
            adresse.getSubDivisionPays().ifPresent(val -> addElement(doc, el, "SubdivisionPays", val));
            adresse.getCodePays().ifPresent(val -> addElement(doc, el, "CodePays", val));
        }

        return el;
    }

    // 6. Create <LigneAnnuaire> element
    private static Element createLigneAnnuaireElement(Document doc, LigneAnnuaireEtendueBody line) {
        Element el = doc.createElement("LigneAnnuaire");

        addElement(doc, el, "Nature", mapNature(line.getOperation()));
        el.appendChild(createDateEffetElement(doc, line.getPeriodeEffet()));
        el.appendChild(createInfoAdressageElement(doc, line.getInformationAdressage()));
        Optional.ofNullable(line.getInformationAdressage()).ifPresent(info -> addElement(doc, el, "IdPlateforme", info.getMatriculePlateforme()));


        return el;
    }

    // 7. Create <DateEffet>
    private static Element createDateEffetElement(Document doc, @Valid CreateLigneAnnuaireBodyPeriodeEffet periode) {
        Element el = doc.createElement("DateEffet");

        addElement(doc, el, "DateDebut", formatDate(periode.getDateDebutEffet().toString()));

        // Handle JsonNullable<LocalDate> properly
        String dateFinString = null;
        if (periode.getDateFinEffet() != null && periode.getDateFinEffet().isPresent()) {
            dateFinString = periode.getDateFinEffet().get().toString();
        }
        addElement(doc, el, "DateFin", formatDate(dateFinString));

        return el;
    }

    // 8. Create <InfoAdressage>
    private static Element createInfoAdressageElement(Document doc, @Valid CreateLigneAnnuaireBodyInformationAdressage info) {
        Element infoEl = doc.createElement("InfoAdressage");
        Element identifiantEl = doc.createElement("Identifiant");

        addElementWithQualifier(doc, identifiantEl, "IdLinSIREN", info.getSiren(), TYPE_IDENTIFIANT_SIREN);
        addElementWithQualifier(doc, identifiantEl, "IdLinSIRET", info.getSiret(), TYPE_IDENTIFIANT_SIRET);
        addElementWithQualifier(doc, identifiantEl, "IdLinRoutage", info.getIdentifiantRoutage(), TYPE_IDENTIFIANT_ROUTAGE_CODE);
        addElement(doc, identifiantEl, "Suffixe", info.getSuffixeAdressage());

        infoEl.appendChild(identifiantEl);
        return infoEl;
    }

    // 9. Write Document to File
    private static File writeDocumentToFile(Document doc, String filePath) throws Exception {
        doc.setXmlStandalone(true);

        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.VERSION, "5.0");
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");

        StringWriter stringWriter = new StringWriter();
        transformer.transform(new DOMSource(doc), new StreamResult(stringWriter));
        String xmlContent = stringWriter.toString();

        xmlContent = xmlContent.replaceFirst("\\s+standalone=\"[^\"]*\"", "");
        xmlContent = xmlContent.replaceFirst("\\?>", "?>\n");

        File file = new File(filePath);
        try (BufferedWriter writer = Files.newBufferedWriter(file.toPath(), StandardCharsets.UTF_8)) {
            writer.write(xmlContent);
        }

        return file;
    }

    // add simple element
    private static void addElement(Document doc, Element parent, String name, String value) {
        if (value != null && !value.isEmpty()) {
            Element el = doc.createElement(name);
            el.setTextContent(value);
            parent.appendChild(el);
        }
    }

    // add element with qualifier attribute
    private static void addElementWithQualifier(Document doc, Element parent, String name, String value, String qualifier) {
        if (value != null && !value.isEmpty()) {
            Element el = doc.createElement(name);
            el.setAttribute("qualifiant", qualifier);
            el.setTextContent(value);
            parent.appendChild(el);
        }
    }

    // format date yyyy-MM-dd → yyyyMMdd
    private static String formatDate(String date) {
        if (StringUtils.isBlank(date)) return null;
        try {
            return LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-dd")).format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        } catch (Exception e) {
            return null;
        }
    }

    // map Operation enum to string
    private static String mapNature(OperationEnum op) {
        if (op == null) return null;
        return switch (op) {
            case CREATION, MODIFICATION -> "D";
            case ANNULATION -> "M";
        };
    }
}
