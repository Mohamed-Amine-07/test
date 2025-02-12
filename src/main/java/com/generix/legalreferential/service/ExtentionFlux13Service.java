package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationServiceResponseDTO;
import com.generix.legalreferential.service.dto.custom.flux13.UpdateStatusRequestDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import java.util.UUID;

public interface ExtentionFlux13Service {
    /**
     * Processes the actualization request for the list of RoutingCode and LigneAnnuaire.
     * <p>
     * This method performs the following steps:
     * <ol>
     *   <li>Validates the provided {@link AnnuaireActualisationRequestDTO}.</li>
     *   <li>Saves the request payload into the tracking system with a PENDING status.</li>
     *   <li>Generates an XML file (Flux 13 format) from the request JSON.</li>
     *   <li>Transfers the generated XML file to the designated SFTP repository.</li>
     * </ol>
     * If any step fails, appropriate exceptions are thrown to indicate the error.
     * </p>
     *
     * @param annuaireActualisationRequestDTO the request DTO containing the directory update details.
     * @param sirenDemandeur                  the SIREN of the requesting entity.
     * @return {@link AnnuaireActualisationServiceResponseDTO} containing tracking details and file path.
     * @throws Exception if validation, file generation, or file transfer fails.
     */
    AnnuaireActualisationServiceResponseDTO actualisationAnnuaire(
        AnnuaireActualisationRequestDTO annuaireActualisationRequestDTO,
        String sirenDemandeur
    ) throws Exception;

    /**
     * Updates the status of a tracking request based on the provided request ID and status update data.
     *
     * @param trackingRequestId              the unique identifier of the tracking request (UUID as a String)
     * @param updateStatusRequestDTO the data transfer object containing the new status and optional comment
     * @throws AnnuaireException if no request exists with the given {@code idRequete}
     */
    void updateStatusWs(UUID trackingRequestId, UpdateStatusRequestDTO updateStatusRequestDTO);
}
