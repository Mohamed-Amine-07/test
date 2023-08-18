package com.generix.legalreferential.service.dto.custom;

import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.TypeEntiteDestinataire;
import java.io.Serializable;
import java.util.Objects;

public class CustomAddressLineDTO implements Serializable {

    private static final long serialVersionUID = -8235588346505052302L;

    private Long id;
    private SirenInformation siren;
    private SiretInformation siret;
    private RoutingCodeInformation routingCode;
    private String addressLineCode;
    private TypeEntiteDestinataire entityType;
    private Statut invoicingLineStatus;
    private Boolean managementLegalEngagement;

    private Boolean managementService;

    private Boolean managementServiceOrLegal;

    private Boolean moa;

    private Boolean moaOnly;

    private Boolean managementStatePayment;

    public CustomAddressLineDTO() {
        //
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public SirenInformation getSiren() {
        return siren;
    }

    public void setSiren(SirenInformation siren) {
        this.siren = siren;
    }

    public SiretInformation getSiret() {
        return siret;
    }

    public void setSiret(SiretInformation siret) {
        this.siret = siret;
    }

    public RoutingCodeInformation getRoutingCode() {
        return routingCode;
    }

    public void setRoutingCode(RoutingCodeInformation routingCode) {
        this.routingCode = routingCode;
    }

    public String getAddressLineCode() {
        return addressLineCode;
    }

    public void setAddressLineCode(String addressLineCode) {
        this.addressLineCode = addressLineCode;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CustomAddressLineDTO that = (CustomAddressLineDTO) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return (
            "CustomAddressLineDTO{" +
            "id=" +
            id +
            ", siren=" +
            siren +
            ", siret=" +
            siret +
            ", routingCode=" +
            routingCode +
            ", addressLineCode='" +
            addressLineCode +
            '\'' +
            ", entityType=" +
            entityType +
            ", invoicingLineStatus=" +
            invoicingLineStatus +
            ", managementLegalEngagement=" +
            managementLegalEngagement +
            ", managementService=" +
            managementService +
            ", managementServiceOrLegal=" +
            managementServiceOrLegal +
            ", moa=" +
            moa +
            ", moaOnly=" +
            moaOnly +
            ", managementStatePayment=" +
            managementStatePayment +
            '}'
        );
    }
}
