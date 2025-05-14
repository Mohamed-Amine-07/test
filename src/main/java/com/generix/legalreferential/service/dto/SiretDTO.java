package com.generix.legalreferential.service.dto;

import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.domain.enumeration.Statut;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.Siret} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SiretDTO implements Serializable {

    private static final long serialVersionUID = 5426300521795993605L;
    private Long instanceID;

    @NotNull
    @Size(max = 14)
    private String siret;

    @NotNull
    private Statut status;

    @NotNull
    private EstablishmentType establishmentType;

    @NotNull
    @Size(max = 100)
    private String denomination;

    @NotNull
    @Size(max = 255)
    private String addressLine1;

    @NotNull
    @Size(max = 255)
    private String addressLine2;

    @NotNull
    @Size(max = 255)
    private String addressLine3;

    @NotNull
    @Size(max = 255)
    private String addressCity;

    @NotNull
    @Size(max = 255)
    private String addressCountrySubdivision;

    @NotNull
    @Size(max = 10)
    private String addressCountryCode;

    @NotNull
    @Size(max = 2)
    private String addressCountryLabel;

    private Boolean b2gMoa;

    private Boolean b2gMoaOnly;

    private Boolean b2gPaymentStatusManagement;

    private Boolean b2gLegalEngagementManagement;

    private Boolean b2gLegalOrServiceEngagementManagement;

    private Boolean b2gServiceCodeManagement;

    //@NotNull
    private Boolean diffusible;

    @NotNull
    @Size(min = 2, max = 5)
    private String addressPostalCode;

    private SirenDTO fkSiretSiren;

    public Long getInstanceID() {
        return this.instanceID;
    }

    public void setInstanceID(Long instanceID) {
        this.instanceID = instanceID;
    }

    public String getSiret() {
        return this.siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public Statut getStatus() {
        return this.status;
    }

    public void setStatus(Statut status) {
        this.status = status;
    }

    public EstablishmentType getEstablishmentType() {
        return this.establishmentType;
    }

    public void setEstablishmentType(EstablishmentType establishmentType) {
        this.establishmentType = establishmentType;
    }

    public String getDenomination() {
        return this.denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public String getAddressLine1() {
        return this.addressLine1;
    }

    public void setAddressLine1(String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public String getAddressLine2() {
        return this.addressLine2;
    }

    public void setAddressLine2(String addressLine2) {
        this.addressLine2 = addressLine2;
    }

    public String getAddressLine3() {
        return this.addressLine3;
    }

    public void setAddressLine3(String addressLine3) {
        this.addressLine3 = addressLine3;
    }

    public String getAddressCity() {
        return this.addressCity;
    }

    public void setAddressCity(String addressCity) {
        this.addressCity = addressCity;
    }

    public String getAddressCountrySubdivision() {
        return this.addressCountrySubdivision;
    }

    public void setAddressCountrySubdivision(String addressCountrySubdivision) {
        this.addressCountrySubdivision = addressCountrySubdivision;
    }

    public String getAddressCountryCode() {
        return this.addressCountryCode;
    }

    public void setAddressCountryCode(String addressCountryCode) {
        this.addressCountryCode = addressCountryCode;
    }

    public String getAddressCountryLabel() {
        return this.addressCountryLabel;
    }

    public void setAddressCountryLabel(String addressCountryLabel) {
        this.addressCountryLabel = addressCountryLabel;
    }

    public Boolean getb2gMoa() {
        return this.b2gMoa;
    }

    public void setb2gMoa(Boolean b2gMoa) {
        this.b2gMoa = b2gMoa;
    }

    public Boolean getb2gMoaOnly() {
        return this.b2gMoaOnly;
    }

    public void setb2gMoaOnly(Boolean b2gMoaOnly) {
        this.b2gMoaOnly = b2gMoaOnly;
    }

    public Boolean getb2gPaymentStatusManagement() {
        return this.b2gPaymentStatusManagement;
    }

    public void setb2gPaymentStatusManagement(Boolean b2gPaymentStatusManagement) {
        this.b2gPaymentStatusManagement = b2gPaymentStatusManagement;
    }

    public Boolean getb2gLegalEngagementManagement() {
        return this.b2gLegalEngagementManagement;
    }

    public void setb2gLegalEngagementManagement(Boolean b2gLegalEngagementManagement) {
        this.b2gLegalEngagementManagement = b2gLegalEngagementManagement;
    }

    public Boolean getb2gLegalOrServiceEngagementManagement() {
        return this.b2gLegalOrServiceEngagementManagement;
    }

    public void setb2gLegalOrServiceEngagementManagement(Boolean b2gLegalOrServiceEngagementManagement) {
        this.b2gLegalOrServiceEngagementManagement = b2gLegalOrServiceEngagementManagement;
    }

    public Boolean getb2gServiceCodeManagement() {
        return this.b2gServiceCodeManagement;
    }

    public void setb2gServiceCodeManagement(Boolean b2gServiceCodeManagement) {
        this.b2gServiceCodeManagement = b2gServiceCodeManagement;
    }

    public Boolean getDiffusible() {
        return this.diffusible;
    }

    public void setDiffusible(Boolean diffusible) {
        this.diffusible = diffusible;
    }

    public String getAddressPostalCode() {
        return this.addressPostalCode;
    }

    public void setAddressPostalCode(String addressPostalCode) {
        this.addressPostalCode = addressPostalCode;
    }

    public SirenDTO getFkSiretSiren() {
        return this.fkSiretSiren;
    }

    public void setFkSiretSiren(SirenDTO fkSiretSiren) {
        this.fkSiretSiren = fkSiretSiren;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SiretDTO)) {
            return false;
        }

        SiretDTO siretDTO = (SiretDTO) o;
        if (this.instanceID == null) {
            return false;
        }
        return Objects.equals(this.instanceID, siretDTO.instanceID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.instanceID);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SiretDTO{" +
            "id=" + getInstanceID() +
            ", siret='" + getSiret() + "'" +
            ", status='" + getStatus() + "'" +
            ", establishmentType='" + getEstablishmentType() + "'" +
            ", denomination='" + getDenomination() + "'" +
            ", addressLine1='" + getAddressLine1() + "'" +
            ", addressLine2='" + getAddressLine2() + "'" +
            ", addressLine3='" + getAddressLine3() + "'" +
            ", addressCity='" + getAddressCity() + "'" +
            ", addressCountrySubdivision='" + getAddressCountrySubdivision() + "'" +
            ", addressCountryCode='" + getAddressCountryCode() + "'" +
            ", addressCountryLabel='" + getAddressCountryLabel() + "'" +
            ", b2gMoa='" + getb2gMoa() + "'" +
            ", b2gMoaOnly='" + getb2gMoaOnly() + "'" +
            ", b2gPaymentStatusManagement='" + getb2gPaymentStatusManagement() + "'" +
            ", b2gLegalEngagementManagement='" + getb2gLegalEngagementManagement() + "'" +
            ", b2gLegalOrServiceEngagementManagement='" + getb2gLegalOrServiceEngagementManagement()
            + "'" +
            ", b2gServiceCodeManagement='" + getb2gServiceCodeManagement() + "'" +
            ", diffusible='" + getDiffusible() + "'" +
            ", addressPostalCode='" + getAddressPostalCode() + "'" +
            ", fkSiretSiren=" + getFkSiretSiren() +
            "}";
    }
}
