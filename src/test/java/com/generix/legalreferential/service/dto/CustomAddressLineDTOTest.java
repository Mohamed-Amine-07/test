package com.generix.legalreferential.service.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.generix.legalreferential.service.dto.custom.CustomAddressLineDTO;
import org.junit.jupiter.api.Test;

class CustomAddressLineDTOTest {

    @Test
    public void testToCsvRowWithNullValues() {
        CustomAddressLineDTO addressLineDTO = new CustomAddressLineDTO();

        addressLineDTO.setCodeLigneAdressage("AAAAAAAAAA8\t");
        addressLineDTO.setSirenDestinataire("1");
        addressLineDTO.setRaisonSocialeDestinataire("1");
        addressLineDTO.setTypeEntiteDestinataire("PUBLIQUE");
        addressLineDTO.setSiretDestinataire("1");
        addressLineDTO.setLibelleAdresse1Destinataire("5");
        addressLineDTO.setLibelleAdresse2Destinataire(null);
        addressLineDTO.setLibelleAdresse3Destinataire(null);
        addressLineDTO.setCodePostalDestinataire("1");
        addressLineDTO.setLibelleCommuneDestinataire("1");
        addressLineDTO.setLibellePaysDestinataire("1");
        addressLineDTO.setCodeRoutageDestinataire("1");
        addressLineDTO.setLibelleCodeRoutageDestinataire("1");
        addressLineDTO.setTypeCodeRoutageDestinataire("DUNS");
        addressLineDTO.setTypeDestinatairePlateforme("PPF");
        addressLineDTO.setIdentifiantDestinatairePlateforme("1");
        addressLineDTO.setRaisonSocialePlateforme("AAAAAAAAAA");
        addressLineDTO.setDateDebutUtilisationPlateforme("1970-01-01");
        addressLineDTO.setDateFinUtilisationPlateforme("1970-01-01");
        addressLineDTO.setStatutEngagement(false);
        addressLineDTO.setStatutService(false);
        addressLineDTO.setGestionEngagementService(false);
        addressLineDTO.setStatutMoa(false);
        addressLineDTO.setStatutMoaUnique(false);
        addressLineDTO.setGestionStatutMisePaiement(false);

        String expectedCsvRow =
            "AAAAAAAAAA8\t;1;1;PUBLIQUE;1;5;;;1;1;1;1;1;DUNS;PPF;1;AAAAAAAAAA;1970-01-01;1970-01-01;false;false;false;false;false;false";

        assertEquals(expectedCsvRow, addressLineDTO.toCsvRow());
    }
}
