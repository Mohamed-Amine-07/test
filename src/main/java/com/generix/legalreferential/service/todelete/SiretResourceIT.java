package com.generix.legalreferential.service.todelete;

import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.enumeration.TypeEntity;
import com.generix.legalreferential.web.rest.SiretResource;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import javax.persistence.EntityManager;

/**
 * Integration tests for the {@link SiretResource} REST controller.
 */
public class SiretResourceIT {

    private static final String DEFAULT_SIRET_NUM = "AAAAAAAAAA";
    private static final String UPDATED_SIRET_NUM = "BBBBBBBBBB";

    private static final TypeEntity DEFAULT_PRINCIPAL_ESTABLISHMENT = TypeEntity.P;
    private static final TypeEntity UPDATED_PRINCIPAL_ESTABLISHMENT = TypeEntity.S;

    private static final String DEFAULT_LABEL = "AAAAAAAAAA";
    private static final String UPDATED_LABEL = "BBBBBBBBBB";

    private static final String DEFAULT_ADDRESS_LIGNE_1 = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS_LIGNE_1 = "BBBBBBBBBB";

    private static final String DEFAULT_ADDRESS_LIGNE_2 = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS_LIGNE_2 = "BBBBBBBBBB";

    private static final String DEFAULT_ADDRESS_LIGNE_3 = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS_LIGNE_3 = "BBBBBBBBBB";

    private static final String DEFAULT_TOWN = "AAAAAAAAAA";
    private static final String UPDATED_TOWN = "BBBBBBBBBB";

    private static final Integer DEFAULT_POSTAL_CODE = 1;
    private static final Integer UPDATED_POSTAL_CODE = 2;
    private static final Integer SMALLER_POSTAL_CODE = 1 - 1;

    private static final String DEFAULT_COUNTRY = "AAAAAAAAAA";
    private static final String UPDATED_COUNTRY = "BBBBBBBBBB";

    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_MODIFICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/sirets";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    private Siret siret;

    /**
     * Create an entity for this test.
     * <p>
     * This is a static method, as tests for other entities might also need it, if they test an entity
     * which requires the current entity.
     */
    public static Siret createEntity(EntityManager em) {
        Siret siret = new Siret()
            .siretNum(DEFAULT_SIRET_NUM)
            .principalEstablishment(DEFAULT_PRINCIPAL_ESTABLISHMENT)
            .label(DEFAULT_LABEL)
            .addressLigne1(DEFAULT_ADDRESS_LIGNE_1)
            .addressLigne2(DEFAULT_ADDRESS_LIGNE_2)
            .addressLigne3(DEFAULT_ADDRESS_LIGNE_3)
            .town(DEFAULT_TOWN)
            .postalCode(DEFAULT_POSTAL_CODE)
            .country(DEFAULT_COUNTRY)
            .modificationDate(DEFAULT_MODIFICATION_DATE);
        return siret;
    }
}
