package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.Objects;

/**
 * CodeRoutagePayloadHistoUleEta
 */

@Schema(name = "codeRoutagePayloadHistoUleEta")
@JsonTypeName("codeRoutagePayloadHistoUleEta")
@JsonInclude(JsonInclude.Include.NON_NULL)
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class CodeRoutagePayloadHistoUleEta {

    @JsonProperty("identifiantRoutage")
    private String identifiantRoutage;

    @JsonProperty("siret")
    private String siret;

    @JsonProperty("typeIdentifiantRoutage")
    private String typeIdentifiantRoutage;

    @JsonProperty("libelleCodeRoutage")
    private String libelleCodeRoutage;

    @JsonProperty("gestionEngagementJuridique")
    private Boolean gestionEngagementJuridique;

    @JsonProperty("etatAdministratif")
    private EtatAdministratifCodeRoutage etatAdministratif;

    @JsonProperty("adresse")
    private AdresseRead adresse;

    @JsonProperty("historisation")
    private HistorisationRead historisation;

    @JsonProperty("uniteLegale")
    private UniteLegalePayloadIncluded uniteLegale;

    @JsonProperty("etablissement")
    private EtablissementPayloadIncluded etablissement;

    public CodeRoutagePayloadHistoUleEta identifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
        return this;
    }

    /**
     * Correspond à l'identifiant routage d'un code-routage.
     * @return identifiantRoutage
     */
    @Pattern(regexp = "^(?!\\s+$)[-_/@a-zA-Z0-9]{1,100}$")
    @Size(max = 100)
    @Schema(
        name = "identifiantRoutage",
        example = "dcsc456sdcsdcs556",
        description = "Correspond à l'identifiant routage d'un code-routage.",
        required = false
    )
    public String getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public CodeRoutagePayloadHistoUleEta siret(String siret) {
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

    public CodeRoutagePayloadHistoUleEta typeIdentifiantRoutage(String typeIdentifiantRoutage) {
        this.typeIdentifiantRoutage = typeIdentifiantRoutage;
        return this;
    }

    /**
     * Correspond au type de l'identifiant routage d'un code-routage.
     * @return typeIdentifiantRoutage
     */
    @Pattern(regexp = "^\\d{4}$")
    @Size(max = 4)
    @Schema(
        name = "typeIdentifiantRoutage",
        example = "0224",
        description = "Correspond au type de l'identifiant routage d'un code-routage.",
        required = false
    )
    public String getTypeIdentifiantRoutage() {
        return typeIdentifiantRoutage;
    }

    public void setTypeIdentifiantRoutage(String typeIdentifiantRoutage) {
        this.typeIdentifiantRoutage = typeIdentifiantRoutage;
    }

    public CodeRoutagePayloadHistoUleEta libelleCodeRoutage(String libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
        return this;
    }

    /**
     * Correspond au libellé du code routage de la ligne d’annuaire. Cet attribut n’est retourné que si la ligne d'annuaire est définie à la maille SIREN / SIRET / Code routage.
     * @return libelleCodeRoutage
     */
    @Size(max = 100)
    @Schema(
        name = "libelleCodeRoutage",
        example = "Libelle Code routage",
        description = "Correspond au libellé du code routage de la ligne d’annuaire. Cet attribut n’est retourné que si la ligne d'annuaire est définie à la maille SIREN / SIRET / Code routage.",
        required = false
    )
    public String getLibelleCodeRoutage() {
        return libelleCodeRoutage;
    }

    public void setLibelleCodeRoutage(String libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
    }

    public CodeRoutagePayloadHistoUleEta gestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
        return this;
    }

    /**
     * Indique si le numero d’engagement est obligatoire ou non.
     * @return gestionEngagementJuridique
     */

    @Schema(
        name = "gestionEngagementJuridique",
        example = "true",
        description = "Indique si le numero d’engagement est obligatoire ou non.",
        required = false
    )
    public Boolean getGestionEngagementJuridique() {
        return gestionEngagementJuridique;
    }

    public void setGestionEngagementJuridique(Boolean gestionEngagementJuridique) {
        this.gestionEngagementJuridique = gestionEngagementJuridique;
    }

    public CodeRoutagePayloadHistoUleEta etatAdministratif(EtatAdministratifCodeRoutage etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
        return this;
    }

    /**
     * Get etatAdministratif
     * @return etatAdministratif
     */
    @Valid
    @Schema(name = "etatAdministratif", required = false)
    public EtatAdministratifCodeRoutage getEtatAdministratif() {
        return etatAdministratif;
    }

    public void setEtatAdministratif(EtatAdministratifCodeRoutage etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
    }

    public CodeRoutagePayloadHistoUleEta adresse(AdresseRead adresse) {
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

    public CodeRoutagePayloadHistoUleEta historisation(HistorisationRead historisation) {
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

    public CodeRoutagePayloadHistoUleEta uniteLegale(UniteLegalePayloadIncluded uniteLegale) {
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

    public CodeRoutagePayloadHistoUleEta etablissement(EtablissementPayloadIncluded etablissement) {
        this.etablissement = etablissement;
        return this;
    }

    /**
     * Get etablissement
     * @return etablissement
     */
    @Valid
    @Schema(name = "etablissement", required = false)
    public EtablissementPayloadIncluded getEtablissement() {
        return etablissement;
    }

    public void setEtablissement(EtablissementPayloadIncluded etablissement) {
        this.etablissement = etablissement;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CodeRoutagePayloadHistoUleEta codeRoutagePayloadHistoUleEta = (CodeRoutagePayloadHistoUleEta) o;
        return (
            Objects.equals(this.identifiantRoutage, codeRoutagePayloadHistoUleEta.identifiantRoutage) &&
            Objects.equals(this.siret, codeRoutagePayloadHistoUleEta.siret) &&
            Objects.equals(this.typeIdentifiantRoutage, codeRoutagePayloadHistoUleEta.typeIdentifiantRoutage) &&
            Objects.equals(this.libelleCodeRoutage, codeRoutagePayloadHistoUleEta.libelleCodeRoutage) &&
            Objects.equals(this.gestionEngagementJuridique, codeRoutagePayloadHistoUleEta.gestionEngagementJuridique) &&
            Objects.equals(this.etatAdministratif, codeRoutagePayloadHistoUleEta.etatAdministratif) &&
            Objects.equals(this.adresse, codeRoutagePayloadHistoUleEta.adresse) &&
            Objects.equals(this.historisation, codeRoutagePayloadHistoUleEta.historisation) &&
            Objects.equals(this.uniteLegale, codeRoutagePayloadHistoUleEta.uniteLegale) &&
            Objects.equals(this.etablissement, codeRoutagePayloadHistoUleEta.etablissement)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            identifiantRoutage,
            siret,
            typeIdentifiantRoutage,
            libelleCodeRoutage,
            gestionEngagementJuridique,
            etatAdministratif,
            adresse,
            historisation,
            uniteLegale,
            etablissement
        );
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CodeRoutagePayloadHistoUleEta {\n");
        sb.append("    identifiantRoutage: ").append(toIndentedString(identifiantRoutage)).append("\n");
        sb.append("    siret: ").append(toIndentedString(siret)).append("\n");
        sb.append("    typeIdentifiantRoutage: ").append(toIndentedString(typeIdentifiantRoutage)).append("\n");
        sb.append("    libelleCodeRoutage: ").append(toIndentedString(libelleCodeRoutage)).append("\n");
        sb.append("    gestionEngagementJuridique: ").append(toIndentedString(gestionEngagementJuridique)).append("\n");
        sb.append("    etatAdministratif: ").append(toIndentedString(etatAdministratif)).append("\n");
        sb.append("    adresse: ").append(toIndentedString(adresse)).append("\n");
        sb.append("    historisation: ").append(toIndentedString(historisation)).append("\n");
        sb.append("    uniteLegale: ").append(toIndentedString(uniteLegale)).append("\n");
        sb.append("    etablissement: ").append(toIndentedString(etablissement)).append("\n");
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
