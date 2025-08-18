package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.dtov2.flux14v2.SiretPutRequest;

/**
 * Service Interface for managing Siret in Flux14v2.
 */
public interface SiretFlux14v2Service {

    /**
     * Process a Siret PUT request from Flux14v2.
     *
     * @param siretPutRequest the request to process
     * @return the processed SiretPutRequest or null if deleted
     */
    SiretPutRequest putSiret(SiretPutRequest siretPutRequest);
}
