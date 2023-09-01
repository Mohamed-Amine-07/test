package com.generix.legalreferential.service.todelete;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.enumeration.PlatformType;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.domain.enumeration.TypeModificationCode;
import com.generix.legalreferential.web.rest.AddressLineResource;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import javax.persistence.EntityManager;

/**
 * Integration tests for the {@link AddressLineResource} REST controller.
 */
public class AddressLineResourceIT {

    private static final String DEFAULT_ADDRESS_LINE_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS_LINE_CODE = "BBBBBBBBBB";

    private static final Instant DEFAULT_APPLICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_APPLICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final TypeModificationCode DEFAULT_CODE_TYPE_MODIFICATION = TypeModificationCode.A;
    private static final TypeModificationCode UPDATED_CODE_TYPE_MODIFICATION = TypeModificationCode.M;

    private static final String DEFAULT_MODIFICATION_ID = "AAAAAAAAAA";
    private static final String UPDATED_MODIFICATION_ID = "BBBBBBBBBB";

    private static final TypeEntiteDestinataire DEFAULT_ENTITY_TYPE = TypeEntiteDestinataire.PUBLIQUE;
    private static final TypeEntiteDestinataire UPDATED_ENTITY_TYPE = TypeEntiteDestinataire.ASSUJETTI;

    private static final Statut DEFAULT_INVOICING_LINE_STATUS = Statut.ACTIF;
    private static final Statut UPDATED_INVOICING_LINE_STATUS = Statut.INACTIF;

    private static final PlatformType DEFAULT_PLATFORM_TYPE = PlatformType.PPF;
    private static final PlatformType UPDATED_PLATFORM_TYPE = PlatformType.PDP;

    private static final Integer DEFAULT_PLATFORM_RECEPTION_REG_NUMBER = 1;
    private static final Integer UPDATED_PLATFORM_RECEPTION_REG_NUMBER = 2;
    private static final Integer SMALLER_PLATFORM_RECEPTION_REG_NUMBER = 1 - 1;

    private static final String DEFAULT_PDP_SOCIAL_RAISON = "AAAAAAAAAA";
    private static final String UPDATED_PDP_SOCIAL_RAISON = "BBBBBBBBBB";

    private static final String DEFAULT_PDP_COMMERCIAL_NAME = "AAAAAAAAAA";
    private static final String UPDATED_PDP_COMMERCIAL_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT = "AAAAAAAAAA";
    private static final String UPDATED_PLATFORM_RECEPTION_DATA_CONTACT = "BBBBBBBBBB";

    private static final Instant DEFAULT_PLATFORM_PERIOD_START = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_PLATFORM_PERIOD_START = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_PLATFORM_PERIOD_END = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_PLATFORM_PERIOD_END = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Statut DEFAULT_PLATFORM_RECEPTION_STATE = Statut.ACTIF;
    private static final Statut UPDATED_PLATFORM_RECEPTION_STATE = Statut.INACTIF;

    private static final Boolean DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT = false;
    private static final Boolean UPDATED_MANAGEMENT_LEGAL_ENGAGEMENT = true;

    private static final Boolean DEFAULT_MANAGEMENT_SERVICE = false;
    private static final Boolean UPDATED_MANAGEMENT_SERVICE = true;

    private static final Boolean DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL = false;
    private static final Boolean UPDATED_MANAGEMENT_SERVICE_OR_LEGAL = true;

    private static final Boolean DEFAULT_MOA = false;
    private static final Boolean UPDATED_MOA = true;

    private static final Boolean DEFAULT_MOA_ONLY = false;
    private static final Boolean UPDATED_MOA_ONLY = true;

    private static final Boolean DEFAULT_MANAGEMENT_STATE_PAYMENT = false;
    private static final Boolean UPDATED_MANAGEMENT_STATE_PAYMENT = true;

    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_MODIFICATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/address-lines";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong count = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    private AddressLine addressLine;

    /**
     * Create an entity for this test.
     * <p>
     * This is a static method, as tests for other entities might also need it, if they test an entity
     * which requires the current entity.
     */
    public static AddressLine createEntity(EntityManager em) {
        AddressLine addressLine = new AddressLine()
            .addressLineCode(DEFAULT_ADDRESS_LINE_CODE)
            .applicationDate(DEFAULT_APPLICATION_DATE)
            .codeTypeModification(DEFAULT_CODE_TYPE_MODIFICATION)
            .modificationId(DEFAULT_MODIFICATION_ID)
            .entityType(DEFAULT_ENTITY_TYPE)
            .invoicingLineStatus(DEFAULT_INVOICING_LINE_STATUS)
            .platformType(DEFAULT_PLATFORM_TYPE)
            .platformReceptionRegNumber(DEFAULT_PLATFORM_RECEPTION_REG_NUMBER)
            .pdpSocialRaison(DEFAULT_PDP_SOCIAL_RAISON)
            .pdpCommercialName(DEFAULT_PDP_COMMERCIAL_NAME)
            .platformReceptionDataContact(DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT)
            .platformPeriodStart(DEFAULT_PLATFORM_PERIOD_START)
            .platformPeriodEnd(DEFAULT_PLATFORM_PERIOD_END)
            .platformReceptionState(DEFAULT_PLATFORM_RECEPTION_STATE)
            .managementLegalEngagement(DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT)
            .managementService(DEFAULT_MANAGEMENT_SERVICE)
            .managementServiceOrLegal(DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL)
            .moa(DEFAULT_MOA)
            .moaOnly(DEFAULT_MOA_ONLY)
            .managementStatePayment(DEFAULT_MANAGEMENT_STATE_PAYMENT)
            .modificationDate(DEFAULT_MODIFICATION_DATE);
        return addressLine;
    }
}
