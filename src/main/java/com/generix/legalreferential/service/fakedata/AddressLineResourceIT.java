package com.generix.legalreferential.service.fakedata;

import com.generix.legalreferential.domain.AddressLine;
import com.generix.legalreferential.domain.enumeration.PlatformType;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.domain.enumeration.TypeModificationCode;
import java.time.Instant;

public class AddressLineResourceIT {

    private static final String DEFAULT_ADDRESS_LINE_CODE = "AAAAAAAAAA";
    private static final Instant DEFAULT_APPLICATION_DATE = Instant.ofEpochMilli(0L);
    private static final TypeModificationCode DEFAULT_CODE_TYPE_MODIFICATION = TypeModificationCode.A;
    private static final String DEFAULT_MODIFICATION_ID = "AAAAAAAAAA";
    private static final TypeEntiteDestinataire DEFAULT_ENTITY_TYPE = TypeEntiteDestinataire.PUBLIQUE;
    private static final Statut DEFAULT_INVOICING_LINE_STATUS = Statut.ACTIF;
    private static final PlatformType DEFAULT_PLATFORM_TYPE = PlatformType.PPF;
    private static final Integer DEFAULT_PLATFORM_RECEPTION_REG_NUMBER = 1;
    private static final String DEFAULT_PDP_SOCIAL_RAISON = "SOCIAL RAISON";
    private static final String DEFAULT_PDP_COMMERCIAL_NAME = "PDP COM NAME";
    private static final String DEFAULT_PLATFORM_RECEPTION_DATA_CONTACT = "contact platform";
    private static final Instant DEFAULT_PLATFORM_PERIOD_START = Instant.ofEpochMilli(0L);
    private static final Instant DEFAULT_PLATFORM_PERIOD_END = Instant.ofEpochMilli(0L);
    private static final Statut DEFAULT_PLATFORM_RECEPTION_STATE = Statut.ACTIF;
    private static final Boolean DEFAULT_MANAGEMENT_LEGAL_ENGAGEMENT = false;
    private static final Boolean DEFAULT_MANAGEMENT_SERVICE = false;
    private static final Boolean DEFAULT_MANAGEMENT_SERVICE_OR_LEGAL = false;
    private static final Boolean DEFAULT_MOA = true;
    private static final Boolean DEFAULT_MOA_ONLY = true;
    private static final Boolean DEFAULT_MANAGEMENT_STATE_PAYMENT = true;
    private static final Instant DEFAULT_MODIFICATION_DATE = Instant.ofEpochMilli(0L);

    /**
     * Create an entity for fakedata.
     * <p>
     */
    public static AddressLine createEntity() {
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
            .managementStatePayment(DEFAULT_MANAGEMENT_STATE_PAYMENT);
        return addressLine;
    }
}
