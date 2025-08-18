package com.generix.legalreferential.servicev2.flux14v2.mapper;

import com.generix.legalreferential.dtov2.flux14v2.RoutingCodePutRequest;
import com.generix.legalreferential.service.dto.custom.flux14.v1.Flux14AdresseDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14RoutingCodeDTO;
import org.springframework.stereotype.Component;

/**
 * Mapper for converting between Flux14v2 and Flux14v1 DTOs for Routing Code.
 */
@Component
public class RoutingCodeFlux14MapperV2 {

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

        // Map statut enum
        if (v2Request.getStatut() != null) {
            v1DTO.setStatut(v2Request.getStatut());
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
     */
    private Flux14AdresseDTO mapAdresseV2ToV1(com.generix.legalreferential.dtov2.flux14v2.Adresse v2Adresse) {
        if (v2Adresse == null) {
            return null;
        }

        Flux14AdresseDTO v1Adresse = new Flux14AdresseDTO();

        v1Adresse.setLigneAdresse1(v2Adresse.getLigneAdresse1());
        v1Adresse.setLigneAdresse2(v2Adresse.getLigneAdresse2());
        v1Adresse.setLigneAdresse3(v2Adresse.getLigneAdresse3());
        v1Adresse.setLocalite(v2Adresse.getLocalite());
        v1Adresse.setCodePostal(v2Adresse.getCodePostal());
        v1Adresse.setSubDivisionPays(v2Adresse.getSubDivisionPays());
        v1Adresse.setCodePays(v2Adresse.getCodePays());

        return v1Adresse;
    }
}
