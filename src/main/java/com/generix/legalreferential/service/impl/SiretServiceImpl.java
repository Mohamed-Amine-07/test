package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.CustomSiretDTO;
import com.generix.legalreferential.service.mapper.CustomSiretMapper;
import com.generix.legalreferential.service.mapper.SiretMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link Siret}.
 */
@Service
@Transactional
public class SiretServiceImpl implements SiretService {

    private final Logger log = LoggerFactory.getLogger(SiretServiceImpl.class);

    private final SiretRepository siretRepository;

    private final SiretMapper siretMapper;

    private final CustomSiretMapper customSiretMapper;

    public SiretServiceImpl(SiretRepository siretRepository, SiretMapper siretMapper, CustomSiretMapper customSiretMapper) {
        this.siretRepository = siretRepository;
        this.siretMapper = siretMapper;
        this.customSiretMapper = customSiretMapper;
    }

    @Override
    public SiretDTO save(SiretDTO siretDTO) {
        log.debug("Request to save Siret : {}", siretDTO);
        Siret siret = siretMapper.toEntity(siretDTO);
        siret = siretRepository.save(siret);
        return siretMapper.toDto(siret);
    }

    @Override
    public SiretDTO update(SiretDTO siretDTO) {
        log.debug("Request to update Siret : {}", siretDTO);
        Siret siret = siretMapper.toEntity(siretDTO);
        siret = siretRepository.save(siret);
        return siretMapper.toDto(siret);
    }

    @Override
    public Optional<SiretDTO> partialUpdate(SiretDTO siretDTO) {
        log.debug("Request to partially update Siret : {}", siretDTO);

        return siretRepository
            .findById(siretDTO.getId())
            .map(existingSiret -> {
                siretMapper.partialUpdate(existingSiret, siretDTO);

                return existingSiret;
            })
            .map(siretRepository::save)
            .map(siretMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SiretDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Sirets");
        return siretRepository.findAll(pageable).map(siretMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SiretDTO> findOne(Long id) {
        log.debug("Request to get Siret : {}", id);
        return siretRepository.findById(id).map(siretMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete Siret : {}", id);
        siretRepository.deleteById(id);
    }

    @Override
    public Optional<CustomSiretDTO> findBySiretNum(String siretNum) {
        log.debug("Request to get Siren by sirenNum : {}", siretNum);
        return siretRepository.findBySiretNum(siretNum).map(customSiretMapper::siretToCustomSiretDTO);
    }
}
