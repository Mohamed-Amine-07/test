package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.service.AddressLineService;
import com.generix.legalreferential.service.dto.AddressLineDTO;
import com.generix.legalreferential.service.mapper.AddressLineMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link AddressLine}.
 */
@Service
@Transactional
public class AddressLineServiceImpl implements AddressLineService {

    private final Logger log = LoggerFactory.getLogger(AddressLineServiceImpl.class);

    private final AddressLineRepository addressLineRepository;

    private final AddressLineMapper addressLineMapper;

    public AddressLineServiceImpl(AddressLineRepository addressLineRepository, AddressLineMapper addressLineMapper) {
        this.addressLineRepository = addressLineRepository;
        this.addressLineMapper = addressLineMapper;
    }

    @Override
    public AddressLineDTO save(AddressLineDTO addressLineDTO) {
        log.debug("Request to save AddressLine : {}", addressLineDTO);
        AddressLine addressLine = addressLineMapper.toEntity(addressLineDTO);
        addressLine = addressLineRepository.save(addressLine);
        return addressLineMapper.toDto(addressLine);
    }

    @Override
    public AddressLineDTO update(AddressLineDTO addressLineDTO) {
        log.debug("Request to update AddressLine : {}", addressLineDTO);
        AddressLine addressLine = addressLineMapper.toEntity(addressLineDTO);
        addressLine = addressLineRepository.save(addressLine);
        return addressLineMapper.toDto(addressLine);
    }

    @Override
    public Optional<AddressLineDTO> partialUpdate(AddressLineDTO addressLineDTO) {
        log.debug("Request to partially update AddressLine : {}", addressLineDTO);

        return addressLineRepository
            .findById(addressLineDTO.getId())
            .map(existingAddressLine -> {
                addressLineMapper.partialUpdate(existingAddressLine, addressLineDTO);

                return existingAddressLine;
            })
            .map(addressLineRepository::save)
            .map(addressLineMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AddressLineDTO> findAll(Pageable pageable) {
        log.debug("Request to get all AddressLines");
        return addressLineRepository.findAll(pageable).map(addressLineMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AddressLineDTO> findOne(Long id) {
        log.debug("Request to get AddressLine : {}", id);
        return addressLineRepository.findById(id).map(addressLineMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete AddressLine : {}", id);
        addressLineRepository.deleteById(id);
    }
}
