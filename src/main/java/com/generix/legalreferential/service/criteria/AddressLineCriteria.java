package com.generix.legalreferential.service.criteria;

import com.generix.legalreferential.domain.enumeration.PlatformType;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.domain.enumeration.TypeModificationCode;
import java.io.Serializable;
import java.util.Objects;
import org.springdoc.api.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.generix.legalreferential.domain.AddressLine} entity. This class is used
 * in {@link com.generix.legalreferential.web.rest.AddressLineResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /address-lines?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AddressLineCriteria implements Serializable, Criteria {

    /**
     * Class for filtering TypeModificationCode
     */
    public static class TypeModificationCodeFilter extends Filter<TypeModificationCode> {

        public TypeModificationCodeFilter() {}

        public TypeModificationCodeFilter(TypeModificationCodeFilter filter) {
            super(filter);
        }

        @Override
        public TypeModificationCodeFilter copy() {
            return new TypeModificationCodeFilter(this);
        }
    }

    /**
     * Class for filtering TypeEntiteDestinataire
     */
    public static class TypeEntiteDestinataireFilter extends Filter<TypeEntiteDestinataire> {

        public TypeEntiteDestinataireFilter() {}

        public TypeEntiteDestinataireFilter(TypeEntiteDestinataireFilter filter) {
            super(filter);
        }

        @Override
        public TypeEntiteDestinataireFilter copy() {
            return new TypeEntiteDestinataireFilter(this);
        }
    }

    /**
     * Class for filtering Statut
     */
    public static class StatutFilter extends Filter<Statut> {

        public StatutFilter() {}

        public StatutFilter(StatutFilter filter) {
            super(filter);
        }

        @Override
        public StatutFilter copy() {
            return new StatutFilter(this);
        }
    }

    /**
     * Class for filtering PlatformType
     */
    public static class PlatformTypeFilter extends Filter<PlatformType> {

        public PlatformTypeFilter() {}

        public PlatformTypeFilter(PlatformTypeFilter filter) {
            super(filter);
        }

        @Override
        public PlatformTypeFilter copy() {
            return new PlatformTypeFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter addressLineCode;

    private InstantFilter applicationDate;

    private TypeModificationCodeFilter codeTypeModification;

    private StringFilter modificationId;

    private TypeEntiteDestinataireFilter entityType;

    private StatutFilter invoicingLineStatus;

    private PlatformTypeFilter platformType;

    private IntegerFilter platformReceptionRegNumber;

    private StringFilter pdpSocialRaison;

    private StringFilter pdpCommercialName;

    private StringFilter platformReceptionDataContact;

    private InstantFilter platformPeriodStart;

    private InstantFilter platformPeriodEnd;

    private StatutFilter platformReceptionState;

    private BooleanFilter managementLegalEngagement;

    private BooleanFilter managementService;

    private BooleanFilter managementServiceOrLegal;

    private BooleanFilter moa;

    private BooleanFilter moaOnly;

    private BooleanFilter managementStatePayment;

    private InstantFilter modificationDate;

    private LongFilter pkRoutingCodeId;

    private LongFilter fkAddressLineSirenId;

    private LongFilter fkAddressLineSiretId;

    private Boolean distinct;

    public AddressLineCriteria() {}

    public AddressLineCriteria(AddressLineCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.addressLineCode = other.addressLineCode == null ? null : other.addressLineCode.copy();
        this.applicationDate = other.applicationDate == null ? null : other.applicationDate.copy();
        this.codeTypeModification = other.codeTypeModification == null ? null : other.codeTypeModification.copy();
        this.modificationId = other.modificationId == null ? null : other.modificationId.copy();
        this.entityType = other.entityType == null ? null : other.entityType.copy();
        this.invoicingLineStatus = other.invoicingLineStatus == null ? null : other.invoicingLineStatus.copy();
        this.platformType = other.platformType == null ? null : other.platformType.copy();
        this.platformReceptionRegNumber = other.platformReceptionRegNumber == null ? null : other.platformReceptionRegNumber.copy();
        this.pdpSocialRaison = other.pdpSocialRaison == null ? null : other.pdpSocialRaison.copy();
        this.pdpCommercialName = other.pdpCommercialName == null ? null : other.pdpCommercialName.copy();
        this.platformReceptionDataContact = other.platformReceptionDataContact == null ? null : other.platformReceptionDataContact.copy();
        this.platformPeriodStart = other.platformPeriodStart == null ? null : other.platformPeriodStart.copy();
        this.platformPeriodEnd = other.platformPeriodEnd == null ? null : other.platformPeriodEnd.copy();
        this.platformReceptionState = other.platformReceptionState == null ? null : other.platformReceptionState.copy();
        this.managementLegalEngagement = other.managementLegalEngagement == null ? null : other.managementLegalEngagement.copy();
        this.managementService = other.managementService == null ? null : other.managementService.copy();
        this.managementServiceOrLegal = other.managementServiceOrLegal == null ? null : other.managementServiceOrLegal.copy();
        this.moa = other.moa == null ? null : other.moa.copy();
        this.moaOnly = other.moaOnly == null ? null : other.moaOnly.copy();
        this.managementStatePayment = other.managementStatePayment == null ? null : other.managementStatePayment.copy();
        this.modificationDate = other.modificationDate == null ? null : other.modificationDate.copy();
        this.pkRoutingCodeId = other.pkRoutingCodeId == null ? null : other.pkRoutingCodeId.copy();
        this.fkAddressLineSirenId = other.fkAddressLineSirenId == null ? null : other.fkAddressLineSirenId.copy();
        this.fkAddressLineSiretId = other.fkAddressLineSiretId == null ? null : other.fkAddressLineSiretId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public AddressLineCriteria copy() {
        return new AddressLineCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public LongFilter id() {
        if (id == null) {
            id = new LongFilter();
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getAddressLineCode() {
        return addressLineCode;
    }

    public StringFilter addressLineCode() {
        if (addressLineCode == null) {
            addressLineCode = new StringFilter();
        }
        return addressLineCode;
    }

    public void setAddressLineCode(StringFilter addressLineCode) {
        this.addressLineCode = addressLineCode;
    }

    public InstantFilter getApplicationDate() {
        return applicationDate;
    }

    public InstantFilter applicationDate() {
        if (applicationDate == null) {
            applicationDate = new InstantFilter();
        }
        return applicationDate;
    }

    public void setApplicationDate(InstantFilter applicationDate) {
        this.applicationDate = applicationDate;
    }

    public TypeModificationCodeFilter getCodeTypeModification() {
        return codeTypeModification;
    }

    public TypeModificationCodeFilter codeTypeModification() {
        if (codeTypeModification == null) {
            codeTypeModification = new TypeModificationCodeFilter();
        }
        return codeTypeModification;
    }

    public void setCodeTypeModification(TypeModificationCodeFilter codeTypeModification) {
        this.codeTypeModification = codeTypeModification;
    }

    public StringFilter getModificationId() {
        return modificationId;
    }

    public StringFilter modificationId() {
        if (modificationId == null) {
            modificationId = new StringFilter();
        }
        return modificationId;
    }

    public void setModificationId(StringFilter modificationId) {
        this.modificationId = modificationId;
    }

    public TypeEntiteDestinataireFilter getEntityType() {
        return entityType;
    }

    public TypeEntiteDestinataireFilter entityType() {
        if (entityType == null) {
            entityType = new TypeEntiteDestinataireFilter();
        }
        return entityType;
    }

    public void setEntityType(TypeEntiteDestinataireFilter entityType) {
        this.entityType = entityType;
    }

    public StatutFilter getInvoicingLineStatus() {
        return invoicingLineStatus;
    }

    public StatutFilter invoicingLineStatus() {
        if (invoicingLineStatus == null) {
            invoicingLineStatus = new StatutFilter();
        }
        return invoicingLineStatus;
    }

    public void setInvoicingLineStatus(StatutFilter invoicingLineStatus) {
        this.invoicingLineStatus = invoicingLineStatus;
    }

    public PlatformTypeFilter getPlatformType() {
        return platformType;
    }

    public PlatformTypeFilter platformType() {
        if (platformType == null) {
            platformType = new PlatformTypeFilter();
        }
        return platformType;
    }

    public void setPlatformType(PlatformTypeFilter platformType) {
        this.platformType = platformType;
    }

    public IntegerFilter getPlatformReceptionRegNumber() {
        return platformReceptionRegNumber;
    }

    public IntegerFilter platformReceptionRegNumber() {
        if (platformReceptionRegNumber == null) {
            platformReceptionRegNumber = new IntegerFilter();
        }
        return platformReceptionRegNumber;
    }

    public void setPlatformReceptionRegNumber(IntegerFilter platformReceptionRegNumber) {
        this.platformReceptionRegNumber = platformReceptionRegNumber;
    }

    public StringFilter getPdpSocialRaison() {
        return pdpSocialRaison;
    }

    public StringFilter pdpSocialRaison() {
        if (pdpSocialRaison == null) {
            pdpSocialRaison = new StringFilter();
        }
        return pdpSocialRaison;
    }

    public void setPdpSocialRaison(StringFilter pdpSocialRaison) {
        this.pdpSocialRaison = pdpSocialRaison;
    }

    public StringFilter getPdpCommercialName() {
        return pdpCommercialName;
    }

    public StringFilter pdpCommercialName() {
        if (pdpCommercialName == null) {
            pdpCommercialName = new StringFilter();
        }
        return pdpCommercialName;
    }

    public void setPdpCommercialName(StringFilter pdpCommercialName) {
        this.pdpCommercialName = pdpCommercialName;
    }

    public StringFilter getPlatformReceptionDataContact() {
        return platformReceptionDataContact;
    }

    public StringFilter platformReceptionDataContact() {
        if (platformReceptionDataContact == null) {
            platformReceptionDataContact = new StringFilter();
        }
        return platformReceptionDataContact;
    }

    public void setPlatformReceptionDataContact(StringFilter platformReceptionDataContact) {
        this.platformReceptionDataContact = platformReceptionDataContact;
    }

    public InstantFilter getPlatformPeriodStart() {
        return platformPeriodStart;
    }

    public InstantFilter platformPeriodStart() {
        if (platformPeriodStart == null) {
            platformPeriodStart = new InstantFilter();
        }
        return platformPeriodStart;
    }

    public void setPlatformPeriodStart(InstantFilter platformPeriodStart) {
        this.platformPeriodStart = platformPeriodStart;
    }

    public InstantFilter getPlatformPeriodEnd() {
        return platformPeriodEnd;
    }

    public InstantFilter platformPeriodEnd() {
        if (platformPeriodEnd == null) {
            platformPeriodEnd = new InstantFilter();
        }
        return platformPeriodEnd;
    }

    public void setPlatformPeriodEnd(InstantFilter platformPeriodEnd) {
        this.platformPeriodEnd = platformPeriodEnd;
    }

    public StatutFilter getPlatformReceptionState() {
        return platformReceptionState;
    }

    public StatutFilter platformReceptionState() {
        if (platformReceptionState == null) {
            platformReceptionState = new StatutFilter();
        }
        return platformReceptionState;
    }

    public void setPlatformReceptionState(StatutFilter platformReceptionState) {
        this.platformReceptionState = platformReceptionState;
    }

    public BooleanFilter getManagementLegalEngagement() {
        return managementLegalEngagement;
    }

    public BooleanFilter managementLegalEngagement() {
        if (managementLegalEngagement == null) {
            managementLegalEngagement = new BooleanFilter();
        }
        return managementLegalEngagement;
    }

    public void setManagementLegalEngagement(BooleanFilter managementLegalEngagement) {
        this.managementLegalEngagement = managementLegalEngagement;
    }

    public BooleanFilter getManagementService() {
        return managementService;
    }

    public BooleanFilter managementService() {
        if (managementService == null) {
            managementService = new BooleanFilter();
        }
        return managementService;
    }

    public void setManagementService(BooleanFilter managementService) {
        this.managementService = managementService;
    }

    public BooleanFilter getManagementServiceOrLegal() {
        return managementServiceOrLegal;
    }

    public BooleanFilter managementServiceOrLegal() {
        if (managementServiceOrLegal == null) {
            managementServiceOrLegal = new BooleanFilter();
        }
        return managementServiceOrLegal;
    }

    public void setManagementServiceOrLegal(BooleanFilter managementServiceOrLegal) {
        this.managementServiceOrLegal = managementServiceOrLegal;
    }

    public BooleanFilter getMoa() {
        return moa;
    }

    public BooleanFilter moa() {
        if (moa == null) {
            moa = new BooleanFilter();
        }
        return moa;
    }

    public void setMoa(BooleanFilter moa) {
        this.moa = moa;
    }

    public BooleanFilter getMoaOnly() {
        return moaOnly;
    }

    public BooleanFilter moaOnly() {
        if (moaOnly == null) {
            moaOnly = new BooleanFilter();
        }
        return moaOnly;
    }

    public void setMoaOnly(BooleanFilter moaOnly) {
        this.moaOnly = moaOnly;
    }

    public BooleanFilter getManagementStatePayment() {
        return managementStatePayment;
    }

    public BooleanFilter managementStatePayment() {
        if (managementStatePayment == null) {
            managementStatePayment = new BooleanFilter();
        }
        return managementStatePayment;
    }

    public void setManagementStatePayment(BooleanFilter managementStatePayment) {
        this.managementStatePayment = managementStatePayment;
    }

    public InstantFilter getModificationDate() {
        return modificationDate;
    }

    public InstantFilter modificationDate() {
        if (modificationDate == null) {
            modificationDate = new InstantFilter();
        }
        return modificationDate;
    }

    public void setModificationDate(InstantFilter modificationDate) {
        this.modificationDate = modificationDate;
    }

    public LongFilter getPkRoutingCodeId() {
        return pkRoutingCodeId;
    }

    public LongFilter pkRoutingCodeId() {
        if (pkRoutingCodeId == null) {
            pkRoutingCodeId = new LongFilter();
        }
        return pkRoutingCodeId;
    }

    public void setPkRoutingCodeId(LongFilter pkRoutingCodeId) {
        this.pkRoutingCodeId = pkRoutingCodeId;
    }

    public LongFilter getFkAddressLineSirenId() {
        return fkAddressLineSirenId;
    }

    public LongFilter fkAddressLineSirenId() {
        if (fkAddressLineSirenId == null) {
            fkAddressLineSirenId = new LongFilter();
        }
        return fkAddressLineSirenId;
    }

    public void setFkAddressLineSirenId(LongFilter fkAddressLineSirenId) {
        this.fkAddressLineSirenId = fkAddressLineSirenId;
    }

    public LongFilter getFkAddressLineSiretId() {
        return fkAddressLineSiretId;
    }

    public LongFilter fkAddressLineSiretId() {
        if (fkAddressLineSiretId == null) {
            fkAddressLineSiretId = new LongFilter();
        }
        return fkAddressLineSiretId;
    }

    public void setFkAddressLineSiretId(LongFilter fkAddressLineSiretId) {
        this.fkAddressLineSiretId = fkAddressLineSiretId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final AddressLineCriteria that = (AddressLineCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(addressLineCode, that.addressLineCode) &&
            Objects.equals(applicationDate, that.applicationDate) &&
            Objects.equals(codeTypeModification, that.codeTypeModification) &&
            Objects.equals(modificationId, that.modificationId) &&
            Objects.equals(entityType, that.entityType) &&
            Objects.equals(invoicingLineStatus, that.invoicingLineStatus) &&
            Objects.equals(platformType, that.platformType) &&
            Objects.equals(platformReceptionRegNumber, that.platformReceptionRegNumber) &&
            Objects.equals(pdpSocialRaison, that.pdpSocialRaison) &&
            Objects.equals(pdpCommercialName, that.pdpCommercialName) &&
            Objects.equals(platformReceptionDataContact, that.platformReceptionDataContact) &&
            Objects.equals(platformPeriodStart, that.platformPeriodStart) &&
            Objects.equals(platformPeriodEnd, that.platformPeriodEnd) &&
            Objects.equals(platformReceptionState, that.platformReceptionState) &&
            Objects.equals(managementLegalEngagement, that.managementLegalEngagement) &&
            Objects.equals(managementService, that.managementService) &&
            Objects.equals(managementServiceOrLegal, that.managementServiceOrLegal) &&
            Objects.equals(moa, that.moa) &&
            Objects.equals(moaOnly, that.moaOnly) &&
            Objects.equals(managementStatePayment, that.managementStatePayment) &&
            Objects.equals(modificationDate, that.modificationDate) &&
            Objects.equals(pkRoutingCodeId, that.pkRoutingCodeId) &&
            Objects.equals(fkAddressLineSirenId, that.fkAddressLineSirenId) &&
            Objects.equals(fkAddressLineSiretId, that.fkAddressLineSiretId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            addressLineCode,
            applicationDate,
            codeTypeModification,
            modificationId,
            entityType,
            invoicingLineStatus,
            platformType,
            platformReceptionRegNumber,
            pdpSocialRaison,
            pdpCommercialName,
            platformReceptionDataContact,
            platformPeriodStart,
            platformPeriodEnd,
            platformReceptionState,
            managementLegalEngagement,
            managementService,
            managementServiceOrLegal,
            moa,
            moaOnly,
            managementStatePayment,
            modificationDate,
            pkRoutingCodeId,
            fkAddressLineSirenId,
            fkAddressLineSiretId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AddressLineCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (addressLineCode != null ? "addressLineCode=" + addressLineCode + ", " : "") +
            (applicationDate != null ? "applicationDate=" + applicationDate + ", " : "") +
            (codeTypeModification != null ? "codeTypeModification=" + codeTypeModification + ", " : "") +
            (modificationId != null ? "modificationId=" + modificationId + ", " : "") +
            (entityType != null ? "entityType=" + entityType + ", " : "") +
            (invoicingLineStatus != null ? "invoicingLineStatus=" + invoicingLineStatus + ", " : "") +
            (platformType != null ? "platformType=" + platformType + ", " : "") +
            (platformReceptionRegNumber != null ? "platformReceptionRegNumber=" + platformReceptionRegNumber + ", " : "") +
            (pdpSocialRaison != null ? "pdpSocialRaison=" + pdpSocialRaison + ", " : "") +
            (pdpCommercialName != null ? "pdpCommercialName=" + pdpCommercialName + ", " : "") +
            (platformReceptionDataContact != null ? "platformReceptionDataContact=" + platformReceptionDataContact + ", " : "") +
            (platformPeriodStart != null ? "platformPeriodStart=" + platformPeriodStart + ", " : "") +
            (platformPeriodEnd != null ? "platformPeriodEnd=" + platformPeriodEnd + ", " : "") +
            (platformReceptionState != null ? "platformReceptionState=" + platformReceptionState + ", " : "") +
            (managementLegalEngagement != null ? "managementLegalEngagement=" + managementLegalEngagement + ", " : "") +
            (managementService != null ? "managementService=" + managementService + ", " : "") +
            (managementServiceOrLegal != null ? "managementServiceOrLegal=" + managementServiceOrLegal + ", " : "") +
            (moa != null ? "moa=" + moa + ", " : "") +
            (moaOnly != null ? "moaOnly=" + moaOnly + ", " : "") +
            (managementStatePayment != null ? "managementStatePayment=" + managementStatePayment + ", " : "") +
            (modificationDate != null ? "modificationDate=" + modificationDate + ", " : "") +
            (pkRoutingCodeId != null ? "pkRoutingCodeId=" + pkRoutingCodeId + ", " : "") +
            (fkAddressLineSirenId != null ? "fkAddressLineSirenId=" + fkAddressLineSirenId + ", " : "") +
            (fkAddressLineSiretId != null ? "fkAddressLineSiretId=" + fkAddressLineSiretId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
