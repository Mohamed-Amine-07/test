package com.generix.legalreferential.servicev2.flux14v2.mapper;

import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.dtov2.flux14v2.RoutingCodePutRequest;
import com.generix.legalreferential.service.dto.custom.flux14.v1.Flux14AdresseDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14RoutingCodeDTO;
import com.generix.legalreferential.servicev2.flux14v2.SiretFlux14v2ServiceImpl;
import org.slf4j.*;
import org.springframework.stereotype.Component;

/**
 * Mapper for converting between Flux14v2 and Flux14v1 DTOs for Routing Code.
 */
@Component
public class RoutingCodeFlux14MapperV2 {

    private static final Logger log = LoggerFactory.getLogger(SiretFlux14v2ServiceImpl.class);

    /**
     * Convert v2 RoutingCodePutRequest to v1 RequestFlux14RoutingCodeDTO
     */
    public RequestFlux14RoutingCodeDTO toV1DTO(RoutingCodePutRequest v2Request) {
        if (v2Request == null) {
            return null;
        }

        RequestFlux14RoutingCodeDTO v1DTO = new RequestFlux14RoutingCodeDTO();

        // Map basic fields
        if (v2Request.getIdInstance() != null) {
            v1DTO.setIdInstance(v2Request.getIdInstance().getValue().longValue());
        }

        // Map motif enum
        if (v2Request.getMotif() != null) {
            v1DTO.setMotif(v2Request.getMotif());
        }

        // Map statut enum (map I -> F for Flux14 consistency)
        if (v2Request.getStatut() != null) {
            Statut inStatut = v2Request.getStatut();
            if (inStatut == Statut.I) {
                v1DTO.setStatut(Statut.F);
            } else {
                v1DTO.setStatut(inStatut);
            }
        }

        // Map siret
        if (v2Request.getSiret() != null && v2Request.getSiret().getValue() != null) {
            v1DTO.setSiret(v2Request.getSiret().getValue());
        }

        // Map identifiant routage
        if (v2Request.getIdentifiantRoutage() != null && v2Request.getIdentifiantRoutage().getValue() != null) {
            v1DTO.setIdentifiantRoutage(v2Request.getIdentifiantRoutage().getValue());
        }

        // Map libelle code routage
        if (v2Request.getLibelleCodeRoutage() != null && v2Request.getLibelleCodeRoutage().getValue() != null) {
            v1DTO.setLibelleCodeRoutage(v2Request.getLibelleCodeRoutage().getValue());
        }

        // Map address
        if (v2Request.getAdresse() != null) {
            v1DTO.setAdresse(mapAdresseV2ToV1(v2Request.getAdresse()));
        }

        // Map gestion engagement juridique
        v1DTO.setGestionEngagementJuridique(v2Request.getGestionEngagementJuridique());

        return v1DTO;
    }

    /**
     * Map v2 Adresse to v1 Flux14AdresseDTO
     * For Flux 14, address fields are optional and invalid fields are ignored
     */
    private Flux14AdresseDTO mapAdresseV2ToV1(com.generix.legalreferential.dtov2.flux14v2.Adresse v2Adresse) {
        if (v2Adresse == null) {
            return null;
        }

        Flux14AdresseDTO v1Adresse = new Flux14AdresseDTO();

        // Map address fields only if they are valid according to business rules
        // For Flux 14, we ignore invalid address fields instead of rejecting the whole request
        v1Adresse.setLigneAdresse1(validateAndGetAddressField(v2Adresse.getLigneAdresse1(), 255, "ligneAdresse1"));
        v1Adresse.setLigneAdresse2(validateAndGetAddressField(v2Adresse.getLigneAdresse2(), 255, "ligneAdresse2"));
        v1Adresse.setLigneAdresse3(validateAndGetAddressField(v2Adresse.getLigneAdresse3(), 255, "ligneAdresse3"));
        v1Adresse.setLocalite(validateAndGetAddressField(v2Adresse.getLocalite(), 255, "localite"));
        v1Adresse.setCodePostal(validateAndGetAddressField(v2Adresse.getCodePostal(), 10, "codePostal"));
        v1Adresse.setSubDivisionPays(validateAndGetAddressField(v2Adresse.getSubDivisionPays(), 255, "subDivisionPays"));
        v1Adresse.setCodePays(validateAndGetAddressField(v2Adresse.getCodePays(), 2, "codePays"));

        return v1Adresse;
    }

    /**
     * Validates an address field and returns it if valid, null if invalid
     * For Flux 14, invalid address fields are ignored rather than causing validation errors
     */
    private String validateAndGetAddressField(String value, int maxLength, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        // Check length constraint
        if (value.length() > maxLength) {
            log.warn("Address field '{}' exceeds maximum length of {} characters, ignoring field for Flux 14", fieldName, maxLength);
            return null;
        }

        // For codePostal, check if it contains only digits (if not empty)
        if ("codePostal".equals(fieldName) && !value.matches("^[0-9]{2,10}$")) {
            log.warn("Address field '{}' must contain only digits (2–10 characters), ignoring field for Flux 14", fieldName);
            return null;
        }

        // For codePays, check if it's exactly 2 characters
        if ("codePays".equals(fieldName) && value.length() != 2) {
            log.warn("Address field '{}' is not exactly 2 characters, ignoring field for Flux 14", fieldName);
            return null;
        }

        return value;
    }
}
