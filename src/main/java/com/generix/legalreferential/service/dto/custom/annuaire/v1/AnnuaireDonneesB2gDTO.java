package com.generix.legalreferential.service.dto.custom.annuaire.v1;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.io.Serializable;

@JsonInclude(Include.NON_NULL)
public class AnnuaireDonneesB2gDTO implements Serializable {

    private static final long serialVersionUID = -8599253612133477129L;

    private Boolean moa;
    private Boolean moaUniquement;
    private Boolean gestionStatutMiseEnPaiement;
    private Boolean gestionEngagementJuridique;
    private Boolean gestionEngagementJuridiqueOuService;
    private Boolean gestionCodeService;

    public AnnuaireDonneesB2gDTO() {}

    public Boolean getMoa() {
        return this.moa;
    }

    public void setMoa(Boolean moa) {
        this.moa = moa;
    }

    public Boolean getMoaUniquement() {
        return this.moaUniquement;
    }

    public void setMoaUniquement(Boolean moaUniquement) {
        this.moaUniquement = moaUniquement;
    }

    public Boolean getGestionStatutMiseEnPaiement() {
        return this.gestionStatutMiseEnPaiement;
    }

    public void setGestionStatutMiseEnPaiement(Boolean gestionStatutMiseEnPaiement) {
        this.gestionStatutMiseEnPaiement = gestionStatutMiseEnPaiement;
    }

    public Boolean getGestionEngagementJuridique() {
        return this.gestionEngagementJuridique;
    }

    public void setGestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }

    public Boolean getGestionEngagementJuridiqueOuService() {
        return this.gestionEngagementJuridiqueOuService;
    }

    public void setGestionEngagementJuridiqueOuService(Boolean gestionEngagementJuridiqueOuService) {
        this.gestionEngagementJuridiqueOuService = gestionEngagementJuridiqueOuService;
    }

    public Boolean getGestionCodeService() {
        return this.gestionCodeService;
    }

    public void setGestionCodeService(Boolean gestionCodeService) {
        this.gestionCodeService = gestionCodeService;
    }
}
