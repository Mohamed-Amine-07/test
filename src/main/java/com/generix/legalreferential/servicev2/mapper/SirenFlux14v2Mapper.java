package com.generix.legalreferential.servicev2.mapper;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import com.generix.legalreferential.dtov2.flux14v2.SirenFlux14v2DTO;
import com.generix.legalreferential.dtov2.flux14v2.SirenPutRequest;
import com.generix.legalreferential.dtov2.flux14v2.TypeEntite;
import org.springframework.stereotype.Component;

/**
 * Mapper for Siren Flux 14 v2 operations
 */
@Component
public class SirenFlux14v2Mapper {

    /**
     * Convert SirenPutRequest to SirenFlux14v2DTO
     */
    public SirenFlux14v2DTO toDTO(SirenPutRequest request) {
        if (request == null) {
            return null;
        }

        SirenFlux14v2DTO dto = new SirenFlux14v2DTO();

        // Extract values from wrapper classes
        if (request.getIdInstance() != null) {
            dto.setIdInstance(request.getIdInstance().getValue().longValue());
        }

        if (request.getSiren() != null) {
            dto.setSiren(request.getSiren().getValue());
        }

        if (request.getRaisonSociale() != null) {
            dto.setRaisonSociale(request.getRaisonSociale().getValue());
        }

        // Direct enum mapping
        dto.setMotif(request.getMotif());

        if (request.getStatut() != null) {
            Statut inStatut = request.getStatut();
            if (inStatut == Statut.I) {
                dto.setStatut(Statut.C);
            } else {
                dto.setStatut(inStatut);
            }
        }
        dto.setTypeEntite(request.getTypeEntite());
        dto.setDiffusible(request.getDiffusible());

        return dto;
    }

    /**
     * Convert SirenFlux14v2DTO to Siren entity
     */
    public Siren toEntity(SirenFlux14v2DTO dto) {
        if (dto == null) {
            return null;
        }

        Siren siren = new Siren();
        siren.setInstanceID(dto.getIdInstance());
        siren.setSiren(dto.getSiren());
        siren.setCompanyName(dto.getRaisonSociale());
        siren.setStatus(dto.getStatut());
        siren.setDiffusible(dto.getDiffusible());

        // Convert TypeEntite to TypeEntiteDestinataire
        if (dto.getTypeEntite() != null) {
            siren.setEntityType(mapTypeEntiteToEntity(dto.getTypeEntite()));
        }

        return siren;
    }

    /**
     * Map TypeEntite v2 to TypeEntiteDestinataire entity enum
     */
    private TypeEntiteDestinataire mapTypeEntiteToEntity(TypeEntite typeEntite) {
        if (typeEntite == null) {
            return TypeEntiteDestinataire.PUBLIQUE; // Default
        }

        switch (typeEntite) {
            case P:
                return TypeEntiteDestinataire.PUBLIQUE;
            case A:
                return TypeEntiteDestinataire.ASSUJETTI;
            default:
                throw new IllegalArgumentException("Unknown typeEntite: " + typeEntite);
        }
    }
}
