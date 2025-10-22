package com.generix.legalreferential.dtov2.request;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.Objects;

/**
 * CreateCodeRoutageBody
 */
@Schema(name = "createCodeRoutageBody")
@JsonTypeName("createCodeRoutageBody")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class CreateCodeRoutageBody {

    @JsonProperty("natureEtablissement")
    private NatureEtablissement natureEtablissement;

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
    private AdresseWrite adresse;

    public CreateCodeRoutageBody natureEtablissement(NatureEtablissement natureEtablissement) {
        this.natureEtablissement = natureEtablissement;
        return this;
    }

    /**
     * Get natureEtablissement
     * @return natureEtablissement
     */
    @NotNull
    @Valid
    @Schema(name = "natureEtablissement", required = true)
    public NatureEtablissement getNatureEtablissement() {
        return natureEtablissement;
    }

    public void setNatureEtablissement(NatureEtablissement natureEtablissement) {
        this.natureEtablissement = natureEtablissement;
    }

    public CreateCodeRoutageBody identifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
        return this;
    }

    /**
     * Correspond à l'identifiant routage d'un code-routage.
     * @return identifiantRoutage
     */
    @NotNull
    @Pattern(regexp = "^(?!\\s+$)[-_/@a-zA-Z0-9]{1,100}$")
    @Size(max = 100)
    @Schema(
        name = "identifiantRoutage",
        example = "dcsc456sdcsdcs556",
        description = "Correspond à l'identifiant routage d'un code-routage.",
        required = true
    )
    public String getIdentifiantRoutage() {
        return identifiantRoutage;
    }

    public void setIdentifiantRoutage(String identifiantRoutage) {
        this.identifiantRoutage = identifiantRoutage;
    }

    public CreateCodeRoutageBody siret(String siret) {
        this.siret = siret;
        return this;
    }

    /**
     * Correspond au numéro SIRET.
     * @return siret
     */
    @NotNull
    @Pattern(regexp = "^\\d{14}$")
    @Size(max = 14)
    @Schema(name = "siret", example = "70204275500240", description = "Correspond au numéro SIRET.", required = true)
    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public CreateCodeRoutageBody typeIdentifiantRoutage(String typeIdentifiantRoutage) {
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

    public CreateCodeRoutageBody libelleCodeRoutage(String libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
        return this;
    }

    /**
     * Correspond au libellé du code routage de la ligne d'annuaire. Cet attribut n'est retourné que si la ligne d'annuaire est définie à la maille SIREN / SIRET / Code routage.
     * @return libelleCodeRoutage
     */
    @NotNull
    @Pattern(regexp = "^(?!\\s*$).+", message = "Le libellé du code de routage ne peut pas être vide ou contenir uniquement des espaces.")
    @Size(max = 100)
    @Schema(
        name = "libelleCodeRoutage",
        example = "Libelle Code routage",
        description = "Correspond au libellé du code routage de la ligne d'annuaire. Cet attribut n'est retourné que si la ligne d'annuaire est définie à la maille SIREN / SIRET / Code routage.",
        required = true
    )
    public String getLibelleCodeRoutage() {
        return libelleCodeRoutage;
    }

    public void setLibelleCodeRoutage(String libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
    }

    public CreateCodeRoutageBody gestionEngagementJuridique(Boolean gestionEngagementJuridique) {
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

    public CreateCodeRoutageBody etatAdministratif(EtatAdministratifCodeRoutage etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
        return this;
    }

    /**
     * Get etatAdministratif
     * @return etatAdministratif
     */
    @NotNull
    @Valid
    @Schema(name = "etatAdministratif", required = true)
    public EtatAdministratifCodeRoutage getEtatAdministratif() {
        return etatAdministratif;
    }

    public void setEtatAdministratif(EtatAdministratifCodeRoutage etatAdministratif) {
        this.etatAdministratif = etatAdministratif;
    }

    public CreateCodeRoutageBody adresse(AdresseWrite adresse) {
        this.adresse = adresse;
        return this;
    }

    /**
     * Get adresse
     * @return adresse
     */
    @Valid
    @Schema(name = "adresse", required = false)
    public AdresseWrite getAdresse() {
        return adresse;
    }

    public void setAdresse(AdresseWrite adresse) {
        this.adresse = adresse;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CreateCodeRoutageBody createCodeRoutageBody = (CreateCodeRoutageBody) o;
        return (
            Objects.equals(this.natureEtablissement, createCodeRoutageBody.natureEtablissement) &&
            Objects.equals(this.identifiantRoutage, createCodeRoutageBody.identifiantRoutage) &&
            Objects.equals(this.siret, createCodeRoutageBody.siret) &&
            Objects.equals(this.typeIdentifiantRoutage, createCodeRoutageBody.typeIdentifiantRoutage) &&
            Objects.equals(this.libelleCodeRoutage, createCodeRoutageBody.libelleCodeRoutage) &&
            Objects.equals(this.gestionEngagementJuridique, createCodeRoutageBody.gestionEngagementJuridique) &&
            Objects.equals(this.etatAdministratif, createCodeRoutageBody.etatAdministratif) &&
            Objects.equals(this.adresse, createCodeRoutageBody.adresse)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            natureEtablissement,
            identifiantRoutage,
            siret,
            typeIdentifiantRoutage,
            libelleCodeRoutage,
            gestionEngagementJuridique,
            etatAdministratif,
            adresse
        );
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateCodeRoutageBody {\n");
        sb.append("    natureEtablissement: ").append(toIndentedString(natureEtablissement)).append("\n");
        sb.append("    identifiantRoutage: ").append(toIndentedString(identifiantRoutage)).append("\n");
        sb.append("    siret: ").append(toIndentedString(siret)).append("\n");
        sb.append("    typeIdentifiantRoutage: ").append(toIndentedString(typeIdentifiantRoutage)).append("\n");
        sb.append("    libelleCodeRoutage: ").append(toIndentedString(libelleCodeRoutage)).append("\n");
        sb.append("    gestionEngagementJuridique: ").append(toIndentedString(gestionEngagementJuridique)).append("\n");
        sb.append("    etatAdministratif: ").append(toIndentedString(etatAdministratif)).append("\n");
        sb.append("    adresse: ").append(toIndentedString(adresse)).append("\n");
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
