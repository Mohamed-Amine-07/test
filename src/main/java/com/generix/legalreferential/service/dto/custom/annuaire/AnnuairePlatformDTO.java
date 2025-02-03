package com.generix.legalreferential.service.dto.custom.annuaire;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.domain.enumeration.PlatformType;
import com.generix.legalreferential.domain.enumeration.Statut;

import java.io.Serializable;
@JsonInclude(JsonInclude.Include.NON_NULL)

public class AnnuairePlatformDTO implements Serializable {

    private static final long serialVersionUID = 4373242405863412390L;

    private String contactOuUrlPlateforme;
    private String matriculePlateforme;
    private String nomCommercialPlateforme;
    private String raisonSocialePlateforme;
    private Statut statutPlateforme;
    private PlatformType typePlateforme;

    public AnnuairePlatformDTO() {}

    public AnnuairePlatformDTO(
        String contactOuUrlPlateforme,
        String matriculePlateforme,
        String nomCommercialPlateforme,
        String raisonSocialePlateforme,
        Statut statutPlateforme,
        PlatformType typePlateforme
    ) {
        this.contactOuUrlPlateforme = contactOuUrlPlateforme;
        this.matriculePlateforme = matriculePlateforme;
        this.nomCommercialPlateforme = nomCommercialPlateforme;
        this.raisonSocialePlateforme = raisonSocialePlateforme;
        this.statutPlateforme = statutPlateforme;
        this.typePlateforme = typePlateforme;
    }

    public String getContactOuUrlPlateforme() {
        return this.contactOuUrlPlateforme;
    }

    public void setContactOuUrlPlateforme(String contactOuUrlPlateforme) {
        this.contactOuUrlPlateforme = contactOuUrlPlateforme;
    }

    public String getMatriculePlateforme() {
        return this.matriculePlateforme;
    }

    public void setMatriculePlateforme(String matriculePlateforme) {
        this.matriculePlateforme = matriculePlateforme;
    }

    public String getNomCommercialPlateforme() {
        return this.nomCommercialPlateforme;
    }

    public void setNomCommercialPlateforme(String nomCommercialPlateforme) {
        this.nomCommercialPlateforme = nomCommercialPlateforme;
    }

    public String getRaisonSocialePlateforme() {
        return this.raisonSocialePlateforme;
    }

    public void setRaisonSocialePlateforme(String raisonSocialePlateforme) {
        this.raisonSocialePlateforme = raisonSocialePlateforme;
    }

    public Statut getStatutPlateforme() {
        return this.statutPlateforme;
    }

    public void setStatutPlateforme(Statut statutPlateforme) {
        this.statutPlateforme = statutPlateforme;
    }

    public PlatformType getTypePlateforme() {
        return this.typePlateforme;
    }

    public void setTypePlateforme(PlatformType typePlateforme) {
        this.typePlateforme = typePlateforme;
    }
}
