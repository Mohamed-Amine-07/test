package com.generix.legalreferential.service.dto;

import com.generix.legalreferential.domain.enumeration.PlatformType;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import com.generix.legalreferential.domain.enumeration.TypeModificationCode;
import com.generix.legalreferential.service.dto.validation.AddressLineDTOConstraint;
import com.generix.legalreferential.service.dto.validation.AddressLinePeriodConstraint;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.AddressLine} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
@AddressLineDTOConstraint
@AddressLinePeriodConstraint
public class AddressLineDTO implements Serializable {

    private static final long serialVersionUID = -3364212115830653260L;
    private Long id;

    @NotNull
    @Size(max = 125)
    private String addressLineCode;

    private Instant applicationDate;

    @NotNull
    private TypeModificationCode codeTypeModification;

    @NotNull
    @Size(max = 50)
    private String modificationId;

    @NotNull
    private TypeEntiteDestinataire entityType;

    @NotNull
    private Statut invoicingLineStatus;

    @NotNull
    private PlatformType platformType;

    @NotNull
    private Integer platformReceptionRegNumber;

    @NotNull
    @Size(max = 100)
    private String pdpSocialRaison;

    @Size(max = 100)
    private String pdpCommercialName;

    @Size(max = 100)
    private String platformReceptionDataContact;

    @NotNull
    private Instant platformPeriodStart;

    private Instant platformPeriodEnd;

    @NotNull
    private Statut platformReceptionState;

    private Boolean managementLegalEngagement;

    private Boolean managementService;

    private Boolean managementServiceOrLegal;

    private Boolean moa;

    private Boolean moaOnly;

    private Boolean managementStatePayment;

    private RoutingCodeDTO pkRoutingCode;

    private SirenDTO fkAddressLineSiren;

    private SiretDTO fkAddressLineSiret;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAddressLineCode() {
        return addressLineCode;
    }

    public void setAddressLineCode(String addressLineCode) {
        this.addressLineCode = addressLineCode;
    }

    public Instant getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(Instant applicationDate) {
        this.applicationDate = applicationDate;
    }

    public TypeModificationCode getCodeTypeModification() {
        return codeTypeModification;
    }

    public void setCodeTypeModification(TypeModificationCode codeTypeModification) {
        this.codeTypeModification = codeTypeModification;
    }

    public String getModificationId() {
        return modificationId;
    }

    public void setModificationId(String modificationId) {
        this.modificationId = modificationId;
    }

    public TypeEntiteDestinataire getEntityType() {
        return entityType;
    }

    public void setEntityType(TypeEntiteDestinataire entityType) {
        this.entityType = entityType;
    }

    public Statut getInvoicingLineStatus() {
        return invoicingLineStatus;
    }

    public void setInvoicingLineStatus(Statut invoicingLineStatus) {
        this.invoicingLineStatus = invoicingLineStatus;
    }

    public PlatformType getPlatformType() {
        return platformType;
    }

    public void setPlatformType(PlatformType platformType) {
        this.platformType = platformType;
    }

    public Integer getPlatformReceptionRegNumber() {
        return platformReceptionRegNumber;
    }

    public void setPlatformReceptionRegNumber(Integer platformReceptionRegNumber) {
        this.platformReceptionRegNumber = platformReceptionRegNumber;
    }

    public String getPdpSocialRaison() {
        return pdpSocialRaison;
    }

    public void setPdpSocialRaison(String pdpSocialRaison) {
        this.pdpSocialRaison = pdpSocialRaison;
    }

    public String getPdpCommercialName() {
        return pdpCommercialName;
    }

    public void setPdpCommercialName(String pdpCommercialName) {
        this.pdpCommercialName = pdpCommercialName;
    }

    public String getPlatformReceptionDataContact() {
        return platformReceptionDataContact;
    }

    public void setPlatformReceptionDataContact(String platformReceptionDataContact) {
        this.platformReceptionDataContact = platformReceptionDataContact;
    }

    public Instant getPlatformPeriodStart() {
        return platformPeriodStart;
    }

    public void setPlatformPeriodStart(Instant platformPeriodStart) {
        this.platformPeriodStart = platformPeriodStart;
    }

