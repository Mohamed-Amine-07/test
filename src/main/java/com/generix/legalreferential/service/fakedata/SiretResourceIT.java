package com.generix.legalreferential.service.fakedata;

import com.generix.legalreferential.domain.Siret;
import com.generix.legalreferential.domain.enumeration.TypeEntity;
import java.time.Instant;

public class SiretResourceIT {

    private static final String DEFAULT_SIRET_NUM = "AAAAAAAAAA";
    private static final TypeEntity DEFAULT_PRINCIPAL_ESTABLISHMENT = TypeEntity.P;
    private static final String DEFAULT_LABEL = "label AAAAA";
    private static final String DEFAULT_ADDRESS_LIGNE_1 = "adr1 A";
    private static final String DEFAULT_ADDRESS_LIGNE_2 = "adr2 AB";
    private static final String DEFAULT_ADDRESS_LIGNE_3 = "adr3 ABC";
    private static final String DEFAULT_TOWN = "Paris";
    private static final Integer DEFAULT_POSTAL_CODE = 75001;
    private static final String DEFAULT_COUNTRY = "France";
    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);

    /**
     * Create an entity for fakedata.
     * <p>
     */
    public static Siret createEntity() {
        Siret siret = new Siret()
            .siretNum(DEFAULT_SIRET_NUM)
            .principalEstablishment(DEFAULT_PRINCIPAL_ESTABLISHMENT)
            .label(DEFAULT_LABEL)
            .addressLigne1(DEFAULT_ADDRESS_LIGNE_1)
            .addressLigne2(DEFAULT_ADDRESS_LIGNE_2)
            .addressLigne3(DEFAULT_ADDRESS_LIGNE_3)
            .town(DEFAULT_TOWN)
            .postalCode(DEFAULT_POSTAL_CODE)
            .country(DEFAULT_COUNTRY);
        return siret;
    }
}
