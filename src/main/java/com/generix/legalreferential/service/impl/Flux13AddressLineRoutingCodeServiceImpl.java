package com.generix.legalreferential.service.impl;

import static com.generix.legalreferential.config.Constants.*;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.repository.AddressLineRepository;
import com.generix.legalreferential.security.SecurityUtils;
import com.generix.legalreferential.service.*;
import com.generix.legalreferential.service.dto.*;
import com.generix.legalreferential.service.dto.custom.annuaire.AnnuaireAddressLineDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.InformationAnnuaireDTO;
import com.generix.legalreferential.service.dto.custom.annuaire.PeriodeEffetDTO;
import com.generix.legalreferential.service.dto.custom.enumeration.FilterRequestOperator;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisChamp;
import com.generix.legalreferential.service.dto.custom.enumeration.RequestTrisOrdre;
import com.generix.legalreferential.service.dto.custom.filter.*;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAddressLineRequest;
import com.generix.legalreferential.service.dto.custom.request.AnnuaireAdressLineRequestBody;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineRequestResponse;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireAddressLineResponse;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.service.mapper.AddressLineMapper;
import com.generix.legalreferential.service.mapper.annuaire.AnnuaireAddressLineMapper;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.persistence.EntityNotFoundException;
import org.apache.commons.lang3.ObjectUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.domain.Sort.Order;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zalando.problem.Status;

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