    public Instant getPlatformPeriodEnd() {
        return platformPeriodEnd;
    }

    public void setPlatformPeriodEnd(Instant platformPeriodEnd) {
        this.platformPeriodEnd = platformPeriodEnd;
    }

    public Statut getPlatformReceptionState() {
        return platformReceptionState;
    }

    public void setPlatformReceptionState(Statut platformReceptionState) {
        this.platformReceptionState = platformReceptionState;
    }

    public Boolean getManagementLegalEngagement() {
        return managementLegalEngagement;
    }

    public void setManagementLegalEngagement(Boolean managementLegalEngagement) {
        this.managementLegalEngagement = managementLegalEngagement;
    }

    public Boolean getManagementService() {
        return managementService;
    }

    public void setManagementService(Boolean managementService) {
        this.managementService = managementService;
    }

    public Boolean getManagementServiceOrLegal() {
        return managementServiceOrLegal;
    }

    public void setManagementServiceOrLegal(Boolean managementServiceOrLegal) {
        this.managementServiceOrLegal = managementServiceOrLegal;
    }

    public Boolean getMoa() {
        return moa;
    }

    public void setMoa(Boolean moa) {
        this.moa = moa;
    }

    public Boolean getMoaOnly() {
        return moaOnly;
    }

    public void setMoaOnly(Boolean moaOnly) {
        this.moaOnly = moaOnly;
    }

    public Boolean getManagementStatePayment() {
        return managementStatePayment;
    }

    public void setManagementStatePayment(Boolean managementStatePayment) {
        this.managementStatePayment = managementStatePayment;
    }

    public RoutingCodeDTO getPkRoutingCode() {
        return pkRoutingCode;
    }

    public void setPkRoutingCode(RoutingCodeDTO pkRoutingCode) {
        this.pkRoutingCode = pkRoutingCode;
    }

    public SirenDTO getFkAddressLineSiren() {
        return fkAddressLineSiren;
    }

    public void setFkAddressLineSiren(SirenDTO fkAddressLineSiren) {
        this.fkAddressLineSiren = fkAddressLineSiren;
    }

    public SiretDTO getFkAddressLineSiret() {
        return fkAddressLineSiret;
    }

    public void setFkAddressLineSiret(SiretDTO fkAddressLineSiret) {
        this.fkAddressLineSiret = fkAddressLineSiret;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AddressLineDTO)) {
            return false;
        }

        AddressLineDTO addressLineDTO = (AddressLineDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, addressLineDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AddressLineDTO{" +
            "id=" + getId() +
            ", addressLineCode='" + getAddressLineCode() + "'" +
            ", applicationDate='" + getApplicationDate() + "'" +
            ", codeTypeModification='" + getCodeTypeModification() + "'" +
            ", modificationId='" + getModificationId() + "'" +
            ", entityType='" + getEntityType() + "'" +
            ", invoicingLineStatus='" + getInvoicingLineStatus() + "'" +
            ", platformType='" + getPlatformType() + "'" +
            ", platformReceptionRegNumber=" + getPlatformReceptionRegNumber() +
            ", pdpSocialRaison='" + getPdpSocialRaison() + "'" +
            ", pdpCommercialName='" + getPdpCommercialName() + "'" +
            ", platformReceptionDataContact='" + getPlatformReceptionDataContact() + "'" +
            ", platformPeriodStart='" + getPlatformPeriodStart() + "'" +
            ", platformPeriodEnd='" + getPlatformPeriodEnd() + "'" +
            ", platformReceptionState='" + getPlatformReceptionState() + "'" +
            ", managementLegalEngagement='" + getManagementLegalEngagement() + "'" +
            ", managementService='" + getManagementService() + "'" +
            ", managementServiceOrLegal='" + getManagementServiceOrLegal() + "'" +
            ", moa='" + getMoa() + "'" +
            ", moaOnly='" + getMoaOnly() + "'" +
            ", managementStatePayment='" + getManagementStatePayment() + "'" +
            ", pkRoutingCode=" + getPkRoutingCode() +
            ", fkAddressLineSiren=" + getFkAddressLineSiren() +
            ", fkAddressLineSiret=" + getFkAddressLineSiret() +
            "}";
    }
}
