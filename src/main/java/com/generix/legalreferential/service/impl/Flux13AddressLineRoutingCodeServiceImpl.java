package com.generix.legalreferential.service.impl;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.service.*;
import com.generix.legalreferential.service.dto.custom.flux13.Flux13AddressLineRoutingCodeRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.Flux13AddressLineRoutingCodeResponseDTO;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link AddressLine}.
 */
@Service
@Transactional
public class Flux13AddressLineRoutingCodeServiceImpl implements Flux13AddressLineRoutingCodeService {

    private final Logger log = LoggerFactory.getLogger(Flux13AddressLineRoutingCodeServiceImpl.class);
    private static final String DATE_PATTERN = "yyyy-MM-dd";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_PATTERN);

    @Override
    public Flux13AddressLineRoutingCodeResponseDTO creaeMultipleRoutingCodesAddressLine(
        Flux13AddressLineRoutingCodeRequestDTO flux13AddressLineRoutingCodeRequestDTO,
        List<String> rattachements
    ) {
        return null;
    }
}
