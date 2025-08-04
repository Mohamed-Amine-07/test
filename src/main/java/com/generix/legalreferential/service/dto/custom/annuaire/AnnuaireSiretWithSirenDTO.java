package com.generix.legalreferential.service.dto.custom.annuaire;

import com.generix.legalreferential.domain.enumeration.EstablishmentType;
import com.generix.legalreferential.domain.enumeration.Statut;
import com.generix.legalreferential.domain.enumeration.StatutDiffusion;
import com.generix.legalreferential.service.dto.custom.response.AnnuaireSiretResponse;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

public class AnnuaireSiretWithSirenDTO extends AnnuaireSiretResponse implements Serializable {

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

    private AnnuaireSirenWithOutSirenDTO uniteLegale;

    public AnnuaireSiretWithSirenDTO() {}

    public AnnuaireSiretWithSirenDTO(
        String siret,
        String siren,
        String denomination,
        EstablishmentType establishmentType,
        StatutDiffusion diffusible,
        Statut etatAdministratif,
        AnnuaireAdresseDTO adresse,
        AnnuaireDonneesB2gDTO donneesB2gComplementaires,
        AnnuaireSirenWithOutSirenDTO uniteLegale
    ) {
        this.siret = siret;
        this.siren = siren;
        this.denomination = denomination;
        this.establishmentType = establishmentType;
        this.diffusible = diffusible;
        this.etatAdministratif = etatAdministratif;
        this.adresse = adresse;
        this.donneesB2gComplementaires = donneesB2gComplementaires;
        this.uniteLegale = uniteLegale;
    }

    @Override
    public String getSiret() {
        return this.siret;
    }

    @Override
    public void setSiret(String siret) {
        this.siret = siret;
    }

    @Override
    public String getSiren() {
        return this.siren;
    }

    @Override
    public void setSiren(String siren) {
        this.siren = siren;
    }

    @Override
    public String getDenomination() {
        return this.denomination;
    }

    @Override
    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    @Override
    public EstablishmentType getTypeEtablissement() {
        return this.establishmentType;
    }

    @Override
    public void setTypeEtablissement(EstablishmentType typeEtablissement) {
        this.establishmentType = typeEtablissement;
    }

    @Override
    public StatutDiffusion getDiffusible() {
        return this.diffusible;
    }

    @Override
    public void setDiffusible(StatutDiffusion diffusible) {
        this.diffusible = diffusible;
    }

    @Override
    public Statut getEtatAdministratif() {
        return this.etatAdministratif;
    }

    @Override
    public void setEtatAdministratif(Statut etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
    }

    @Override
    public AnnuaireAdresseDTO getAdresse() {
        return this.adresse;
    }

    @Override
    public void setAdresse(AnnuaireAdresseDTO adresse) {
        this.adresse = adresse;
    }

    @Override
    public AnnuaireDonneesB2gDTO getDonneesB2gComplementaires() {
        return this.donneesB2gComplementaires;
    }

    @Override
    public void setDonneesB2gComplementaires(AnnuaireDonneesB2gDTO donneesB2gComplementaires) {
        this.donneesB2gComplementaires = donneesB2gComplementaires;
    }

    public AnnuaireSirenWithOutSirenDTO getUniteLegale() {
        return this.uniteLegale;
    }

    public void setUniteLegale(AnnuaireSirenWithOutSirenDTO uniteLegale) {
        this.uniteLegale = uniteLegale;
    }
}
