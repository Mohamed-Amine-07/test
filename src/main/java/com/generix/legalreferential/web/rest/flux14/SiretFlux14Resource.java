package com.generix.legalreferential.web.rest.flux14;

import com.generix.legalreferential.repository.SiretRepository;
import com.generix.legalreferential.service.SiretQueryService;
import com.generix.legalreferential.service.SiretService;
import com.generix.legalreferential.service.dto.SirenDTO;
import com.generix.legalreferential.service.dto.SiretDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14SirenDTO;
import com.generix.legalreferential.service.dto.custom.flux14.RequestFlux14SiretDTO;
import com.generix.legalreferential.web.rest.errors.BadRequestAlertException;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Objects;
import java.util.Optional;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.generix.legalreferential.domain.Siret}.
 */
@RestController
@RequestMapping("/flux14/v1")
@PreAuthorize("hasAuthority('LEGALREF_SYNCHRONIZER')")
public class SiretFlux14Resource {

    private final Logger log = LoggerFactory.getLogger(SiretFlux14Resource.class);

    private static final String ENTITY_NAME = "legalReferentialSiret";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final SiretService siretService;

    private final SiretRepository siretRepository;

    private final SiretQueryService siretQueryService;

    public SiretFlux14Resource(SiretService siretService, SiretRepository siretRepository, SiretQueryService siretQueryService) {
        this.siretService = siretService;
        this.siretRepository = siretRepository;
        this.siretQueryService = siretQueryService;
    }

    public ResponseEntity<RequestFlux14SiretDTO> patchSiret(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Input data for updating a SIRET record.",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = RequestFlux14SirenDTO.class),
                examples = @ExampleObject(
                    value = "{\n" +
                    "  \"idInstance\": 120,\n" +
                    "  \"motif\": \"C\",\n" +
                    "  \"statut\": \"A\",\n" +
                    "  \"siret\": \"70204275500240\",\n" +
                    "  \"typeEtablissement\": \"P\",\n" +
                    "  \"denomination\": \"Boulangerie Pascale\",\n" +
                    "  \"adresse\": {\n" +
                    "    \"ligneAdresse1\": \"string\",\n" +
                    "    \"ligneAdresse2\": \"string\",\n" +
                    "    \"ligneAdresse3\": \"string\",\n" +
                    "    \"localite\": \"string\",\n" +
                    "    \"codePostal\": \"string\",\n" +
                    "    \"subDivisionPays\": \"string\",\n" +
                    "    \"codePays\": \"FR\"\n" +
                    "  },\n" +
                    "  \"donneesB2gComplementaires\": {\n" +
                    "    \"gestionEngagementJuridique\": true,\n" +
                    "    \"gestionCodeService\": true,\n" +
                    "    \"gestionEngagementJuridiqueOuService\": true,\n" +
                    "    \"moa\": true,\n" +
                    "    \"moaUniquement\": true,\n" +
                    "    \"gestionStatutMiseEnPaiement\": true\n" +
                    "  }\n" +
                    "}"
                )
            )
        ) @Valid @RequestBody RequestFlux14SiretDTO requestFlux14SiretDTO
    ) throws URISyntaxException {
        this.log.info("REST request to update Lelgal entity (siren) : {}", requestFlux14SiretDTO);

        if (requestFlux14SiretDTO.getIdInstance() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnstanceidnull");
        }
        SirenDTO result = siretService.updateSiretFromFlux14(requestFlux14SiretDTO);
        requestFlux14SiretDTO.setIdInstance(result.getInstanceID());

        if (result != null) {
            return ResponseEntity
                .ok()
                .headers(HeaderUtil.createEntityUpdateAlert(this.applicationName, true, ENTITY_NAME, result.getInstanceID().toString()))
                .body(requestFlux14SiretDTO);
        } else {
            return ResponseEntity
                .ok()
                .headers(
                    HeaderUtil.createEntityDeletionAlert(
                        applicationName,
                        true,
                        "ENTITY_NAME",
                        requestFlux14SiretDTO.getIdInstance().toString()
                    )
                )
                .build();
        }
    }
}
