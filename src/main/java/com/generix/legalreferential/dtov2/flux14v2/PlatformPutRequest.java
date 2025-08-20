package com.generix.legalreferential.dtov2.flux14v2;

import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * PlatformPutRequest
 */
@Schema(name = "PlatformPutRequest", description = "Requête de mise à jour d'une plateforme")
public class PlatformPutRequest {

    @NotNull
    @Valid
    @Schema(implementation = IdInstance.class, required = true)
    private IdInstance idInstance;

    @NotNull
    @Valid
    @Schema(implementation = Motif.class, required = true)
    private Motif motif;

    @NotNull
    @Valid
    @Schema(implementation = Statut.class, required = true)
    private Statut statut;

    @NotNull
    @Valid
    @Schema(implementation = TypePlateforme.class, required = true)
    private TypePlateforme typePlateforme;

    @NotNull
    @Valid
    @Schema(implementation = MatriculePlateforme.class, required = true)
    private MatriculePlateforme matriculePlateforme;

    @Valid
    @Schema(implementation = Siren.class)
    private Siren sirenPlateforme;

    @NotNull
    @Valid
    @Schema(implementation = RaisonSocialePlateforme.class, required = true)
    private RaisonSocialePlateforme raisonSociale;

    @Size(max = 99)
    @Schema(description = "Appellation commerciale", maxLength = 99)
    private String appellationCommerciale;

    @Size(max = 100)
    @Schema(description = "Contact plateforme", maxLength = 100)
    private String contactPlateforme;

    @NotNull
    @Valid
    @Schema(implementation = FormatDate.class, required = true)
    private FormatDate dateDebutImmatriculation;

    @Valid
    @Schema(implementation = FormatDate.class)
    private FormatDate dateFinImmatriculation;

    public PlatformPutRequest() {}

    public IdInstance getIdInstance() {
        return idInstance;
    }

    public void setIdInstance(IdInstance idInstance) {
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

    public TypePlateforme getTypePlateforme() {
        return typePlateforme;
    }

    public void setTypePlateforme(TypePlateforme typePlateforme) {
        this.typePlateforme = typePlateforme;
    }

    public MatriculePlateforme getMatriculePlateforme() {
        return matriculePlateforme;
    }

    public void setMatriculePlateforme(MatriculePlateforme matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
    }

    public Siren getSirenPlateforme() {
        return sirenPlateforme;
    }

    public void setSirenPlateforme(Siren sirenPlateforme) {
        this.sirenPlateforme = sirenPlateforme;
    }

    public RaisonSocialePlateforme getRaisonSociale() {
        return raisonSociale;
    }

    public void setRaisonSociale(RaisonSocialePlateforme raisonSociale) {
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

    public FormatDate getDateDebutImmatriculation() {
        return dateDebutImmatriculation;
    }

    public void setDateDebutImmatriculation(FormatDate dateDebutImmatriculation) {
        this.dateDebutImmatriculation = dateDebutImmatriculation;
    }

    public FormatDate getDateFinImmatriculation() {
        return dateFinImmatriculation;
    }

    public void setDateFinImmatriculation(FormatDate dateFinImmatriculation) {
        this.dateFinImmatriculation = dateFinImmatriculation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PlatformPutRequest that = (PlatformPutRequest) o;
        return idInstance != null ? idInstance.equals(that.idInstance) : that.idInstance == null;
    }

    @Override
    public int hashCode() {
        return idInstance != null ? idInstance.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "PlatformPutRequest{" +
                "idInstance=" + idInstance +
                ", motif=" + motif +
                ", statut=" + statut +
                ", typePlateforme=" + typePlateforme +
                ", matriculePlateforme=" + matriculePlateforme +
                ", sirenPlateforme=" + sirenPlateforme +
                ", raisonSociale=" + raisonSociale +
                ", appellationCommerciale='" + appellationCommerciale + '\'' +
                ", contactPlateforme='" + contactPlateforme + '\'' +
                ", dateDebutImmatriculation=" + dateDebutImmatriculation +
                ", dateFinImmatriculation=" + dateFinImmatriculation +
                '}';
    }
}
