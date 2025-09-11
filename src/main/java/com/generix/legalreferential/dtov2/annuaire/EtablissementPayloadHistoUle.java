package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.Objects;

/**
 * EtablissementPayloadHistoUle
 */
@Schema(name = "etablissementPayloadHistoUle")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeName("etablissementPayloadHistoUle")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class EtablissementPayloadHistoUle {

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

    @JsonProperty("historisation")
    private HistorisationRead historisation;

    @JsonProperty("donneesB2gComplementaires")
    private EtablissementPayloadHistoUleDonneesB2gComplementaires donneesB2gComplementaires;

    @JsonProperty("uniteLegale")
    private UniteLegalePayloadIncluded uniteLegale;

    public EtablissementPayloadHistoUle siret(String siret) {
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

    public EtablissementPayloadHistoUle siren(String siren) {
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

    public EtablissementPayloadHistoUle denomination(String denomination) {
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

    public EtablissementPayloadHistoUle typeEtablissement(TypeEtablissement typeEtablissement) {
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

    public EtablissementPayloadHistoUle diffusible(StatutDiffusion diffusible) {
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

    public EtablissementPayloadHistoUle etatAdministratif(EtatAdministratifEtablissement etatAdministratif) {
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

    public EtablissementPayloadHistoUle adresse(AdresseRead adresse) {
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

    public EtablissementPayloadHistoUle historisation(HistorisationRead historisation) {
        this.historisation = historisation;
        return this;
    }

    /**
     * Get historisation
     * @return historisation
     */
    @Valid
    @Schema(name = "historisation", required = false)
    public HistorisationRead getHistorisation() {
        return historisation;
    }

    public void setHistorisation(HistorisationRead historisation) {
        this.historisation = historisation;
    }

    public EtablissementPayloadHistoUle donneesB2gComplementaires(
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

    public EtablissementPayloadHistoUle uniteLegale(UniteLegalePayloadIncluded uniteLegale) {
        this.uniteLegale = uniteLegale;
        return this;
    }

    /**
     * Get uniteLegale
     * @return uniteLegale
     */
    @Valid
    @Schema(name = "uniteLegale", required = false)
    public UniteLegalePayloadIncluded getUniteLegale() {
        return uniteLegale;
    }

    public void setUniteLegale(UniteLegalePayloadIncluded uniteLegale) {
        this.uniteLegale = uniteLegale;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        EtablissementPayloadHistoUle etablissementPayloadHistoUle = (EtablissementPayloadHistoUle) o;
        return (
            Objects.equals(this.siret, etablissementPayloadHistoUle.siret) &&
            Objects.equals(this.siren, etablissementPayloadHistoUle.siren) &&
            Objects.equals(this.denomination, etablissementPayloadHistoUle.denomination) &&
            Objects.equals(this.typeEtablissement, etablissementPayloadHistoUle.typeEtablissement) &&
            Objects.equals(this.diffusible, etablissementPayloadHistoUle.diffusible) &&
            Objects.equals(this.etatAdministratif, etablissementPayloadHistoUle.etatAdministratif) &&
            Objects.equals(this.adresse, etablissementPayloadHistoUle.adresse) &&
            Objects.equals(this.historisation, etablissementPayloadHistoUle.historisation) &&
            Objects.equals(this.donneesB2gComplementaires, etablissementPayloadHistoUle.donneesB2gComplementaires) &&
            Objects.equals(this.uniteLegale, etablissementPayloadHistoUle.uniteLegale)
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
            historisation,
            donneesB2gComplementaires,
            uniteLegale
        );
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class EtablissementPayloadHistoUle {\n");
        sb.append("    siret: ").append(toIndentedString(siret)).append("\n");
        sb.append("    siren: ").append(toIndentedString(siren)).append("\n");
        sb.append("    denomination: ").append(toIndentedString(denomination)).append("\n");
        sb.append("    typeEtablissement: ").append(toIndentedString(typeEtablissement)).append("\n");
        sb.append("    diffusible: ").append(toIndentedString(diffusible)).append("\n");
        sb.append("    etatAdministratif: ").append(toIndentedString(etatAdministratif)).append("\n");
        sb.append("    adresse: ").append(toIndentedString(adresse)).append("\n");
        sb.append("    historisation: ").append(toIndentedString(historisation)).append("\n");
        sb.append("    donneesB2gComplementaires: ").append(toIndentedString(donneesB2gComplementaires)).append("\n");
        sb.append("    uniteLegale: ").append(toIndentedString(uniteLegale)).append("\n");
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
