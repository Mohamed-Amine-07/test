package com.generix.legalreferential.web.rest.flux14.v2;

import com.generix.legalreferential.aop.logging.RequestIdAspect;
import com.generix.legalreferential.dtov2.flux14v2.AddressLinePutRequest;
import com.generix.legalreferential.service.error.AnnuaireException;
import com.generix.legalreferential.servicev2.flux14v2.AddressLineFlux14v2Service;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.zalando.problem.Status;

/**
 * REST controller for managing Address Line in Flux14v2.
 */
@RestController
@RequestMapping("/ppf/service-synchro/v2")
@Tag(name = "Actualisation annuaire", description = "Actualisation annuaire")
@PreAuthorize("hasAnyAuthority('LEGALREF_SYNCHRONIZER', 'LEGALREF_ADMIN')")
public class AddressLineFlux14v2Resource implements AddressLineApi {

    private static final Logger log = LoggerFactory.getLogger(AddressLineFlux14v2Resource.class);
    private static final String ENTITY_NAME = "legalReferentialAddressLine";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AddressLineFlux14v2Service addressLineFlux14v2Service;

    public AddressLineFlux14v2Resource(AddressLineFlux14v2Service addressLineFlux14v2Service) {
        this.addressLineFlux14v2Service = addressLineFlux14v2Service;
    }

    @Override
    public ResponseEntity<Void> putLigneAdressage(String requestId, @Valid AddressLinePutRequest addressLinePutRequest) {
        requestId = RequestIdAspect.getRequestId();
        log.info("REST request to update Address Line v1 with requestId {} : {}", requestId, addressLinePutRequest);

        if (addressLinePutRequest.getIdInstance() == null) {
            throw new AnnuaireException(
                "L'identifiant d'instance ne peut pas être nul",
                "AddressLine",
                "ID_INSTANCE_NULL",
                Status.BAD_REQUEST
            );
        }

        try {
            addressLineFlux14v2Service.updateAddressLine(addressLinePutRequest);
            log.info("Successfully updated Address Line v2 with requestId: {}", requestId);
            return ResponseEntity.ok().build();
        } catch (AnnuaireException e) {
            // Re-throw AnnuaireException to preserve specific business error details
            log.error(
                "Business logic error processing address line update for instance {}: {}",
                addressLinePutRequest.getIdInstance(),
                e.getMessage(),
                e
            );
            throw e;
        } catch (Exception e) {
            log.error(
                "Unexpected error processing address line update for instance {}: {}",
                addressLinePutRequest.getIdInstance(),
                e.getMessage(),
                e
            );
            throw new AnnuaireException(
                "Erreur inattendue lors du traitement de la ligne d'adressage",
                "AddressLine",
                "UNEXPECTED_ERROR",
                Status.INTERNAL_SERVER_ERROR
            );
        }
    }
}
