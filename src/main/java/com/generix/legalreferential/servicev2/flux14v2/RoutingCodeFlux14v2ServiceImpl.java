package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.dtov2.flux14v2.RoutingCodePutRequest;
import com.generix.legalreferential.service.dto.RoutingCodeDTO;
import com.generix.legalreferential.service.dto.custom.flux14.v1.RequestFlux14RoutingCodeDTO;
import com.generix.legalreferential.service.version.RoutingCodeService;
import com.generix.legalreferential.servicev2.flux14v2.mapper.RoutingCodeFlux14MapperV2;
import com.generix.legalreferential.service.error.AnnuaireException;
import org.slf4j.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.zalando.problem.Status;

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

        // Validate all mandatory fields regardless of motif (as per schema requirements)
        validateRoutingCodeRequest(routingCodePutRequest);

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

    /**
     * Validate all mandatory Routing Code request fields as per schema requirements
     */
    private void validateRoutingCodeRequest(RoutingCodePutRequest request) {
        // Fast null checks first - all fields are mandatory per schema
        if (request.getIdentifiantRoutage() == null || request.getIdentifiantRoutage().getValue() == null) {
            throw new AnnuaireException(
                "L'identifiant de routage ne peut pas être nul",
                "RoutingCode",
                "ROUTING_CODE_NULL",
                Status.BAD_REQUEST
            );
        }

        if (request.getLibelleCodeRoutage() == null || request.getLibelleCodeRoutage().getValue() == null) {
            throw new AnnuaireException(
                "Le libellé du code de routage ne peut pas être nul",
                "RoutingCode",
                "ROUTING_CODE_LABEL_NULL",
                Status.BAD_REQUEST
            );
        }

        if (request.getStatut() == null) {
            throw new AnnuaireException(
                "Le statut ne peut pas être nul",
                "RoutingCode",
                "STATUT_NULL",
                Status.BAD_REQUEST
            );
        }

        if (request.getSiret() == null || request.getSiret().getValue() == null) {
            throw new AnnuaireException(
                "Le SIRET ne peut pas être nul",
                "RoutingCode",
                "SIRET_NULL",
                Status.BAD_REQUEST
            );
        }

        // Validate identifiant routage is not empty (using StringUtils for better performance)
        if (!StringUtils.hasText(request.getIdentifiantRoutage().getValue())) {
            throw new AnnuaireException(
                "L'identifiant de routage ne peut pas être vide",
                "RoutingCode",
                "EMPTY_ROUTING_CODE",
                Status.BAD_REQUEST
            );
        }

        // Validate libelle code routage is not empty (using StringUtils for better performance)
        if (!StringUtils.hasText(request.getLibelleCodeRoutage().getValue())) {
            throw new AnnuaireException(
                "Le libellé du code de routage ne peut pas être vide",
                "RoutingCode",
                "EMPTY_ROUTING_CODE_LABEL",
                Status.BAD_REQUEST
            );
        }

        // Validate SIRET format (14 digits)
        String siret = request.getSiret().getValue();
        if (siret.length() != 14) {
            throw new AnnuaireException(
                "Le SIRET doit contenir exactement 14 chiffres",
                "RoutingCode",
                "INVALID_SIRET_LENGTH",
                Status.BAD_REQUEST
            );
        }

        if (!siret.matches("^[0-9]{14}$")) {
            throw new AnnuaireException(
                "Le SIRET doit contenir uniquement des chiffres",
                "RoutingCode",
                "INVALID_SIRET_FORMAT",
                Status.BAD_REQUEST
            );
        }
    }
}
