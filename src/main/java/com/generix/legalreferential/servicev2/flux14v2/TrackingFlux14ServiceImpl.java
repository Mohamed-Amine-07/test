package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.domain.TrackingFlux14;
import com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Request;
import com.generix.legalreferential.dtov2.flux14v2.TrackingFlux14Response;
import com.generix.legalreferential.repository.TrackingFlux14Repository;
import com.generix.legalreferential.servicev2.mapper.TrackingFlux14Mapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    public TrackingFlux14Response save(TrackingFlux14Request request) {
        log.debug("Request to save TrackingFlux14 : {}", request);

        // Validate request
        // validateRequest(request);

        // Convert request to entity
        TrackingFlux14 entity = mapper.toEntity(request);

        // Save entity
        TrackingFlux14 savedEntity = trackingFlux14Repository.save(entity);

        log.info("TrackingFlux14 saved with id: {}", savedEntity.getId());

        // Convert to response
        return mapper.toResponse(savedEntity);
    }
    /*    *//**
     * Validate the integration request
     *//*
    private void validateRequest(TrackingFlux14Request request) {
        if (request == null) {
            throw new IllegalArgumentException("La requête ne peut pas être nulle");
        }

        if (request.getHorodateProduction() == null) {
            throw new IllegalArgumentException("L'horodate de production est obligatoire");
        }

        if (request.getDateDebutIntegration() == null) {
            throw new IllegalArgumentException("La date de début d'intégration est obligatoire");
        }

        if (request.getDateFinIntegration() == null) {
            throw new IllegalArgumentException("La date de fin d'intégration est obligatoire");
        }

        if (request.getTypeFlux() == null) {
            throw new IllegalArgumentException("Le type de flux est obligatoire");
        }

        if (request.getResult() == null) {
            throw new IllegalArgumentException("Le résultat est obligatoire");
        }

        // Validate dates
        if (request.getDateDebutIntegration().isAfter(request.getDateFinIntegration())) {
            throw new IllegalArgumentException("La date de début d'intégration ne peut pas être postérieure à la date de fin");
        }

        // Validate result
        if (request.getResult().getStatut() == null) {
            throw new IllegalArgumentException("Le statut du résultat est obligatoire");
        }

        // Validate counts
        if (request.getResult().getSiren() < 0) {
            throw new IllegalArgumentException("Le nombre de SIREN ne peut pas être négatif");
        }

        if (request.getResult().getSiret() < 0) {
            throw new IllegalArgumentException("Le nombre de SIRET ne peut pas être négatif");
        }

        if (request.getResult().getCodeRoutage() < 0) {
            throw new IllegalArgumentException("Le nombre de codes de routage ne peut pas être négatif");
        }

        if (request.getResult().getLigneAdressage() < 0) {
            throw new IllegalArgumentException("Le nombre de lignes d'adressage ne peut pas être négatif");
        }

        if (request.getResult().getPdp() < 0) {
            throw new IllegalArgumentException("Le nombre de PDP ne peut pas être négatif");
        }

        if (request.getResult().getTotal() < 0) {
            throw new IllegalArgumentException("Le nombre total ne peut pas être négatif");
        }

        if (request.getResult().getErrors() < 0) {
            throw new IllegalArgumentException("Le nombre d'erreurs ne peut pas être négatif");
        }

        // Validate business rules
        if (request.getResult().getStatut().getValue().equals("Total") && request.getResult().getErrors() > 0) {
            throw new IllegalArgumentException("Le statut 'Total' ne peut pas avoir d'erreurs");
        }
    }*/
}
