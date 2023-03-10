package com.generix.service.impl;

import com.generix.domain.RecipientRoutingCode;
import com.generix.repository.RecipientRoutingCodeRepository;
import com.generix.service.RecipientRoutingCodeService;
import com.generix.service.dto.RecipientRoutingCodeDTO;
import com.generix.service.mapper.RecipientRoutingCodeMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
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

    /**
     *  Get all the recipientRoutingCodes where ReferenceDetails is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<RecipientRoutingCodeDTO> findAllWhereReferenceDetailsIsNull() {
        log.debug("Request to get all recipientRoutingCodes where ReferenceDetails is null");
        return StreamSupport
            .stream(recipientRoutingCodeRepository.findAll().spliterator(), false)
            .filter(recipientRoutingCode -> recipientRoutingCode.getReferenceDetails() == null)
            .map(recipientRoutingCodeMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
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
