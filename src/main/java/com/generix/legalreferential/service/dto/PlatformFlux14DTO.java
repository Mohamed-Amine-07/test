package com.generix.legalreferential.service.dto;

import com.generix.legalreferential.domain.enumeration.Motif;
import com.generix.legalreferential.domain.enumeration.PlatformType;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.Platform} entity.
 */
public class PlatformFlux14DTO {

    private Long idInstance;
    private Motif motif;
    private String statut;
    private String typePlateforme;
    private String matriculePlateforme;
    private String sirenPlateforme;
    private String raisonSociale;
    private String appellationCommerciale;
    private String contactPlateforme;
    private LocalDate dateDebutImmatriculation;
    private LocalDate dateFinImmatriculation;

    public Long getIdInstance() {
        return idInstance;
    }

    public void setIdInstance(Long idInstance) {
        this.idInstance = idInstance;
    }

    public Motif getMotif() {
        return motif;
    }

    public void setMotif(Motif motif) {
        this.motif = motif;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getTypePlateforme() {
        return typePlateforme;
    }

    public void setTypePlateforme(String typePlateforme) {
        this.typePlateforme = typePlateforme;
    }

    public String getMatriculePlateforme() {
        return matriculePlateforme;
    }

    public void setMatriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
    }

    public String getSirenPlateforme() {
        return sirenPlateforme;
    }

    public void setSirenPlateforme(String sirenPlateforme) {
        this.sirenPlateforme = sirenPlateforme;
    }

    public String getRaisonSociale() {
        return raisonSociale;
    }

    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public String getAppellationCommerciale() {
        return appellationCommerciale;
    }

    public void setAppellationCommerciale(String appellationCommerciale) {
        this.appellationCommerciale = appellationCommerciale;
    }

    public String getContactPlateforme() {
        return contactPlateforme;
    }

    public void setContactPlateforme(String contactPlateforme) {
        this.contactPlateforme = contactPlateforme;
    }

    public LocalDate getDateDebutImmatriculation() {
        return dateDebutImmatriculation;
    }

    public void setDateDebutImmatriculation(LocalDate dateDebutImmatriculation) {
        this.dateDebutImmatriculation = dateDebutImmatriculation;
    }

    public LocalDate getDateFinImmatriculation() {
        return dateFinImmatriculation;
    }

    public void setDateFinImmatriculation(LocalDate dateFinImmatriculation) {
        this.dateFinImmatriculation = dateFinImmatriculation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PlatformFlux14DTO that = (PlatformFlux14DTO) o;
        return (
            Objects.equals(idInstance, that.idInstance) &&
            Objects.equals(motif, that.motif) &&
            Objects.equals(statut, that.statut) &&
            Objects.equals(typePlateforme, that.typePlateforme) &&
            Objects.equals(matriculePlateforme, that.matriculePlateforme) &&
            Objects.equals(sirenPlateforme, that.sirenPlateforme) &&
            Objects.equals(raisonSociale, that.raisonSociale) &&
            Objects.equals(appellationCommerciale, that.appellationCommerciale) &&
            Objects.equals(contactPlateforme, that.contactPlateforme) &&
            Objects.equals(dateDebutImmatriculation, that.dateDebutImmatriculation) &&
            Objects.equals(dateFinImmatriculation, that.dateFinImmatriculation)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            idInstance,
            motif,
            statut,
            typePlateforme,
            matriculePlateforme,
            sirenPlateforme,
            raisonSociale,
            appellationCommerciale,
            contactPlateforme,
            dateDebutImmatriculation,
            dateFinImmatriculation
        );
    }

    @Override
    public String toString() {
        return (
            "PlatformFlux14DTO{" +
            "idInstance=" +
            idInstance +
            ", motif='" +
            motif +
            '\'' +
            ", statut='" +
            statut +
            '\'' +
            ", typePlateforme='" +
            typePlateforme +
            '\'' +
            ", matriculePlateforme='" +
            matriculePlateforme +
            '\'' +
            ", sirenPlateforme='" +
            sirenPlateforme +
            '\'' +
            ", raisonSociale='" +
            raisonSociale +
            '\'' +
            ", appellationCommerciale='" +
            appellationCommerciale +
            '\'' +
            ", contactPlateforme='" +
            contactPlateforme +
            '\'' +
            ", dateDebutImmatriculation=" +
            dateDebutImmatriculation +
            ", dateFinImmatriculation=" +
            dateFinImmatriculation +
            '}'
        );
    }
}
