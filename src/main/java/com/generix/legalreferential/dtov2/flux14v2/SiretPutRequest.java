package com.generix.legalreferential.dtov2.flux14v2;

import com.generix.legalreferential.dtov2.enumeration.Motif;
import com.generix.legalreferential.dtov2.enumeration.Statut;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

/**
 * SiretPutRequest
 */
@Schema(name = "SiretPutRequest", description = "Requête de mise à jour d'un SIRET")
public class SiretPutRequest {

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
    @Schema(implementation = TypeEtablissement.class, required = true)
    private TypeEtablissement typeEtablissement;

    @NotNull
    @Valid
    @Schema(implementation = Denomination.class, required = true)
    private Denomination denomination;

    @Valid
    @Schema(implementation = Adresse.class)
    private Adresse adresse;

    @Valid
    @Schema(implementation = DonneesB2gComplementaires.class)
    private DonneesB2gComplementaires donneesB2gComplementaires;

    @NotNull
    @Valid
    @Schema(implementation = Diffusible.class, required = true)
    private Diffusible diffusible;

    public SiretPutRequest() {}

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

    public TypeEtablissement getTypeEtablissement() {
        return typeEtablissement;
    }

    public void setTypeEtablissement(TypeEtablissement typeEtablissement) {
        this.typeEtablissement = typeEtablissement;
    }

    public Denomination getDenomination() {
        return denomination;
    }

    public void setDenomination(Denomination denomination) {
        this.denomination = denomination;
    }

    public Adresse getAdresse() {
        return adresse;
    }

    public void setAdresse(Adresse adresse) {
        this.adresse = adresse;
    }

    public DonneesB2gComplementaires getDonneesB2gComplementaires() {
        return donneesB2gComplementaires;
    }

    public void setDonneesB2gComplementaires(DonneesB2gComplementaires donneesB2gComplementaires) {
        this.donneesB2gComplementaires = donneesB2gComplementaires;
    }

    public Diffusible getDiffusible() {
        return diffusible;
    }

    public void setDiffusible(Diffusible diffusible) {
        this.diffusible = diffusible;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SiretPutRequest that = (SiretPutRequest) o;
        return idInstance != null ? idInstance.equals(that.idInstance) : that.idInstance == null;
    }

    @Override
    public int hashCode() {
        return idInstance != null ? idInstance.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "SiretPutRequest{" +
                "idInstance=" + idInstance +
                ", motif=" + motif +
                ", statut=" + statut +
                ", siret='" + siret + '\'' +
                ", typeEtablissement=" + typeEtablissement +
                ", denomination='" + denomination + '\'' +
                ", adresse=" + adresse +
                ", donneesB2gComplementaires=" + donneesB2gComplementaires +
                ", diffusible=" + diffusible +
                '}';
    }
}
