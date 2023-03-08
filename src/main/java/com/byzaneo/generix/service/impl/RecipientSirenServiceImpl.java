package com.byzaneo.generix.service.impl;

import com.byzaneo.generix.domain.RecipientSiren;
import com.byzaneo.generix.repository.RecipientSirenRepository;
import com.byzaneo.generix.service.RecipientSirenService;
import com.byzaneo.generix.service.dto.RecipientSirenDTO;
import com.byzaneo.generix.service.mapper.RecipientSirenMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link RecipientSiren}.
 */
@Service
@Transactional
public class RecipientSirenServiceImpl implements RecipientSirenService {

    private final Logger log = LoggerFactory.getLogger(RecipientSirenServiceImpl.class);

    private final RecipientSirenRepository recipientSirenRepository;

    private final RecipientSirenMapper recipientSirenMapper;

    public RecipientSirenServiceImpl(RecipientSirenRepository recipientSirenRepository, RecipientSirenMapper recipientSirenMapper) {
        this.recipientSirenRepository = recipientSirenRepository;
        this.recipientSirenMapper = recipientSirenMapper;
    }

    @Override
    public RecipientSirenDTO save(RecipientSirenDTO recipientSirenDTO) {
        log.debug("Request to save RecipientSiren : {}", recipientSirenDTO);
        RecipientSiren recipientSiren = recipientSirenMapper.toEntity(recipientSirenDTO);
        recipientSiren = recipientSirenRepository.save(recipientSiren);
        return recipientSirenMapper.toDto(recipientSiren);
    }

    @Override
    public RecipientSirenDTO update(RecipientSirenDTO recipientSirenDTO) {
        log.debug("Request to update RecipientSiren : {}", recipientSirenDTO);
        RecipientSiren recipientSiren = recipientSirenMapper.toEntity(recipientSirenDTO);
        recipientSiren = recipientSirenRepository.save(recipientSiren);
        return recipientSirenMapper.toDto(recipientSiren);
    }

    @Override
    public Optional<RecipientSirenDTO> partialUpdate(RecipientSirenDTO recipientSirenDTO) {
        log.debug("Request to partially update RecipientSiren : {}", recipientSirenDTO);

        return recipientSirenRepository
            .findById(recipientSirenDTO.getId())
            .map(existingRecipientSiren -> {
                recipientSirenMapper.partialUpdate(existingRecipientSiren, recipientSirenDTO);

                return existingRecipientSiren;
            })
            .map(recipientSirenRepository::save)
            .map(recipientSirenMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RecipientSirenDTO> findAll(Pageable pageable) {
        log.debug("Request to get all RecipientSirens");
        return recipientSirenRepository.findAll(pageable).map(recipientSirenMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RecipientSirenDTO> findOne(Long id) {
        log.debug("Request to get RecipientSiren : {}", id);
        return recipientSirenRepository.findById(id).map(recipientSirenMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete RecipientSiren : {}", id);
        recipientSirenRepository.deleteById(id);
    }
}
