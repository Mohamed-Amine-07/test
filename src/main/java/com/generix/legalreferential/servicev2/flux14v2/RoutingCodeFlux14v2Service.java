package com.generix.legalreferential.servicev2.flux14v2;

import com.generix.legalreferential.dtov2.flux14v2.RoutingCodePutRequest;

/**
 * Service Interface for managing Routing Code in Flux14v2.
 */
public interface RoutingCodeFlux14v2Service {

    /**
     * Update a routing code.
     *
     * @param routingCodePutRequest the entity to update.
     * @return the persisted entity.
     */
    void updateRoutingCode(RoutingCodePutRequest routingCodePutRequest);
}
