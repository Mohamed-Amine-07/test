package com.generix.legalreferential.service.todelete;

import com.generix.legalreferential.domain.RoutingCode;
import com.generix.legalreferential.domain.enumeration.Type;
import com.generix.legalreferential.web.rest.RoutingCodeResource;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import javax.persistence.EntityManager;

/**
 * Integration tests for the {@link RoutingCodeResource} REST controller.
 */
public class RoutingCodeResourceIT {

    private static final String DEFAULT_ROUTING_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ROUTING_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_LABEL = "AAAAAAAAAA";
    private static final String UPDATED_LABEL = "BBBBBBBBBB";

    private static final Type DEFAULT_TYPE = Type.DUNS;
    private static final Type UPDATED_TYPE = Type.GLN;

    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_MODIFICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/routing-codes";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    private RoutingCode routingCode;

    /**
     * Create an entity for this test.
     * <p>
     * This is a static method, as tests for other entities might also need it, if they test an entity
     * which requires the current entity.
     */
    public static RoutingCode createEntity(EntityManager em) {
        RoutingCode routingCode = new RoutingCode()
            .routingCode(DEFAULT_ROUTING_CODE)
            .label(DEFAULT_LABEL)
            .type(DEFAULT_TYPE)
            .modificationDate(DEFAULT_MODIFICATION_DATE);
        return routingCode;
    }
}
