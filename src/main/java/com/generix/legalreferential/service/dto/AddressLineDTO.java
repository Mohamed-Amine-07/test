package com.generix.legalreferential.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.generix.legalreferential.domain.enumeration.Nature;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.AddressLine} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AddressLineDTO implements Serializable {

    private static final long serialVersionUID = -4837840473001919937L;
    private Long instanceID;

    @NotNull
    @Size(max = 125)
    private String addressLineID;


    @Size(max = 100)
    private String addressSuffix;

    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate effectBeginDate;

    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate effectEndDate;

    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate creationDate;

    @NotNull
    @Size(max = 50)
    private String creationBy;

    @NotNull
    private Instant lastModificationDate;

    @NotNull
    @Size(max = 50)
    private String modifiedBy;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate effectiveEndDate;
    @NotNull
    private Nature nature;

    private RoutingCodeDTO fkAddressLineRoutingCode;

    private SirenDTO fkAddressLineSiren;

    private SiretDTO fkAddressLineSiret;

    private PlatformDTO fkAddressLinePlatform;

    public Long getInstanceID() {
        return this.instanceID;
    }

    public void setInstanceID(Long instanceID) {
        this.instanceID = instanceID;
    }

    public String getAddressLineID() {
        return this.addressLineID;
    }

    public void setAddressLineID(String addressLineID) {
        this.addressLineID = addressLineID;
    }

    public String getAddressSuffix() {
        return this.addressSuffix;
    }

    public void setAddressSuffix(String addressSuffix) {
        this.addressSuffix = addressSuffix;
    }

    public LocalDate getEffectBeginDate() {
        return this.effectBeginDate;
    }

    public void setEffectBeginDate(LocalDate effectBeginDate) {
        this.effectBeginDate = effectBeginDate;
    }

    public LocalDate getEffectEndDate() {
        return this.effectEndDate;
    }

    public void setEffectEndDate(LocalDate effectEndDate) {
        this.effectEndDate = effectEndDate;
    }

    public LocalDate getCreationDate() {
        return this.creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public String getCreationBy() {
        return this.creationBy;
    }

    public void setCreationBy(String creationBy) {
        this.creationBy = creationBy;
    }

    public Instant getLastModificationDate() {
        return this.lastModificationDate;
    }

    public void setLastModificationDate(Instant lastModificationDate) {
        this.lastModificationDate = lastModificationDate;
    }

    public String getModifiedBy() {
        return this.modifiedBy;
    }

    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public RoutingCodeDTO getFkAddressLineRoutingCode() {
        return this.fkAddressLineRoutingCode;
    }

    public void setFkAddressLineRoutingCode(RoutingCodeDTO fkAddressLineRoutingCode) {
        this.fkAddressLineRoutingCode = fkAddressLineRoutingCode;
    }

    public SirenDTO getFkAddressLineSiren() {
        return this.fkAddressLineSiren;
    }

    public void setFkAddressLineSiren(SirenDTO fkAddressLineSiren) {
        this.fkAddressLineSiren = fkAddressLineSiren;
    }

    public SiretDTO getFkAddressLineSiret() {
        return this.fkAddressLineSiret;
    }

    public void setFkAddressLineSiret(SiretDTO fkAddressLineSiret) {
        this.fkAddressLineSiret = fkAddressLineSiret;
    }

    public PlatformDTO getFkAddressLinePlatform() {
        return this.fkAddressLinePlatform;
    }

    public void setFkAddressLinePlatform(PlatformDTO fkAddressLinePlatform) {
        this.fkAddressLinePlatform = fkAddressLinePlatform;
    }

    public LocalDate getEffectiveEndDate() {
        return effectiveEndDate;
    }

    public Nature getNature() {
        return nature;
    }

    public void setEffectiveEndDate(LocalDate effectiveEndDate) {
        this.effectiveEndDate = effectiveEndDate;
    }

    public void setNature(Nature nature) {
        this.nature = nature;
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
        if (this.instanceID == null) {
            return false;
        }
        return Objects.equals(this.instanceID, addressLineDTO.instanceID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.instanceID);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AddressLineDTO{" +
            "id=" + getInstanceID() +
            ", addressLineID='" + getAddressLineID() + "'" +
            ", addressSuffix='" + getAddressSuffix() + "'" +
            ", effectBeginDate='" + getEffectBeginDate() + "'" +
            ", effectEndDate='" + getEffectEndDate() + "'" +
            ", creationDate='" + getCreationDate() + "'" +
            ", creationBy='" + getCreationBy() + "'" +
            ", lastModificationDate='" + getLastModificationDate() + "'" +
            ", modifiedBy='" + getModifiedBy() + "'" +
            ", fkAddressLineRoutingCode=" + getFkAddressLineRoutingCode() +
            ", fkAddressLineSiren=" + getFkAddressLineSiren() +
            ", fkAddressLineSiret=" + getFkAddressLineSiret() +
            ", fkAddressLinePlatform=" + getFkAddressLinePlatform() +
            "}";
    }
}
