package com.generix.legalreferential.service.dto.custom.flux13;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.generix.legalreferential.domain.enumeration.NatureEtablissement;
import com.generix.legalreferential.domain.enumeration.Operation;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAdresseDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.InformationAdressageDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.PeriodeEffetDTO;
import com.generix.legalreferential.service.mapper.flux13.AnnuaireActualisationDtoXmlMapper;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class AnnuaireActualisationXmlDTOTest {

    private static JAXBContext jaxbContext;

    @BeforeAll
    static void setUp() throws JAXBException {
        jaxbContext = JAXBContext.newInstance(AnnuaireActualisationXmlDTO.class);
    }

    @NotNull
    private static LigneAnnuaireRequestDTO getLigneAnnuaireRequestDTO() {
        LigneAnnuaireRequestDTO ligne = new LigneAnnuaireRequestDTO();
        ligne.setOperation(Operation.Creation);

        PeriodeEffetDTO periode = new PeriodeEffetDTO();
        periode.setDateDebutEffet("2023-01-01");
        periode.setDateFinEffet("2023-01-31");
        ligne.setPeriodeEffet(periode);

        InformationAdressageDTO info = new InformationAdressageDTO();
        info.setSiren("702042755");
        info.setSiret("70204275500240");
        info.setIdentifiantRoutage("dcsc456sdcsdcs556");
        info.setSuffixeAdressage("00000");
        info.setMatriculePlateforme("0145");
        ligne.setInformationAdressage(info);

        return ligne;
    }

    @NotNull
    private static CodeRoutageRequestDTO getCodeRoutageRequestDTO() {
        CodeRoutageRequestDTO code = new CodeRoutageRequestDTO();
        code.setNatureEtablissement(NatureEtablissement.Privée);
        code.setIdentifiantRoutage("dcsc456sdcsdcs556");
        code.setSiret("70204275500240");
        code.setTypeIdentifiantRoutage("0224");
        code.setLibelleCodeRoutage("Libellé Code routage");
        code.setGestionEngagementJuridique(true);
        code.setEtatAdministratif(Statut.A);

        AnnuaireAdresseDTO adresse = new AnnuaireAdresseDTO();
        adresse.setLigneAdresse1("16 BIS RUE HENRI BARBUSSE");
        adresse.setLigneAdresse2("CEDEX 1");
        adresse.setLigneAdresse3("Bâtiment le Callipso");
        adresse.setCodePostal("38100");
        adresse.setSubDivisionPays("Bretagne");
        adresse.setLocalite("Grenoble");
        adresse.setCodePays("FR");
        adresse.setLibellePays("France");
        code.setAdresse(adresse);

        return code;
    }

    @Test
    void testMarshall() throws JAXBException {
        AnnuaireActualisationRequestDTO dto = new AnnuaireActualisationRequestDTO();
        dto.setCodesRoutage(List.of(getCodeRoutageRequestDTO()));
        dto.setLignesAdressage(List.of(getLigneAnnuaireRequestDTO()));

        AnnuaireActualisationXmlDTO xmlDTO = AnnuaireActualisationDtoXmlMapper.INSTANCE.mapToAnnuaireActualisationXmlDTO(dto);
        xmlDTO.setXmlnsAc("custom-annuaire");
        xmlDTO.setXmlnsXsi("http://www.w3.org/2001/XMLSchema-instance");

        StringWriter writer = new StringWriter();
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        marshaller.marshal(xmlDTO, writer);

        String xmlOutput = writer.toString();
        assertNotNull(xmlOutput);
        assertTrue(xmlOutput.contains("<AnnuaireActualisation"));
        assertTrue(xmlOutput.contains("xmlns:ac=\"custom-annuaire\""));
        assertTrue(xmlOutput.contains("xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\""));
    }

    @Test
    void testUnmarshall() throws JAXBException {
        String xmlInput =
            "  <AnnuaireActualisation xmlns:ac=\"annuaire-common\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\">\n" +
                "                <BlocCodesRoutage></BlocCodesRoutage>\n" +
                "                <BlocLignesAnnuaire></BlocLignesAnnuaire>\n" +
                "            </AnnuaireActualisation>";

        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        AnnuaireActualisationXmlDTO dto = (AnnuaireActualisationXmlDTO) unmarshaller.unmarshal(new StringReader(xmlInput));

        assertNotNull(dto);
        assertEquals("annuaire-common", dto.getXmlnsAc());
        assertEquals("http://www.w3.org/2001/XMLSchema-instance", dto.getXmlnsXsi());
        assertNotNull(dto.getBlocCodesRoutage());
        assertNotNull(dto.getBlocLignesAnnuaire());
    }
}
