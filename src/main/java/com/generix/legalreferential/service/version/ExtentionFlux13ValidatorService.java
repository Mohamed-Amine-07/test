package com.generix.legalreferential.service.version;

import com.generix.legalreferential.service.dto.custom.flux13.AnnuaireActualisationRequestDTO;
import com.generix.legalreferential.service.error.AnnuaireException;

public interface ExtentionFlux13ValidatorService {
    /**
     * Validates the given {@link AnnuaireActualisationRequestDTO} request DTO.
     *
     * <ul>
     *     <li>
     *     Ensures that each address line adheres to business rules such as:</li>
     *     <ol>
     *              <li>Validation of SIRET and suffixe coexistence</li>
     *              <li>Ensuring SIRET starts with the given SIREN</li>
     *              <li>Routing code should not exist without a SIRET</li>
     *              <li>Date range validation based on today's date</li>
     *              <li>Checks existing addressLine with same combination in the provided list</li>
     *              <li>Checking the existence of platform, SIREN and siret if given records</li>
     *              <li>Ensuring uniqueness of address lines based on given criteria</li>
     *              <li>Validating modification and deletion constraints</li>
     *     </ol>
     *     </li>
     *     <li>
     *           Ensures that each Routing Code adheres to business rules such as:</li>
     *           <ol>
     *                    <li>Checks if this RoutingCode exists by identifiantRoutag and siret already in the given list</li>
     *                    <li>Checks if the SIRET record is present and active for the given SIRET value.</li>
     *           </ol>
     *           </li>
     * </ul>
     *
     * @param dto the request DTO containing address lines to validate
     * @throws AnnuaireException if any validation rule is violated
     */
    void validateAnnuaireActualisationRequestDTO(AnnuaireActualisationRequestDTO dto);
}
