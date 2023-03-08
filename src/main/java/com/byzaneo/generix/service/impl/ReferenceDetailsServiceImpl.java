package com.byzaneo.generix.service.impl;

import com.byzaneo.generix.domain.ReferenceDetails;
import com.byzaneo.generix.repository.ReferenceDetailsRepository;
import com.byzaneo.generix.service.ReferenceDetailsService;
import com.byzaneo.generix.service.dto.ReferenceDetailsDTO;
import com.byzaneo.generix.service.mapper.ReferenceDetailsMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link ReferenceDetails}.
 */
@Service
@Transactional
public class ReferenceDetailsServiceImpl implements ReferenceDetailsService {

    private final Logger log = LoggerFactory.getLogger(ReferenceDetailsServiceImpl.class);

    private final ReferenceDetailsRepository referenceDetailsRepository;

    private final ReferenceDetailsMapper referenceDetailsMapper;

    public ReferenceDetailsServiceImpl(
        ReferenceDetailsRepository referenceDetailsRepository,
        ReferenceDetailsMapper referenceDetailsMapper
    ) {
        this.referenceDetailsRepository = referenceDetailsRepository;
        this.referenceDetailsMapper = referenceDetailsMapper;
    }

    @Override
    public ReferenceDetailsDTO save(ReferenceDetailsDTO referenceDetailsDTO) {
        log.debug("Request to save ReferenceDetails : {}", referenceDetailsDTO);
        ReferenceDetails referenceDetails = referenceDetailsMapper.toEntity(referenceDetailsDTO);
        referenceDetails = referenceDetailsRepository.save(referenceDetails);
        return referenceDetailsMapper.toDto(referenceDetails);
    }

    @Override
    public ReferenceDetailsDTO update(ReferenceDetailsDTO referenceDetailsDTO) {
        log.debug("Request to update ReferenceDetails : {}", referenceDetailsDTO);
        ReferenceDetails referenceDetails = referenceDetailsMapper.toEntity(referenceDetailsDTO);
        referenceDetails = referenceDetailsRepository.save(referenceDetails);
        return referenceDetailsMapper.toDto(referenceDetails);
    }

    @Override
    public Optional<ReferenceDetailsDTO> partialUpdate(ReferenceDetailsDTO referenceDetailsDTO) {
        log.debug("Request to partially update ReferenceDetails : {}", referenceDetailsDTO);

        return referenceDetailsRepository
            .findById(referenceDetailsDTO.getId())
            .map(existingReferenceDetails -> {
                referenceDetailsMapper.partialUpdate(existingReferenceDetails, referenceDetailsDTO);

                return existingReferenceDetails;
            })
            .map(referenceDetailsRepository::save)
            .map(referenceDetailsMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReferenceDetailsDTO> findAll() {
        log.debug("Request to get all ReferenceDetails");
        return referenceDetailsRepository
            .findAll()
            .stream()
            .map(referenceDetailsMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ReferenceDetailsDTO> findOne(Long id) {
        log.debug("Request to get ReferenceDetails : {}", id);
        return referenceDetailsRepository.findById(id).map(referenceDetailsMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete ReferenceDetails : {}", id);
        referenceDetailsRepository.deleteById(id);
    }
}
