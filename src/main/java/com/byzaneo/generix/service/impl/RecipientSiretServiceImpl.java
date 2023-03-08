package com.byzaneo.generix.service.impl;

import com.byzaneo.generix.domain.RecipientSiret;
import com.byzaneo.generix.repository.RecipientSiretRepository;
import com.byzaneo.generix.service.RecipientSiretService;
import com.byzaneo.generix.service.dto.RecipientSiretDTO;
import com.byzaneo.generix.service.mapper.RecipientSiretMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link RecipientSiret}.
 */
@Service
@Transactional
public class RecipientSiretServiceImpl implements RecipientSiretService {

    private final Logger log = LoggerFactory.getLogger(RecipientSiretServiceImpl.class);

    private final RecipientSiretRepository recipientSiretRepository;

    private final RecipientSiretMapper recipientSiretMapper;

    public RecipientSiretServiceImpl(RecipientSiretRepository recipientSiretRepository, RecipientSiretMapper recipientSiretMapper) {
        this.recipientSiretRepository = recipientSiretRepository;
        this.recipientSiretMapper = recipientSiretMapper;
    }

    @Override
    public RecipientSiretDTO save(RecipientSiretDTO recipientSiretDTO) {
        log.debug("Request to save RecipientSiret : {}", recipientSiretDTO);
        RecipientSiret recipientSiret = recipientSiretMapper.toEntity(recipientSiretDTO);
        recipientSiret = recipientSiretRepository.save(recipientSiret);
        return recipientSiretMapper.toDto(recipientSiret);
    }

    @Override
    public RecipientSiretDTO update(RecipientSiretDTO recipientSiretDTO) {
        log.debug("Request to update RecipientSiret : {}", recipientSiretDTO);
        RecipientSiret recipientSiret = recipientSiretMapper.toEntity(recipientSiretDTO);
        recipientSiret = recipientSiretRepository.save(recipientSiret);
        return recipientSiretMapper.toDto(recipientSiret);
    }

    @Override
    public Optional<RecipientSiretDTO> partialUpdate(RecipientSiretDTO recipientSiretDTO) {
        log.debug("Request to partially update RecipientSiret : {}", recipientSiretDTO);

        return recipientSiretRepository
            .findById(recipientSiretDTO.getId())
            .map(existingRecipientSiret -> {
                recipientSiretMapper.partialUpdate(existingRecipientSiret, recipientSiretDTO);

                return existingRecipientSiret;
            })
            .map(recipientSiretRepository::save)
            .map(recipientSiretMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RecipientSiretDTO> findAll(Pageable pageable) {
        log.debug("Request to get all RecipientSirets");
        return recipientSiretRepository.findAll(pageable).map(recipientSiretMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RecipientSiretDTO> findOne(Long id) {
        log.debug("Request to get RecipientSiret : {}", id);
        return recipientSiretRepository.findById(id).map(recipientSiretMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete RecipientSiret : {}", id);
        recipientSiretRepository.deleteById(id);
    }
}
