package com.generix.legalreferential.servicev2.flux14v2;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.generix.legalreferential.dtov2.flux14v2.SirenPutRequest;

/**
 * Service Interface for managing Siren in Flux14v2.
 */
public interface SirenFlux14v2Service {

    /**
     * Process a Siren PUT request from Flux14v2.
     *
     * @param sirenPutRequest the entity to save.
     */
    void putSiren(SirenPutRequest sirenPutRequest) throws InvalidFormatException;
}
