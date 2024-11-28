package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.repository.RoutingCodeRepository;
import com.generix.legalreferential.service.RoutingCodeService;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireCodeRoutageRequest;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireCodeRoutageResponse;
import com.generix.legalreferential.service.mapper.RoutingCodeMapper;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.generix.legalreferential.service.mapper.annuaire.AnnuaireRoutingCodeMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityNotFoundException;

/**
 * Service Implementation for managing {@link RoutingCode}.
 */
@Service
@Transactional
public class RoutingCodeServiceImpl implements RoutingCodeService {

    private final Logger log = LoggerFactory.getLogger(RoutingCodeServiceImpl.class);
    private final RoutingCodeRepository routingCodeRepository;
    private final AnnuaireRoutingCodeMapper annuaireRoutingCodeMapper;

    private final RoutingCodeMapper routingCodeMapper;

    public RoutingCodeServiceImpl(RoutingCodeRepository routingCodeRepository, AnnuaireRoutingCodeMapper annuaireCodeRoutageRequest, AnnuaireRoutingCodeMapper annuaireRoutingCodeMapper, RoutingCodeMapper routingCodeMapper) {
        this.routingCodeRepository = routingCodeRepository;
        this.annuaireRoutingCodeMapper = annuaireRoutingCodeMapper;
        this.routingCodeMapper = routingCodeMapper;
    }

    @Override
    public RoutingCodeDTO save(RoutingCodeDTO routingCodeDTO) {
        log.debug("Request to save RoutingCode : {}", routingCodeDTO);
        RoutingCode routingCode = routingCodeMapper.toEntity(routingCodeDTO);
        routingCode = routingCodeRepository.save(routingCode);
        return routingCodeMapper.toDto(routingCode);
    }

    @Override
    public RoutingCodeDTO update(RoutingCodeDTO routingCodeDTO) {
        log.debug("Request to update RoutingCode : {}", routingCodeDTO);
        RoutingCode routingCode = routingCodeMapper.toEntity(routingCodeDTO);
        routingCode = routingCodeRepository.save(routingCode);
        return routingCodeMapper.toDto(routingCode);
    }

    @Override
    public Optional<RoutingCodeDTO> partialUpdate(RoutingCodeDTO routingCodeDTO) {
        log.debug("Request to partially update RoutingCode : {}", routingCodeDTO);

        return routingCodeRepository
            .findById(routingCodeDTO.getInstanceID())
            .map(existingRoutingCode -> {
                routingCodeMapper.partialUpdate(existingRoutingCode, routingCodeDTO);

                return existingRoutingCode;
            })
            .map(routingCodeRepository::save)
            .map(routingCodeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RoutingCodeDTO> findAll(Pageable pageable) {
        log.debug("Request to get all RoutingCodes");
        return routingCodeRepository.findAll(pageable).map(routingCodeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RoutingCodeDTO> findOne(Long id) {
        log.debug("Request to get RoutingCode : {}", id);
        return routingCodeRepository.findById(id).map(routingCodeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete RoutingCode : {}", id);
        routingCodeRepository.deleteById(id);
    }

    @Override
    public Optional<RoutingCodeDTO> findByRoutingCodeID(String routingCodeID) {
        log.debug("Request to get RoutingCode : {}", routingCodeID);
        return routingCodeRepository.findByRoutingCodeID(routingCodeID).map(routingCodeMapper::toDto);
    }

    @Override
    public Optional<RoutingCodeDTO> findBySiretAndCodeRoutage(String  siret , String identifiantRoutage, LocalDate dateObservation, List<String> champs, List<String> inclure) {
        return this.routingCodeRepository.findRoutingCodeWithSiretAndConditions(siret,identifiantRoutage, dateObservation)
            .map(this.routingCodeMapper::toDto);
    }

    @Override
    public AnnuaireCodeRoutageResponse createAnnuaireCodeRoutage(AnnuaireCodeRoutageRequest annuaireCodeRoutageRequest) {
        AnnuaireCodeRoutageResponse response = new AnnuaireCodeRoutageResponse();
        RoutingCodeDTO codeRoutageCodeDTO=  annuaireRoutingCodeMapper.AnnuaireCodeRoutageRequestToentity(annuaireCodeRoutageRequest);
        codeRoutageCodeDTO.setInstanceID( routingCodeRepository.findMaxInstanceID()+1);

        codeRoutageCodeDTO= save(codeRoutageCodeDTO);
        // Map saved entity to response DTO
        response.setIdInstance(codeRoutageCodeDTO.getInstanceID());
        response.setIdentifiantRoutage(codeRoutageCodeDTO.getRoutingCodeID());
        response.setSiret(codeRoutageCodeDTO.getFkRoutingCodeSiret().getSiret());

        return response;
    }

    @Override
    public AnnuaireCodeRoutageRequest getCodeRoutageByIdInstance(Long idInstance , List<String> champs) {
        return this.routingCodeRepository.findByInstanceID(idInstance)
            .map(this.annuaireRoutingCodeMapper::entitytoAnnuaireCodeRoutageRequest).orElseThrow(() -> new EntityNotFoundException("Routing code not found"));    }
}
