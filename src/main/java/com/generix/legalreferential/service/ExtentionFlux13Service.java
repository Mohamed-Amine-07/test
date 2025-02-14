package com.generix.legalreferential.service;

import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationServiceResponseDTO;
import com.generix.legalreferential.service.dto.custom.flux13.DemandeResponseDTO;
import com.generix.legalreferential.service.dto.custom.flux13.UpdateStatusRequestDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import java.util.List;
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
    void updateStatus(UUID trackingRequestId, UpdateStatusRequestDTO updateStatusRequestDTO);

    /**
     * Retrieves a list of DemandeResponseDTO objects based on the given SIREN number
     * and a date range. It first validates if the provided SIREN exists, then fetches
     * tracking records within the specified date range, and finally maps them to DemandeResponseDTO.
     *
     * @param siren The SIREN number of the requester.
     * @param dateDebutStr      The start date of the search range format (yyyy-MM-dd).
     * @param dateFinStr        The end date of the search range in format (yyyy-MM-dd).
     * @return A list of DemandeResponseDTO objects that match the given SIREN and date range.
     * @throws AnnuaireException If the provided SIREN does not exist.
     */
    List<DemandeResponseDTO> getBySirenAndDatesRange(String siren, String dateDebutStr, String dateFinStr);

    /**
     * Retrieves a {@link DemandeResponseDTO} by the given request ID.
     *
     * @param ediRequestId the unique identifier of the request
     * @return the corresponding {@link DemandeResponseDTO}
     * @throws AnnuaireException if no request is found with the given ID
     */
    DemandeResponseDTO getByEdiRequestId(UUID ediRequestId);
}
