package com.generix.legalreferential.servicev2.mapper;

import com.generix.legalreferential.domain.TrackingFlux14;
import com.generix.legalreferential.dtov2.flux14v2.*;
import com.generix.legalreferential.web.rest.errors.InvalidEnumValueException;
import org.springframework.stereotype.Component;

/**
 * Mapper for TrackingFlux14 operations
 */
@Component
public class TrackingFlux14Mapper {

    /**
     * Convert TrackingFlux14Request to TrackingFlux14 entity
     */
    public TrackingFlux14 toEntity(TrackingFlux14Request request) {
        if (request == null) {
            return null;
        }

        TrackingFlux14 entity = new TrackingFlux14();

        entity.setHorodateProduction(request.getHorodateProduction());
        entity.setDateDebutIntegration(request.getDateDebutIntegration());
        entity.setDateFinIntegration(request.getDateFinIntegration());
        entity.setTypeFlux(mapFlux14TypeToEntity(request.getTypeFlux()));

        if (request.getResult() != null) {
            TrackingFlux14Result result = request.getResult();
            entity.setStatut(mapTrackingFlux14StatusToEntity(result.getStatut()));
            entity.setSirenCount(result.getSiren());
            entity.setSiretCount(result.getSiret());
            entity.setCodeRoutageCount(result.getCodeRoutage());
            entity.setLigneAdressageCount(result.getLigneAdressage());
            entity.setPdpCount(result.getPdp());
            entity.setTotalCount(result.getTotal());
            entity.setErrorsCount(result.getErrors());
        }

        return entity;
    }

    /**
     * Map Flux14Type DTO to entity enum
     */
    private Flux14Type mapFlux14TypeToEntity(Flux14Type dtoType) {
        if (dtoType == null) {
            return null;
        }

        switch (dtoType) {
            case FULL:
                return Flux14Type.FULL;
            case DIFFERENTIEL:
                return Flux14Type.DIFFERENTIEL;
            default:
                throw InvalidEnumValueException.forEnum("Flux14Type", dtoType.getValue(), "Différentiel , Full");
        }
    }

    /**
     * Map TrackingFlux14Status DTO to entity enum
     */
    private TrackingFlux14Status mapTrackingFlux14StatusToEntity(TrackingFlux14Status dtoStatus) {
        if (dtoStatus == null) {
            return null;
        }

        switch (dtoStatus) {
            case TOTAL:
                return TrackingFlux14Status.TOTAL;
            case PARTIEL:
                return TrackingFlux14Status.PARTIEL;
            default:
                throw InvalidEnumValueException.forEnum("TrackingFlux14Status", dtoStatus.getValue(), "Partiel , Total");
        }
    }
    public TrackingFlux14DTO toDto(TrackingFlux14 e) {
        if (e == null) return null;

        return new TrackingFlux14DTO()
            .withId(e.getId())
            .withHorodateProduction(e.getHorodateProduction())
            .withDateDebutIntegration(e.getDateDebutIntegration())
            .withDateFinIntegration(e.getDateFinIntegration())
            .withTypeFlux(e.getTypeFlux())     // mêmes enums côté entité/DTO
            .withStatut(e.getStatut())
            .withSirenCount(nullToZero(e.getSirenCount()))
            .withSiretCount(nullToZero(e.getSiretCount()))
            .withCodeRoutageCount(nullToZero(e.getCodeRoutageCount()))
            .withLigneAdressageCount(nullToZero(e.getLigneAdressageCount()))
            .withPdpCount(nullToZero(e.getPdpCount()))
            .withTotalCount(nullToZero(e.getTotalCount()))
            .withErrorsCount(nullToZero(e.getErrorsCount()));
    }

    private Integer nullToZero(Integer v) { return v == null ? 0 : v; }
}
