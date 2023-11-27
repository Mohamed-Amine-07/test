package com.generix.legalreferential.service.fakedata;

import com.generix.legalreferential.domain.Siren;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import java.time.Instant;

public class SirenResourceIT {

    private static final String DEFAULT_SIREN_NUM = "AAAAAAAAA";
    private static final String DEFAULT_COMPANY_NAME = "Numeryx";
    private static final TypeEntiteDestinataire DEFAULT_ENTITY_TYPE = TypeEntiteDestinataire.PUBLIQUE;
    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);

    /**
     * Create an entity for fakedata.
     * <p>
     */
    public static Siren createEntity() {
        Siren siren = new Siren().sirenNum(DEFAULT_SIREN_NUM).companyName(DEFAULT_COMPANY_NAME).entityType(DEFAULT_ENTITY_TYPE);
        return siren;
    }
}
