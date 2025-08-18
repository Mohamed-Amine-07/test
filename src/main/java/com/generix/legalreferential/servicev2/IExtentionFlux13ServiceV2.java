package com.generix.legalreferential.servicev2;

import com.generix.legalreferential.dtov2.annuaire.BatchImport;
import com.generix.legalreferential.dtov2.annuaire.BatchImportContent;
import com.generix.legalreferential.dtov2.request.LignesAnnuaireEtCodesRoutageIdRequeteGetRequest;
import com.generix.legalreferential.dtov2.response.LignesAnnuaireEtCodesRoutageGet202Response;
import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.error.AnnuaireException;
import java.util.List;
import java.util.UUID;

/**
 * This interface provides methods for handling tracking and batch import operations specific to extension services in the legal referential
 * domain. These operations include retrieving data using a SIREN number within a specified date range, fetching batch import data by unique
 * request IDs, and updating the status of a tracking request.
 */
public interface IExtentionFlux13ServiceV2 {
    /**
     * Retrieves a list of DemandeResponseDTO objects based on the given SIREN number and a date range. It first validates if the provided
     * SIREN exists, then fetches tracking records within the specified date range, and finally maps them to DemandeResponseDTO.
     *
     * @param siren        The SIREN number of the requester.
     * @param dateDebutStr The start date of the search range format (yyyy-MM-dd).
     * @param dateFinStr   The end date of the search range in format (yyyy-MM-dd).
     * @return A list of DemandeResponseDTO objects that match the given SIREN and date range.
     * @throws AnnuaireException If the provided SIREN does not exist.
     */
    List<BatchImport> getBySirenAndDatesRange(String siren, String dateDebutStr, String dateFinStr);

    /**
     * Retrieves a {@link BatchImport} by the given request ID.
     *
     * @param idRequete the unique identifier of the request
     * @return the corresponding {@link BatchImport}
     * @throws AnnuaireException if no request is found with the given ID
     */
    BatchImport getByEdiRequestId(UUID idRequete);

    /**
     * Updates the status of a tracking request based on the provided unique request ID and status update data.
     *
     * @param idRequete              The unique identifier of the request to update.
     * @param updateStatusRequestDTO A DTO containing the new status and an optional reason for the update.
     */
    void updateStatus(UUID idRequete, LignesAnnuaireEtCodesRoutageIdRequeteGetRequest updateStatusRequestDTO);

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
     * @param batchImportContent the request DTO containing the update details.
     * @param sirenDemandeur     the SIREN of the requesting entity.
     * @return {@link LignesAnnuaireEtCodesRoutageGet202Response} containing tracking details and file path.
     */
    LignesAnnuaireEtCodesRoutageGet202Response actualisationAnnuaire(BatchImportContent batchImportContent, String sirenDemandeur);
}
