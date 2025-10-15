package com.generix.legalreferential.dtov2.request;

import static com.generix.legalreferential.shared.Constants.TYPE_IDENTIFIANT_ROUTAGE_CODE;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.Objects;

/**
 * UpdatePatchCodeRoutageBody
 */

@JsonTypeName("updatePatchCodeRoutageBody")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class UpdatePatchCodeRoutageBody {

    @JsonProperty("typeIdentifiantRoutage")
    private String typeIdentifiantRoutage;

    @JsonProperty("libelleCodeRoutage")
    private String libelleCodeRoutage;

    @JsonProperty("etatAdministratif")
    private EtatAdministratifCodeRoutage etatAdministratif;

    @JsonProperty("adresse")
    private AdresseWrite adresse;

    public UpdatePatchCodeRoutageBody typeIdentifiantRoutage(String typeIdentifiantRoutage) {
        this.typeIdentifiantRoutage = typeIdentifiantRoutage;
        return this;
    }

    /**
     * Correspond au type de l'identifiant routage d'un code-routage.
     * @return typeIdentifiantRoutage
     */
    @Pattern(regexp = TYPE_IDENTIFIANT_ROUTAGE_CODE)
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

    public UpdatePatchCodeRoutageBody libelleCodeRoutage(String libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
        return this;
    }

    /**
     * Correspond au libellé du code routage de la ligne d'annuaire. Cet attribut n'est retourné que si la ligne d'annuaire est définie à la maille SIREN / SIRET / Code routage.
     * @return libelleCodeRoutage
     */
    @Pattern(regexp = "^(?!\\s*$).+", message = "Le libellé du code de routage ne peut pas être vide ou contenir uniquement des espaces.")
    @Size(max = 100)
    @Schema(
        name = "libelleCodeRoutage",
        example = "Libelle Code routage",
        description = "Correspond au libellé du code routage de la ligne d'annuaire. Cet attribut n'est retourné que si la ligne d'annuaire est définie à la maille SIREN / SIRET / Code routage.",
        required = false
    )
    public String getLibelleCodeRoutage() {
        return libelleCodeRoutage;
    }

    public void setLibelleCodeRoutage(String libelleCodeRoutage) {
        this.libelleCodeRoutage = libelleCodeRoutage;
    }

    public UpdatePatchCodeRoutageBody etatAdministratif(EtatAdministratifCodeRoutage etatAdministratif) {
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

    public UpdatePatchCodeRoutageBody adresse(AdresseWrite adresse) {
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
        UpdatePatchCodeRoutageBody updatePatchCodeRoutageBody = (UpdatePatchCodeRoutageBody) o;
        return (
            Objects.equals(this.typeIdentifiantRoutage, updatePatchCodeRoutageBody.typeIdentifiantRoutage) &&
            Objects.equals(this.libelleCodeRoutage, updatePatchCodeRoutageBody.libelleCodeRoutage) &&
            Objects.equals(this.etatAdministratif, updatePatchCodeRoutageBody.etatAdministratif) &&
            Objects.equals(this.adresse, updatePatchCodeRoutageBody.adresse)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(typeIdentifiantRoutage, libelleCodeRoutage, etatAdministratif, adresse);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdatePatchCodeRoutageBody {\n");
        sb.append("    typeIdentifiantRoutage: ").append(toIndentedString(typeIdentifiantRoutage)).append("\n");
        sb.append("    libelleCodeRoutage: ").append(toIndentedString(libelleCodeRoutage)).append("\n");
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
