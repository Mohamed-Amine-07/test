package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.domain.TrackingFlux14;
import com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Request;
import com.generix.legalreferential.repository.TrackingFlux14Repository;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.servicev2.mapper.TrackingFlux14Mapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zalando.problem.Status;

/**
 * Service Implementation for managing TrackingFlux14.
 */
@Service
@Transactional
public class TrackingFlux14ServiceImpl implements TrackingFlux14Service {

    private static final Logger log = LoggerFactory.getLogger(TrackingFlux14ServiceImpl.class);

    private final TrackingFlux14Repository trackingFlux14Repository;
    private final TrackingFlux14Mapper mapper;

    public TrackingFlux14ServiceImpl(TrackingFlux14Repository trackingFlux14Repository, TrackingFlux14Mapper mapper) {
        this.trackingFlux14Repository = trackingFlux14Repository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public void save(TrackingFlux14Request request) {
        log.debug("Request to save TrackingFlux14 : {}", request);

        // Validate request
        validateRequest(request);

        // Convert request to entity
        TrackingFlux14 entity = mapper.toEntity(request);

        // Save entity
        TrackingFlux14 savedEntity = trackingFlux14Repository.save(entity);

        log.info("TrackingFlux14 saved with id: {}", savedEntity.getId());
    }

    /**
     * Validate the integration request
     */
    private void validateRequest(TrackingFlux14Request request) {
        if (request == null) {
            throw new AnnuaireException("La requête ne peut pas être nulle", "TRACKING_FLUX14", "REQUEST_NULL", Status.BAD_REQUEST);
        }

        if (request.getHorodateProduction() == null) {
            throw new AnnuaireException(
                "L'horodate de production est obligatoire",
                "TRACKING_FLUX14",
                "HORODATE_PRODUCTION_NULL",
                Status.BAD_REQUEST
            );
        }

        if (request.getDateDebutIntegration() == null) {
            throw new AnnuaireException(
                "La date de début d'intégration est obligatoire",
                "TRACKING_FLUX14",
                "DATE_DEBUT_NULL",
                Status.BAD_REQUEST
            );
        }

        if (request.getDateFinIntegration() == null) {
            throw new AnnuaireException(
                "La date de fin d'intégration est obligatoire",
                "TRACKING_FLUX14",
                "DATE_FIN_NULL",
                Status.BAD_REQUEST
            );
        }

        if (request.getTypeFlux() == null) {
            throw new AnnuaireException("Le type de flux est obligatoire", "TRACKING_FLUX14", "TYPE_FLUX_NULL", Status.BAD_REQUEST);
        }

        if (request.getResult() == null) {
            throw new AnnuaireException("Le résultat est obligatoire", "TRACKING_FLUX14", "RESULT_NULL", Status.BAD_REQUEST);
        }

        // Validate dates
        if (request.getDateDebutIntegration().isAfter(request.getDateFinIntegration())) {
            throw new AnnuaireException(
                "La date de début d'intégration ne peut pas être postérieure à la date de fin",
                "TRACKING_FLUX14",
                "INVALID_DATE_RANGE",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        // Validate result
        if (request.getResult().getStatut() == null) {
            throw new AnnuaireException("Le statut du résultat est obligatoire", "TRACKING_FLUX14", "STATUT_NULL", Status.BAD_REQUEST);
        }

        // Validate counts - all fields are mandatory
        if (request.getResult().getSiren() == null) {
            throw new AnnuaireException("Le nombre de SIREN est obligatoire", "TRACKING_FLUX14", "SIREN_NULL", Status.BAD_REQUEST);
        }
        if (request.getResult().getSiren() < 0) {
            throw new AnnuaireException(
                "Le nombre de SIREN ne peut pas être négatif",
                "TRACKING_FLUX14",
                "SIREN_NEGATIVE",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        if (request.getResult().getSiret() == null) {
            throw new AnnuaireException("Le nombre de SIRET est obligatoire", "TRACKING_FLUX14", "SIRET_NULL", Status.BAD_REQUEST);
        }
        if (request.getResult().getSiret() < 0) {
            throw new AnnuaireException(
                "Le nombre de SIRET ne peut pas être négatif",
                "TRACKING_FLUX14",
                "SIRET_NEGATIVE",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        if (request.getResult().getCodeRoutage() == null) {
            throw new AnnuaireException(
                "Le nombre de codes de routage est obligatoire",
                "TRACKING_FLUX14",
                "CODE_ROUTAGE_NULL",
                Status.BAD_REQUEST
            );
        }
        if (request.getResult().getCodeRoutage() < 0) {
            throw new AnnuaireException(
                "Le nombre de codes de routage ne peut pas être négatif",
                "TRACKING_FLUX14",
                "CODE_ROUTAGE_NEGATIVE",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        if (request.getResult().getLigneAdressage() == null) {
            throw new AnnuaireException(
                "Le nombre de lignes d'adressage est obligatoire",
                "TRACKING_FLUX14",
                "LIGNE_ADRESSAGE_NULL",
                Status.BAD_REQUEST
            );
        }
        if (request.getResult().getLigneAdressage() < 0) {
            throw new AnnuaireException(
                "Le nombre de lignes d'adressage ne peut pas être négatif",
                "TRACKING_FLUX14",
                "LIGNE_ADRESSAGE_NEGATIVE",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        if (request.getResult().getPdp() == null) {
            throw new AnnuaireException("Le nombre de PDP est obligatoire", "TRACKING_FLUX14", "PDP_NULL", Status.BAD_REQUEST);
        }
        if (request.getResult().getPdp() < 0) {
            throw new AnnuaireException(
                "Le nombre de PDP ne peut pas être négatif",
                "TRACKING_FLUX14",
                "PDP_NEGATIVE",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        if (request.getResult().getTotal() == null) {
            throw new AnnuaireException("Le nombre total est obligatoire", "TRACKING_FLUX14", "TOTAL_NULL", Status.BAD_REQUEST);
        }
        if (request.getResult().getTotal() < 0) {
            throw new AnnuaireException(
                "Le nombre total ne peut pas être négatif",
                "TRACKING_FLUX14",
                "TOTAL_NEGATIVE",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        if (request.getResult().getErrors() == null) {
            throw new AnnuaireException("Le nombre d'erreurs est obligatoire", "TRACKING_FLUX14", "ERRORS_NULL", Status.BAD_REQUEST);
        }
        if (request.getResult().getErrors() < 0) {
            throw new AnnuaireException(
                "Le nombre d'erreurs ne peut pas être négatif",
                "TRACKING_FLUX14",
                "ERRORS_NEGATIVE",
                Status.UNPROCESSABLE_ENTITY
            );
        }

        // Validate business rules
        if (request.getResult().getStatut().getValue().equals("Total") && request.getResult().getErrors() > 0) {
            throw new AnnuaireException(
                "Le statut 'Total' ne peut pas avoir d'erreurs",
                "TRACKING_FLUX14",
                "TOTAL_WITH_ERRORS",
                Status.UNPROCESSABLE_ENTITY
            );
        }
    }
}
