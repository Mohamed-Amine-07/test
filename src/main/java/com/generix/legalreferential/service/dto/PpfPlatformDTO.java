package com.generix.legalreferential.service.dto;

import com.generix.legalreferential.domain.enumeration.PlatformType;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.Platform} entity.
 */
public class PpfPlatformDTO {

    private Long instanceID;
    private String platformID;
    private PlatformType platformType;
    private String platformStatus;
    private String platformMatricule;
    private String platformSiren;
    private String platformCompanyName;
    private String platformCommercialName;
    private String platformContactOrUrl;
    private LocalDate registrationBeginDate;
    private LocalDate registrationEndDate;

    public Long getInstanceID() {
        return instanceID;
    }

    public void setInstanceID(Long instanceID) {
        this.instanceID = instanceID;
    }

    public String getPlatformID() {
        return platformID;
    }

    public void setPlatformID(String platformID) {
        this.platformID = platformID;
    }

    public PlatformType getPlatformType() {
        return platformType;
    }

    public void setPlatformType(PlatformType platformType) {
        this.platformType = platformType;
    }

    public String getPlatformStatus() {
        return platformStatus;
    }

    public void setPlatformStatus(String platformStatus) {
        this.platformStatus = platformStatus;
    }

    public String getPlatformMatricule() {
        return platformMatricule;
    }

    public void setPlatformMatricule(String platformMatricule) {
        this.platformMatricule = platformMatricule;
    }

    public String getPlatformSiren() {
        return platformSiren;
    }

    public void setPlatformSiren(String platformSiren) {
        this.platformSiren = platformSiren;
    }

    public String getPlatformCompanyName() {
        return platformCompanyName;
    }

    public void setPlatformCompanyName(String platformCompanyName) {
        this.platformCompanyName = platformCompanyName;
    }

    public String getPlatformCommercialName() {
        return platformCommercialName;
    }

    public void setPlatformCommercialName(String platformCommercialName) {
        this.platformCommercialName = platformCommercialName;
    }

    public String getPlatformContactOrUrl() {
        return platformContactOrUrl;
    }

    public void setPlatformContactOrUrl(String platformContactOrUrl) {
        this.platformContactOrUrl = platformContactOrUrl;
    }

    public LocalDate getRegistrationBeginDate() {
        return registrationBeginDate;
    }

    public void setRegistrationBeginDate(LocalDate registrationBeginDate) {
        this.registrationBeginDate = registrationBeginDate;
    }

    public LocalDate getRegistrationEndDate() {
        return registrationEndDate;
    }

    public void setRegistrationEndDate(LocalDate registrationEndDate) {
        this.registrationEndDate = registrationEndDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PpfPlatformDTO that = (PpfPlatformDTO) o;
        return (
            instanceID == that.instanceID &&
            Objects.equals(platformID, that.platformID) &&
            Objects.equals(platformType, that.platformType) &&
            Objects.equals(platformStatus, that.platformStatus) &&
            Objects.equals(platformMatricule, that.platformMatricule) &&
            Objects.equals(platformSiren, that.platformSiren) &&
            Objects.equals(platformCompanyName, that.platformCompanyName) &&
            Objects.equals(platformCommercialName, that.platformCommercialName) &&
            Objects.equals(platformContactOrUrl, that.platformContactOrUrl) &&
            Objects.equals(registrationBeginDate, that.registrationBeginDate) &&
            Objects.equals(registrationEndDate, that.registrationEndDate)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            instanceID,
            platformID,
            platformType,
            platformStatus,
            platformMatricule,
            platformSiren,
            platformCompanyName,
            platformCommercialName,
            platformContactOrUrl,
            registrationBeginDate,
            registrationEndDate
        );
    }

    @Override
    public String toString() {
        return (
            "PpfPlatformDTO{" +
            "instanceID=" +
            instanceID +
            ", platformID='" +
            platformID +
            '\'' +
            ", platformType='" +
            platformType +
            '\'' +
            ", platformStatus='" +
            platformStatus +
            '\'' +
            ", platformMatricule='" +
            platformMatricule +
            '\'' +
            ", platformSiren='" +
            platformSiren +
            '\'' +
            ", platformCompanyName='" +
            platformCompanyName +
            '\'' +
            ", platformCommercialName='" +
            platformCommercialName +
            '\'' +
            ", platformContactOrUrl='" +
            platformContactOrUrl +
            '\'' +
            ", registrationBeginDate=" +
            registrationBeginDate +
            ", registrationEndDate=" +
            registrationEndDate +
            '}'
        );
    }
}
