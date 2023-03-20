package com.generix.service.dto.custom;

import java.io.Serializable;

public class DonneesGestionOptionnellesB2G implements Serializable {

    private static final long serialVersionUID = 4L;

    private boolean gestionEngagementJuridique;

    private boolean gestionService;

    private boolean gestionEngagementJuridiqueOuService;

    private boolean moa;

    private boolean moaUniquement;

    private boolean gestionStatutMiseEnPaiement;

    public DonneesGestionOptionnellesB2G() {}

    public boolean isGestionEngagementJuridique() {
        return gestionEngagementJuridique;
    }

    public void setGestionEngagementJuridique(boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }

    public boolean isGestionService() {
        return gestionService;
    }

    public void setGestionService(boolean gestionService) {
        this.gestionService = gestionService;
    }

    public boolean isGestionEngagementJuridiqueOuService() {
        return gestionEngagementJuridiqueOuService;
    }

    public void setGestionEngagementJuridiqueOuService(boolean gestionEngagementJuridiqueOuService) {
        this.gestionEngagementJuridiqueOuService = gestionEngagementJuridiqueOuService;
    }

    public boolean isMoa() {
        return moa;
    }

    public void setMoa(boolean moa) {
        this.moa = moa;
    }

    public boolean isMoaUniquement() {
        return moaUniquement;
    }

    public void setMoaUniquement(boolean moaUniquement) {
        this.moaUniquement = moaUniquement;
    }

    public boolean isGestionStatutMiseEnPaiement() {
        return gestionStatutMiseEnPaiement;
    }

    public void setGestionStatutMiseEnPaiement(boolean gestionStatutMiseEnPaiement) {
        this.gestionStatutMiseEnPaiement = gestionStatutMiseEnPaiement;
    }

    public DonneesGestionOptionnellesB2G(
        boolean gestionEngagementJuridique,
        boolean gestionService,
        boolean gestionEngagementJuridiqueOuService,
        boolean moa,
        boolean moaUniquement,
        boolean gestionStatutMiseEnPaiement
    ) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
        this.gestionService = gestionService;
        this.gestionEngagementJuridiqueOuService = gestionEngagementJuridiqueOuService;
        this.moa = moa;
        this.moaUniquement = moaUniquement;
        this.gestionStatutMiseEnPaiement = gestionStatutMiseEnPaiement;
    }
}
