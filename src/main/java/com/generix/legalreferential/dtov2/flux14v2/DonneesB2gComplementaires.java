package com.generix.legalreferential.dtov2.flux14v2;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

/**
 * DonneesB2gComplementaires
 */
@Schema(description = "Données B2G complémentaires")
public class DonneesB2gComplementaires {
    
    @NotNull
    @Schema(description = "Gestion engagement juridique", required = true)
    private Boolean gestionEngagementJuridique;
    
    @NotNull
    @Schema(description = "Gestion code service", required = true)
    private Boolean gestionCodeService;
    
    @NotNull
    @Schema(description = "Gestion engagement juridique ou service", required = true)
    private Boolean gestionEngagementJuridiqueOuService;
    
    @NotNull
    @Schema(description = "MOA", required = true)
    private Boolean moa;
    
    @NotNull
    @Schema(description = "MOA uniquement", required = true)
    private Boolean moaUniquement;
    
    @NotNull
    @Schema(description = "Gestion statut mise en paiement", required = true)
    private Boolean gestionStatutMiseEnPaiement;
    
    public DonneesB2gComplementaires() {}
    
    public Boolean getGestionEngagementJuridique() {
        return gestionEngagementJuridique;
    }
    
    public void setGestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }
    
    public Boolean getGestionCodeService() {
        return gestionCodeService;
    }
    
    public void setGestionCodeService(Boolean gestionCodeService) {
        this.gestionCodeService = gestionCodeService;
    }
    
    public Boolean getGestionEngagementJuridiqueOuService() {
        return gestionEngagementJuridiqueOuService;
    }
    
    public void setGestionEngagementJuridiqueOuService(Boolean gestionEngagementJuridiqueOuService) {
        this.gestionEngagementJuridiqueOuService = gestionEngagementJuridiqueOuService;
    }
    
    public Boolean getMoa() {
        return moa;
    }
    
    public void setMoa(Boolean moa) {
        this.moa = moa;
    }
    
    public Boolean getMoaUniquement() {
        return moaUniquement;
    }
    
    public void setMoaUniquement(Boolean moaUniquement) {
        this.moaUniquement = moaUniquement;
    }
    
    public Boolean getGestionStatutMiseEnPaiement() {
        return gestionStatutMiseEnPaiement;
    }
    
    public void setGestionStatutMiseEnPaiement(Boolean gestionStatutMiseEnPaiement) {
        this.gestionStatutMiseEnPaiement = gestionStatutMiseEnPaiement;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DonneesB2gComplementaires that = (DonneesB2gComplementaires) o;
        return gestionEngagementJuridique != null ? gestionEngagementJuridique.equals(that.gestionEngagementJuridique) : that.gestionEngagementJuridique == null;
    }
    
    @Override
    public int hashCode() {
        return gestionEngagementJuridique != null ? gestionEngagementJuridique.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "DonneesB2gComplementaires{" +
                "gestionEngagementJuridique=" + gestionEngagementJuridique +
                ", gestionCodeService=" + gestionCodeService +
                ", gestionEngagementJuridiqueOuService=" + gestionEngagementJuridiqueOuService +
                ", moa=" + moa +
                ", moaUniquement=" + moaUniquement +
                ", gestionStatutMiseEnPaiement=" + gestionStatutMiseEnPaiement +
                '}';
    }
}
