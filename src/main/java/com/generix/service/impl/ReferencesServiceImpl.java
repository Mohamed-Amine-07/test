package com.generix.service.impl;

import com.generix.domain.References;
import com.generix.repository.ReferencesRepository;
import com.generix.service.ReferencesService;
import com.generix.service.dto.ReferencesDTO;
import com.generix.service.mapper.ReferencesMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link References}.
 */
@Service
@Transactional
public class ReferencesServiceImpl implements ReferencesService {

    private final Logger log = LoggerFactory.getLogger(ReferencesServiceImpl.class);

    private final ReferencesRepository referencesRepository;

    private final ReferencesMapper referencesMapper;

    public ReferencesServiceImpl(ReferencesRepository referencesRepository, ReferencesMapper referencesMapper) {
        this.referencesRepository = referencesRepository;
        this.referencesMapper = referencesMapper;
    }

    @Override
    public ReferencesDTO save(ReferencesDTO referencesDTO) {
        log.debug("Request to save References : {}", referencesDTO);
        References references = referencesMapper.toEntity(referencesDTO);
        references = referencesRepository.save(references);
        return referencesMapper.toDto(references);
    }

    @Override
    public ReferencesDTO update(ReferencesDTO referencesDTO) {
        log.debug("Request to update References : {}", referencesDTO);
        References references = referencesMapper.toEntity(referencesDTO);
        references = referencesRepository.save(references);
        return referencesMapper.toDto(references);
    }

    @Override
    public Optional<ReferencesDTO> partialUpdate(ReferencesDTO referencesDTO) {
        log.debug("Request to partially update References : {}", referencesDTO);

        return referencesRepository
            .findById(referencesDTO.getId())
            .map(existingReferences -> {
                referencesMapper.partialUpdate(existingReferences, referencesDTO);

                return existingReferences;
            })
            .map(referencesRepository::save)
            .map(referencesMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ReferencesDTO> findAll(Pageable pageable) {
        log.debug("Request to get all References");
        return referencesRepository.findAll(pageable).map(referencesMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ReferencesDTO> findOne(Long id) {
        log.debug("Request to get References : {}", id);
        return referencesRepository.findById(id).map(referencesMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete References : {}", id);
        referencesRepository.deleteById(id);
    }
}
