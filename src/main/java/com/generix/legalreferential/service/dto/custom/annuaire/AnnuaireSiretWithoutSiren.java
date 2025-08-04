package com.generix.legalreferential.service.dto.custom.annuaire;

import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.StatutDiffusion;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

public class AnnuaireSiretWithoutSiren implements Serializable {

    private static final long serialVersionUID = 4406980138269842632L;

    @NotNull
    @Size(max = 14)
    private String siret;

    @NotNull
    @Size(max = 9)
    private String siren;

    @NotNull
    @Size(max = 100)
    private String denomination;

    @NotNull
    @Enumerated(EnumType.STRING)
    private EstablishmentType establishmentType;

    @NotNull
    @Size(max = 1)
    private StatutDiffusion diffusible;

    @NotNull
    @Enumerated(EnumType.STRING)
    private Statut etatAdministratif;

    private AnnuaireAdresseDTO adresse;

    private AnnuaireDonneesB2gDTO donneesB2gComplementaires;

    public AnnuaireSiretWithoutSiren(
        String siret,
        String siren,
        String denomination,
        EstablishmentType establishmentType,
        StatutDiffusion diffusible,
        Statut etatAdministratif,
        AnnuaireAdresseDTO adresse,
        AnnuaireDonneesB2gDTO donneesB2gComplementaires
    ) {
        this.siret = siret;
        this.siren = siren;
        this.denomination = denomination;
        this.establishmentType = establishmentType;
        this.diffusible = diffusible;
        this.etatAdministratif = etatAdministratif;
        this.adresse = adresse;
        this.donneesB2gComplementaires = donneesB2gComplementaires;
    }

    public AnnuaireSiretWithoutSiren() {}

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public String getSiren() {
        return siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public String getDenomination() {
        return denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public EstablishmentType getEstablishmentType() {
        return establishmentType;
    }

    public void setEstablishmentType(EstablishmentType establishmentType) {
        this.establishmentType = establishmentType;
    }

    public StatutDiffusion getDiffusible() {
        return diffusible;
    }

    public void setDiffusible(StatutDiffusion diffusible) {
        this.diffusible = diffusible;
    }

    public Statut getEtatAdministratif() {
        return etatAdministratif;
    }

    public void setEtatAdministratif(Statut etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
    }

    public AnnuaireAdresseDTO getAdresse() {
        return adresse;
    }

    public void setAdresse(AnnuaireAdresseDTO adresse) {
        this.adresse = adresse;
    }

    public AnnuaireDonneesB2gDTO getDonneesB2gComplementaires() {
        return donneesB2gComplementaires;
    }

    public void setDonneesB2gComplementaires(AnnuaireDonneesB2gDTO donneesB2gComplementaires) {
        this.donneesB2gComplementaires = donneesB2gComplementaires;
    }
}
