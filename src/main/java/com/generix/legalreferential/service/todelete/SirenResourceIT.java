package com.generix.legalreferential.service.todelete;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.web.rest.SirenResource;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import javax.persistence.EntityManager;

/**
 * Integration tests for the {@link SirenResource} REST controller.
 */

public class SirenResourceIT {

    private static final String DEFAULT_SIREN_NUM = "AAAAAAAAA";
    private static final String UPDATED_SIREN_NUM = "BBBBBBBBB";

    private static final String DEFAULT_COMPANY_NAME = "AAAAAAAAAA";
    private static final String UPDATED_COMPANY_NAME = "BBBBBBBBBB";

    private static final TypeEntiteDestinataire DEFAULT_ENTITY_TYPE = TypeEntiteDestinataire.PUBLIQUE;
    private static final TypeEntiteDestinataire UPDATED_ENTITY_TYPE = TypeEntiteDestinataire.ASSUJETTI;

    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_MODIFICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/sirens";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    private Siren siren;

    /**
     * Create an entity for this test.
     * <p>
     * This is a static method, as tests for other entities might also need it, if they test an entity
     * which requires the current entity.
     */
    public static Siren createEntity(EntityManager em) {
        Siren siren = new Siren()
            .sirenNum(DEFAULT_SIREN_NUM)
            .companyName(DEFAULT_COMPANY_NAME)
            .entityType(DEFAULT_ENTITY_TYPE)
            .modificationDate(DEFAULT_MODIFICATION_DATE);
        return siren;
    }
}
