package com.generix.legalreferential.service.dto;

import com.generix.legalreferential.domain.enumeration.Statut;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.RoutingCode} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RoutingCodeDTO implements Serializable {

    private static final long serialVersionUID = 5736004498802934545L;
    private Long instanceID;

    @NotNull
    @Size(max = 100)
    private String routingCodeID;

    @NotNull
    private Statut status;

    @NotNull
    @Size(max = 100)
    private String routingCodeLabel;

    @NotNull
    @Size(max = 100)
    private String routingCodeType;

    @NotNull
    @Size(max = 100)
    private String administrativeStatus;

    @NotNull
    private Boolean legalEngagementManagement = false;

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
    @Size(max = 10)
    private String addressPostalCode;

    @NotNull
    @Size(max = 255)
    private String addressCity;

    @NotNull
    @Size(max = 255)
    private String addressCountrySubdivision;

    @NotNull
    @Size(max = 10)
    private String addressCountryCode;

    //@NotNull
    //@Size(max = 2)
    private String addressCountryLabel;

    private SiretDTO fkRoutingCodeSiret;

    public Long getInstanceID() {
        return this.instanceID;
    }

    public void setInstanceID(Long instanceID) {
        this.instanceID = instanceID;
    }

    public String getRoutingCodeID() {
        return this.routingCodeID;
    }

    public void setRoutingCodeID(String routingCodeID) {
        this.routingCodeID = routingCodeID;
    }

    public Statut getStatus() {
        return this.status;
    }

    public void setStatus(Statut status) {
        this.status = status;
    }

    public String getRoutingCodeLabel() {
        return this.routingCodeLabel;
    }

    public void setRoutingCodeLabel(String routingCodeLabel) {
        this.routingCodeLabel = routingCodeLabel;
    }

    public String getRoutingCodeType() {
        return this.routingCodeType;
    }

    public void setRoutingCodeType(String routingCodeType) {
        this.routingCodeType = routingCodeType;
    }

    public String getAdministrativeStatus() {
        return this.administrativeStatus;
    }

    public void setAdministrativeStatus(String administrativeStatus) {
        this.administrativeStatus = administrativeStatus;
    }

    public Boolean getLegalEngagementManagement() {
        return this.legalEngagementManagement;
    }

    public void setLegalEngagementManagement(Boolean legalEngagementManagement) {
        this.legalEngagementManagement = legalEngagementManagement;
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

    public String getAddressPostalCode() {
        return this.addressPostalCode;
    }

    public void setAddressPostalCode(String addressPostalCode) {
        this.addressPostalCode = addressPostalCode;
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

    public SiretDTO getFkRoutingCodeSiret() {
        return this.fkRoutingCodeSiret;
    }

    public void setFkRoutingCodeSiret(SiretDTO fkRoutingCodeSiret) {
        this.fkRoutingCodeSiret = fkRoutingCodeSiret;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RoutingCodeDTO)) {
            return false;
        }

        RoutingCodeDTO routingCodeDTO = (RoutingCodeDTO) o;
        if (this.instanceID == null) {
            return false;
        }
        return Objects.equals(this.instanceID, routingCodeDTO.instanceID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.instanceID);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RoutingCodeDTO{" +
            "id=" + getInstanceID() +
            ", routingCodeID='" + getRoutingCodeID() + "'" +
            ", status='" + getStatus() + "'" +
            ", routingCodeLabel='" + getRoutingCodeLabel() + "'" +
            ", routingCodeType='" + getRoutingCodeType() + "'" +
            ", administrativeStatus='" + getAdministrativeStatus() + "'" +
            ", legalEngagementManagement='" + getLegalEngagementManagement() + "'" +
            ", addressLine1='" + getAddressLine1() + "'" +
            ", addressLine2='" + getAddressLine2() + "'" +
            ", addressLine3='" + getAddressLine3() + "'" +
            ", addressPostalCode='" + getAddressPostalCode() + "'" +
            ", addressCity='" + getAddressCity() + "'" +
            ", addressCountrySubdivision='" + getAddressCountrySubdivision() + "'" +
            ", addressCountryCode='" + getAddressCountryCode() + "'" +
            ", addressCountryLabel='" + getAddressCountryLabel() + "'" +
            ", fkRoutingCodeSiret=" + getFkRoutingCodeSiret() +
            "}";
    }
}
