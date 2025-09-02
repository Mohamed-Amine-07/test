package com.generix.legalreferential.dtov2.flux14v2;

import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

/**
 * RoutingCodePutRequest
 */
@Schema(name = "RoutingCodePutRequest", description = "Requête de mise à jour d'un code de routage")
public class RoutingCodePutRequest {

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
    @Schema(implementation = Siret.class, required = true)
    private Siret siret;

    @NotNull
    @Valid
    @Schema(implementation = IdentifiantRoutage.class, required = true)
    private IdentifiantRoutage identifiantRoutage;

    @NotNull
    @Valid
    @Schema(implementation = LibelleCodeRoutage.class, required = true)
    private LibelleCodeRoutage libelleCodeRoutage;

    @Valid
    @Schema(implementation = Adresse.class)
    private Adresse adresse;

    @Schema(description = "Gestion engagement juridique")
    private Boolean gestionEngagementJuridique;

    public RoutingCodePutRequest() {}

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

    public Siret getSiret() {
        return siret;
    }

    public void setSiret(Siret siret) {
        this.siret = siret;
    }

    public IdentifiantRoutage getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(IdentifiantRoutage identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public LibelleCodeRoutage getLibelleCodeRoutage() {
        return libelleCodeRoutage;
    }

    public void setLibelleCodeRoutage(LibelleCodeRoutage libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
    }

    public Adresse getAdresse() {
        return adresse;
    }

    public void setAdresse(Adresse adresse) {
        this.adresse = adresse;
    }

    public Boolean getGestionEngagementJuridique() {
        return gestionEngagementJuridique;
    }

    public void setGestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RoutingCodePutRequest that = (RoutingCodePutRequest) o;
        return idInstance != null ? idInstance.equals(that.idInstance) : that.idInstance == null;
    }

    @Override
    public int hashCode() {
        return idInstance != null ? idInstance.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "RoutingCodePutRequest{" +
                "idInstance=" + idInstance +
                ", motif=" + motif +
                ", statut=" + statut +
                ", siret=" + siret +
                ", identifiantRoutage=" + identifiantRoutage +
                ", libelleCodeRoutage=" + libelleCodeRoutage +
                ", adresse=" + adresse +
                ", gestionEngagementJuridique=" + gestionEngagementJuridique +
                '}';
    }
}
