package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.Objects;

/**
 * CodeRoutagePayloadHisto
 */
@Schema(name = "codeRoutagePayloadHisto")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeName("codeRoutagePayloadHisto")
public class CodeRoutagePayloadHisto {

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

    public CodeRoutagePayloadHisto identifiantRoutage(String identifiantRoutage) {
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

    public CodeRoutagePayloadHisto siret(String siret) {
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

    public CodeRoutagePayloadHisto typeIdentifiantRoutage(String typeIdentifiantRoutage) {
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

    public CodeRoutagePayloadHisto libelleCodeRoutage(String libelleCodeRoutage) {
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

    public CodeRoutagePayloadHisto gestionEngagementJuridique(Boolean gestionEngagementJuridique) {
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

    public CodeRoutagePayloadHisto etatAdministratif(EtatAdministratifCodeRoutage etatAdministratif) {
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

    public CodeRoutagePayloadHisto adresse(AdresseRead adresse) {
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

    public CodeRoutagePayloadHisto historisation(HistorisationRead historisation) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CodeRoutagePayloadHisto codeRoutagePayloadHisto = (CodeRoutagePayloadHisto) o;
        return (
            Objects.equals(this.identifiantRoutage, codeRoutagePayloadHisto.identifiantRoutage) &&
            Objects.equals(this.siret, codeRoutagePayloadHisto.siret) &&
            Objects.equals(this.typeIdentifiantRoutage, codeRoutagePayloadHisto.typeIdentifiantRoutage) &&
            Objects.equals(this.libelleCodeRoutage, codeRoutagePayloadHisto.libelleCodeRoutage) &&
            Objects.equals(this.gestionEngagementJuridique, codeRoutagePayloadHisto.gestionEngagementJuridique) &&
            Objects.equals(this.etatAdministratif, codeRoutagePayloadHisto.etatAdministratif) &&
            Objects.equals(this.adresse, codeRoutagePayloadHisto.adresse) &&
            Objects.equals(this.historisation, codeRoutagePayloadHisto.historisation)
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
            historisation
        );
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CodeRoutagePayloadHisto {\n");
        sb.append("    identifiantRoutage: ").append(toIndentedString(identifiantRoutage)).append("\n");
        sb.append("    siret: ").append(toIndentedString(siret)).append("\n");
        sb.append("    typeIdentifiantRoutage: ").append(toIndentedString(typeIdentifiantRoutage)).append("\n");
        sb.append("    libelleCodeRoutage: ").append(toIndentedString(libelleCodeRoutage)).append("\n");
        sb.append("    gestionEngagementJuridique: ").append(toIndentedString(gestionEngagementJuridique)).append("\n");
        sb.append("    etatAdministratif: ").append(toIndentedString(etatAdministratif)).append("\n");
        sb.append("    adresse: ").append(toIndentedString(adresse)).append("\n");
        sb.append("    historisation: ").append(toIndentedString(historisation)).append("\n");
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
