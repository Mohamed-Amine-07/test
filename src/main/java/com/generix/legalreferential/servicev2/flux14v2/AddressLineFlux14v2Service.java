package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.dtov2.flux14v2.AddressLinePutRequest;

/**
 * Service Interface for managing Address Line in Flux14v2.
 */
public interface AddressLineFlux14v2Service {

    /**
     * Update an address line.
     *
     * @param addressLinePutRequest the entity to update.
     * @return the persisted entity.
     */
    void updateAddressLine(AddressLinePutRequest addressLinePutRequest);
}
