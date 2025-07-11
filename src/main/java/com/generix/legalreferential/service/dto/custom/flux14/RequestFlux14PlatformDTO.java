package com.generix.legalreferential.service.dto.custom.flux14;

import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.domain.enumeration.Motif;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.service.dto.validation.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.Objects;

/**
 * A DTO for the {@link com.generix.legalreferential.domain.Platform} entity.
 */
public class RequestFlux14PlatformDTO {

    @NotNull
    private Long idInstance;

    @NotNull
    private Motif motif;

    @NotNull
    private Statut statut;

    @NotNull
    private String typePlateforme;

    @NotNull
    @Pattern(regexp = "\\d{4}", message = "matriculePlateforme doit être composé exactement de 4 chiffres")
    private String matriculePlateforme;

    @Pattern(regexp = Patterns.SIREN, message = "siren doit contenir exactement 9 chiffres")
    private String sirenPlateforme;

    @NotNull
    @Size(min = 1, max = 100)
    private String raisonSociale;

    @NotNull
    @Size(min = 1, max = 100)
    private String appellationCommerciale;

    @NotNull
    @Size(min = 1, max = 100)
    private String contactPlateforme;

    @DateFormatConstraintFlux14
    private String dateDebutImmatriculation;

    @DateFormatConstraintFlux14
    private String dateFinImmatriculation;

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

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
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

    public String getDateDebutImmatriculation() {
        return dateDebutImmatriculation;
    }

    public void setDateDebutImmatriculation(String dateDebutImmatriculation) {
        this.dateDebutImmatriculation = dateDebutImmatriculation;
    }

    public String getDateFinImmatriculation() {
        return dateFinImmatriculation;
    }

    public void setDateFinImmatriculation(String dateFinImmatriculation) {
        this.dateFinImmatriculation = dateFinImmatriculation;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RequestFlux14PlatformDTO that = (RequestFlux14PlatformDTO) o;
        return Objects.equals(idInstance, that.idInstance);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idInstance);
    }

    @Override
    public String toString() {
        return (
            "RequestFlux14PlatformDTO{" +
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
