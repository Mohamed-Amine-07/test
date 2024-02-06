package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.repository.SirenRepository;
import com.generix.legalreferential.service.SirenService;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.custom.CustomSirenDTO;
import com.generix.legalreferential.service.mapper.CustomSirenMapper;
import com.generix.legalreferential.service.mapper.SirenMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link Siren}.
 */
@Service
@Transactional
public class SirenServiceImpl implements SirenService {

    private final Logger log = LoggerFactory.getLogger(SirenServiceImpl.class);

    private final SirenRepository sirenRepository;

    private final SirenMapper sirenMapper;

    private final CustomSirenMapper customSirenMapper;

    public SirenServiceImpl(SirenRepository sirenRepository, SirenMapper sirenMapper, CustomSirenMapper customSirenMapper) {
        this.sirenRepository = sirenRepository;
        this.sirenMapper = sirenMapper;
        this.customSirenMapper = customSirenMapper;
    }

    @Override
    public SirenDTO save(SirenDTO sirenDTO) {
        log.debug("Request to save Siren : {}", sirenDTO);
        Siren siren = sirenMapper.toEntity(sirenDTO);
        siren = sirenRepository.save(siren);
        return sirenMapper.toDto(siren);
    }

    @Override
    public SirenDTO update(SirenDTO sirenDTO) {
        log.debug("Request to update Siren : {}", sirenDTO);
        Siren siren = sirenMapper.toEntity(sirenDTO);
        siren = sirenRepository.save(siren);
        return sirenMapper.toDto(siren);
    }

    @Override
    public Optional<SirenDTO> partialUpdate(SirenDTO sirenDTO) {
        log.debug("Request to partially update Siren : {}", sirenDTO);

        return sirenRepository
            .findById(sirenDTO.getId())
            .map(existingSiren -> {
                sirenMapper.partialUpdate(existingSiren, sirenDTO);

                return existingSiren;
            })
            .map(sirenRepository::save)
            .map(sirenMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SirenDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Sirens");
        return sirenRepository.findAll(pageable).map(sirenMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SirenDTO> findOne(Long id) {
        log.debug("Request to get Siren : {}", id);
        return sirenRepository.findById(id).map(sirenMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete Siren : {}", id);
        sirenRepository.deleteById(id);
    }

    @Override
    public Optional<CustomSirenDTO> findBySirenNum(String sirenNum) {
        log.debug("Request to get Siren by sirenNum : {}", sirenNum);
        return sirenRepository.findBySirenNum(sirenNum).map(customSirenMapper::sirenToCustomSirenDTO);
    }
}
