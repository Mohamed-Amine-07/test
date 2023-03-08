package com.byzaneo.generix.service.impl;

import com.byzaneo.generix.domain.RecipientRoutingCode;
import com.byzaneo.generix.repository.RecipientRoutingCodeRepository;
import com.byzaneo.generix.service.RecipientRoutingCodeService;
import com.byzaneo.generix.service.dto.RecipientRoutingCodeDTO;
import com.byzaneo.generix.service.mapper.RecipientRoutingCodeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link RecipientRoutingCode}.
 */
@Service
@Transactional
public class RecipientRoutingCodeServiceImpl implements RecipientRoutingCodeService {

    private final Logger log = LoggerFactory.getLogger(RecipientRoutingCodeServiceImpl.class);

    private final RecipientRoutingCodeRepository recipientRoutingCodeRepository;

    private final RecipientRoutingCodeMapper recipientRoutingCodeMapper;

    public RecipientRoutingCodeServiceImpl(
        RecipientRoutingCodeRepository recipientRoutingCodeRepository,
        RecipientRoutingCodeMapper recipientRoutingCodeMapper
    ) {
        this.recipientRoutingCodeRepository = recipientRoutingCodeRepository;
        this.recipientRoutingCodeMapper = recipientRoutingCodeMapper;
    }

    @Override
    public RecipientRoutingCodeDTO save(RecipientRoutingCodeDTO recipientRoutingCodeDTO) {
        log.debug("Request to save RecipientRoutingCode : {}", recipientRoutingCodeDTO);
        RecipientRoutingCode recipientRoutingCode = recipientRoutingCodeMapper.toEntity(recipientRoutingCodeDTO);
        recipientRoutingCode = recipientRoutingCodeRepository.save(recipientRoutingCode);
        return recipientRoutingCodeMapper.toDto(recipientRoutingCode);
    }

    @Override
    public RecipientRoutingCodeDTO update(RecipientRoutingCodeDTO recipientRoutingCodeDTO) {
        log.debug("Request to update RecipientRoutingCode : {}", recipientRoutingCodeDTO);
        RecipientRoutingCode recipientRoutingCode = recipientRoutingCodeMapper.toEntity(recipientRoutingCodeDTO);
        recipientRoutingCode = recipientRoutingCodeRepository.save(recipientRoutingCode);
        return recipientRoutingCodeMapper.toDto(recipientRoutingCode);
    }

    @Override
    public Optional<RecipientRoutingCodeDTO> partialUpdate(RecipientRoutingCodeDTO recipientRoutingCodeDTO) {
        log.debug("Request to partially update RecipientRoutingCode : {}", recipientRoutingCodeDTO);

        return recipientRoutingCodeRepository
            .findById(recipientRoutingCodeDTO.getId())
            .map(existingRecipientRoutingCode -> {
                recipientRoutingCodeMapper.partialUpdate(existingRecipientRoutingCode, recipientRoutingCodeDTO);

                return existingRecipientRoutingCode;
            })
            .map(recipientRoutingCodeRepository::save)
            .map(recipientRoutingCodeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RecipientRoutingCodeDTO> findAll(Pageable pageable) {
        log.debug("Request to get all RecipientRoutingCodes");
        return recipientRoutingCodeRepository.findAll(pageable).map(recipientRoutingCodeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RecipientRoutingCodeDTO> findOne(Long id) {
        log.debug("Request to get RecipientRoutingCode : {}", id);
        return recipientRoutingCodeRepository.findById(id).map(recipientRoutingCodeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete RecipientRoutingCode : {}", id);
        recipientRoutingCodeRepository.deleteById(id);
    }
}
