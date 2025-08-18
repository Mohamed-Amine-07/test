package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.dtov2.flux14v2.RoutingCodePutRequest;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14RoutingCodeDTO;
import com.generix.legalreferential.service.version.RoutingCodeService;
import com.generix.legalreferential.servicev2.flux14v2.mapper.RoutingCodeFlux14MapperV2;
import org.slf4j.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing Routing Code in Flux14v2.
 */
@Service
@Transactional
public class RoutingCodeFlux14v2ServiceImpl implements RoutingCodeFlux14v2Service {

    private static final Logger log = LoggerFactory.getLogger(RoutingCodeFlux14v2ServiceImpl.class);

    private final RoutingCodeService routingCodeService;
    private final RoutingCodeFlux14MapperV2 routingCodeFlux14v2Mapper;

    public RoutingCodeFlux14v2ServiceImpl(
        RoutingCodeService routingCodeService,
        RoutingCodeFlux14MapperV2 routingCodeFlux14v2Mapper
    ) {
        this.routingCodeService = routingCodeService;
        this.routingCodeFlux14v2Mapper = routingCodeFlux14v2Mapper;
    }

    @Override
    public void updateRoutingCode(RoutingCodePutRequest routingCodePutRequest) {
        log.debug("Request to update Routing Code v2: {}", routingCodePutRequest);

        // Convert v2 DTO to v1 DTO to reuse existing business logic
        RequestFlux14RoutingCodeDTO requestFlux14RoutingCodeDTO =
            routingCodeFlux14v2Mapper.toV1DTO(routingCodePutRequest);

        // Use existing v1 business logic
        RoutingCodeDTO result = routingCodeService.updateRoutingCodeFromFlux14(requestFlux14RoutingCodeDTO);

        if (result != null) {
            log.info("Routing Code v2 update processed successfully for idInstance: {}",
                routingCodePutRequest.getIdInstance().getValue());
        } else {
            log.info("Routing Code v2 deletion processed successfully for idInstance: {}",
                routingCodePutRequest.getIdInstance().getValue());
        }
    }
}
