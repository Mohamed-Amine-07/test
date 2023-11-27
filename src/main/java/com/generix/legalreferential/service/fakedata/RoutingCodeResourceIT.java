package com.generix.legalreferential.service.fakedata;

import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.enumeration.Type;
import java.time.Instant;

public class RoutingCodeResourceIT {

    private static final String DEFAULT_ROUTING_CODE = "AAAAAAAAAA";
    private static final String DEFAULT_LABEL = "LABEL AAA";
    private static final Type DEFAULT_TYPE = Type.DUNS;
    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);

    /**
     * Create an entity for fakedata.
     * <p>
     */
    public static RoutingCode createEntity() {
        RoutingCode routingCode = new RoutingCode().routingCode(DEFAULT_ROUTING_CODE).label(DEFAULT_LABEL).type(DEFAULT_TYPE);
        return routingCode;
    }
}
