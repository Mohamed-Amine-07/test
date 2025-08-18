package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.Objects;

/**
 * EtablissementPayloadIncluded
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeName("etablissementPayloadIncluded")
public class EtablissementPayloadIncluded {

    @JsonProperty("siret")
    private String siret;

    @JsonProperty("siren")
    private String siren;

    @JsonProperty("denomination")
    private String denomination;

    @JsonProperty("typeEtablissement")
    private TypeEtablissement typeEtablissement;

    @JsonProperty("diffusible")
    private StatutDiffusion diffusible;

    @JsonProperty("etatAdministratif")
    private EtatAdministratifEtablissement etatAdministratif;

    @JsonProperty("adresse")
    private AdresseRead adresse;

    @JsonProperty("donneesB2gComplementaires")
    private EtablissementPayloadHistoUleDonneesB2gComplementaires donneesB2gComplementaires;

    public EtablissementPayloadIncluded siret(String siret) {
        this.siret = siret;
        return this;
    }

    /**
     * Correspond au numéro SIRET.
     * @return siret
     */
    @Pattern(regexp = "^\\d{14}$")
    @Size(max = 14)
    @Schema(name = "siret", example = "70204275500240", description = "Correspond au numéro SIRET.", required = false)
    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public EtablissementPayloadIncluded siren(String siren) {
        this.siren = siren;
        return this;
    }

    /**
     * Correspond au numéro SIREN.
     * @return siren
     */
    @Pattern(regexp = "^\\d{9}$")
    @Size(max = 9)
    @Schema(name = "siren", example = "702042755", description = "Correspond au numéro SIREN.", required = false)
    public String getSiren() {
        return siren;
    }

    public void setSiren(String siren) {
        this.siren = siren;
    }

    public EtablissementPayloadIncluded denomination(String denomination) {
        this.denomination = denomination;
        return this;
    }

    /**
     * Correspond au libellé de la structure.
     * @return denomination
     */
    @Size(max = 100)
    @Schema(
        name = "denomination",
        example = "Boulangerie Pascale",
        description = "Correspond au libellé de la structure.",
        required = false
    )
    public String getDenomination() {
        return denomination;
    }

    public void setDenomination(String denomination) {
        this.denomination = denomination;
    }

    public EtablissementPayloadIncluded typeEtablissement(TypeEtablissement typeEtablissement) {
        this.typeEtablissement = typeEtablissement;
        return this;
    }

    /**
     * Get typeEtablissement
     * @return typeEtablissement
     */
    @Valid
    @Schema(name = "typeEtablissement", required = false)
    public TypeEtablissement getTypeEtablissement() {
        return typeEtablissement;
    }

    public void setTypeEtablissement(TypeEtablissement typeEtablissement) {
        this.typeEtablissement = typeEtablissement;
    }

    public EtablissementPayloadIncluded diffusible(StatutDiffusion diffusible) {
        this.diffusible = diffusible;
        return this;
    }

    /**
     * Get diffusible
     * @return diffusible
     */
    @Valid
    @Schema(name = "diffusible", required = false)
    public StatutDiffusion getDiffusible() {
        return diffusible;
    }

    public void setDiffusible(StatutDiffusion diffusible) {
        this.diffusible = diffusible;
    }

    public EtablissementPayloadIncluded etatAdministratif(EtatAdministratifEtablissement etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
        return this;
    }

    /**
     * Get etatAdministratif
     * @return etatAdministratif
     */
    @Valid
    @Schema(name = "etatAdministratif", required = false)
    public EtatAdministratifEtablissement getEtatAdministratif() {
        return etatAdministratif;
    }

    public void setEtatAdministratif(EtatAdministratifEtablissement etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
    }

    public EtablissementPayloadIncluded adresse(AdresseRead adresse) {
        this.adresse = adresse;
        return this;
    }

    /**
     * Get adresse
     * @return adresse
     */
    @Valid
    @Schema(name = "adresse", required = false)
    public AdresseRead getAdresse() {
        return adresse;
    }

    public void setAdresse(AdresseRead adresse) {
        this.adresse = adresse;
    }

    public EtablissementPayloadIncluded donneesB2gComplementaires(
        EtablissementPayloadHistoUleDonneesB2gComplementaires donneesB2gComplementaires
    ) {
        this.donneesB2gComplementaires = donneesB2gComplementaires;
        return this;
    }

    /**
     * Get donneesB2gComplementaires
     * @return donneesB2gComplementaires
     */
    @Valid
    @Schema(name = "donneesB2gComplementaires", required = false)
    public EtablissementPayloadHistoUleDonneesB2gComplementaires getDonneesB2gComplementaires() {
        return donneesB2gComplementaires;
    }

    public void setDonneesB2gComplementaires(EtablissementPayloadHistoUleDonneesB2gComplementaires donneesB2gComplementaires) {
        this.donneesB2gComplementaires = donneesB2gComplementaires;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        EtablissementPayloadIncluded etablissementPayloadIncluded = (EtablissementPayloadIncluded) o;
        return (
            Objects.equals(this.siret, etablissementPayloadIncluded.siret) &&
            Objects.equals(this.siren, etablissementPayloadIncluded.siren) &&
            Objects.equals(this.denomination, etablissementPayloadIncluded.denomination) &&
            Objects.equals(this.typeEtablissement, etablissementPayloadIncluded.typeEtablissement) &&
            Objects.equals(this.diffusible, etablissementPayloadIncluded.diffusible) &&
            Objects.equals(this.etatAdministratif, etablissementPayloadIncluded.etatAdministratif) &&
            Objects.equals(this.adresse, etablissementPayloadIncluded.adresse) &&
            Objects.equals(this.donneesB2gComplementaires, etablissementPayloadIncluded.donneesB2gComplementaires)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            siret,
            siren,
            denomination,
            typeEtablissement,
            diffusible,
            etatAdministratif,
            adresse,
            donneesB2gComplementaires
        );
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class EtablissementPayloadIncluded {\n");
        sb.append("    siret: ").append(toIndentedString(siret)).append("\n");
        sb.append("    siren: ").append(toIndentedString(siren)).append("\n");
        sb.append("    denomination: ").append(toIndentedString(denomination)).append("\n");
        sb.append("    typeEtablissement: ").append(toIndentedString(typeEtablissement)).append("\n");
        sb.append("    diffusible: ").append(toIndentedString(diffusible)).append("\n");
        sb.append("    etatAdministratif: ").append(toIndentedString(etatAdministratif)).append("\n");
        sb.append("    adresse: ").append(toIndentedString(adresse)).append("\n");
        sb.append("    donneesB2gComplementaires: ").append(toIndentedString(donneesB2gComplementaires)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
