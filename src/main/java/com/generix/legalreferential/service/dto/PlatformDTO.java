package com.generix.legalreferential.service.dto;

import com.generix.legalreferential.domain.enumeration.PlatformType;
import com.generix.legalreferential.domain.enumeration.Statut;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.Platform} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PlatformDTO implements Serializable {

    private static final long serialVersionUID = -5284722942851843183L;
    private Long instanceID;

    @Size(max = 100)
    private String platformID;

    @NotNull
    private PlatformType platformType;

    @NotNull
    private Statut platformStatus;

    @NotNull
    @Size(max = 100)
    private String platformMatricule;

    @NotNull
    @Size(max = 100)
    private String platformSiren;

    @NotNull
    @Size(max = 100)
    private String platformCompanyName;

    @NotNull
    @Size(max = 100)
    private String platformCommercialName;

    @NotNull
    @Size(max = 255)
    private String platformContactOrUrl;

    @NotNull
    private LocalDate registrationBeginDate;

    @NotNull
    private LocalDate registrationEndDate;

    public Long getInstanceID() {
        return this.instanceID;
    }

    public void setInstanceID(Long instanceID) {
        this.instanceID = instanceID;
    }

    public String getPlatformID() {
        return this.platformID;
    }

    public void setPlatformID(String platformID) {
        this.platformID = platformID;
    }

    public PlatformType getPlatformType() {
        return this.platformType;
    }

    public void setPlatformType(PlatformType platformType) {
        this.platformType = platformType;
    }

    public Statut getPlatformStatus() {
        return this.platformStatus;
    }

    public void setPlatformStatus(Statut platformStatus) {
        this.platformStatus = platformStatus;
    }

    public String getPlatformSiren() {
        return this.platformSiren;
    }

    public void setPlatformSiren(String platformSiren) {
        this.platformSiren = platformSiren;
    }

    public String getPlatformCompanyName() {
        return this.platformCompanyName;
    }

    public void setPlatformCompanyName(String platformCompanyName) {
        this.platformCompanyName = platformCompanyName;
    }

    public String getPlatformCommercialName() {
        return this.platformCommercialName;
    }

    public void setPlatformCommercialName(String platformCommercialName) {
        this.platformCommercialName = platformCommercialName;
    }

    public String getPlatformContactOrUrl() {
        return this.platformContactOrUrl;
    }

    public void setPlatformContactOrUrl(String platformContactOrUrl) {
        this.platformContactOrUrl = platformContactOrUrl;
    }

    public LocalDate getRegistrationBeginDate() {
        return this.registrationBeginDate;
    }

    public void setRegistrationBeginDate(LocalDate registrationBeginDate) {
        this.registrationBeginDate = registrationBeginDate;
    }

    public LocalDate getRegistrationEndDate() {
        return this.registrationEndDate;
    }

    public void setRegistrationEndDate(LocalDate registrationEndDate) {
        this.registrationEndDate = registrationEndDate;
    }

    public String getPlatformMatricule() {
        return platformMatricule;
    }

    public void setPlatformMatricule(String platformMatricule) {
        this.platformMatricule = platformMatricule;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PlatformDTO)) {
            return false;
        }

        PlatformDTO platformDTO = (PlatformDTO) o;
        if (this.instanceID == null) {
            return false;
        }
        return Objects.equals(this.instanceID, platformDTO.instanceID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.instanceID);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PlatformDTO{" +
            "id=" + getInstanceID() +
            ", platformID='" + getPlatformID() + "'" +
            ", platformType='" + getPlatformType() + "'" +
            ", platformStatus='" + getPlatformStatus() + "'" +
            ", platformSiren='" + getPlatformSiren() + "'" +
            ", platformCompanyName='" + getPlatformCompanyName() + "'" +
            ", platformCommercialName='" + getPlatformCommercialName() + "'" +
            ", platformContactOrUrl='" + getPlatformContactOrUrl() + "'" +
            ", registrationBeginDate='" + getRegistrationBeginDate() + "'" +
            ", registrationEndDate='" + getRegistrationEndDate() + "'" +
            "}";
    }
}
