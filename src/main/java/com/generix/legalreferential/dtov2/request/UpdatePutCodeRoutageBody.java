package com.generix.legalreferential.dtov2.request;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.EtatAdministratifCodeRoutage;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.Objects;

/**
 * UpdatePutCodeRoutageBody
 */

@JsonTypeName("updatePutCodeRoutageBody")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class UpdatePutCodeRoutageBody {

  @JsonProperty("typeIdentifiantRoutage")
  private String typeIdentifiantRoutage;

  @JsonProperty("libelleCodeRoutage")
  private String libelleCodeRoutage;

  @JsonProperty("etatAdministratif")
  private EtatAdministratifCodeRoutage etatAdministratif;

  @JsonProperty("adresse")
  private AdresseWrite adresse;

  public UpdatePutCodeRoutageBody typeIdentifiantRoutage(String typeIdentifiantRoutage) {
    this.typeIdentifiantRoutage = typeIdentifiantRoutage;
    return this;
  }

  /**
   * Correspond au type de l'identifiant routage d'un code-routage.
   * @return typeIdentifiantRoutage
   */
  @NotNull @Pattern(regexp = "^\\d{4}$") @Size(max = 4)
  @Schema(name = "typeIdentifiantRoutage", example = "0224", description = "Correspond au type de l'identifiant routage d'un code-routage.", required = true)
  public String getTypeIdentifiantRoutage() {
    return typeIdentifiantRoutage;
  }

  public void setTypeIdentifiantRoutage(String typeIdentifiantRoutage) {
    this.typeIdentifiantRoutage = typeIdentifiantRoutage;
  }

  public UpdatePutCodeRoutageBody libelleCodeRoutage(String libelleCodeRoutage) {
    this.libelleCodeRoutage = libelleCodeRoutage;
    return this;
  }

  /**
   * Correspond au libellé du code routage de la ligne d’annuaire. Cet attribut n’est retourné que si la ligne d'annuaire est définie à la maille SIREN / SIRET / Code routage.
   * @return libelleCodeRoutage
   */
  @NotNull @Size(max = 100)
  @Schema(name = "libelleCodeRoutage", example = "Libelle Code routage", description = "Correspond au libellé du code routage de la ligne d’annuaire. Cet attribut n’est retourné que si la ligne d'annuaire est définie à la maille SIREN / SIRET / Code routage.", required = true)
  public String getLibelleCodeRoutage() {
    return libelleCodeRoutage;
  }

  public void setLibelleCodeRoutage(String libelleCodeRoutage) {
    this.libelleCodeRoutage = libelleCodeRoutage;
  }

  public UpdatePutCodeRoutageBody etatAdministratif(EtatAdministratifCodeRoutage etatAdministratif) {
    this.etatAdministratif = etatAdministratif;
    return this;
  }

  /**
   * Get etatAdministratif
   * @return etatAdministratif
   */
  @NotNull @Valid
  @Schema(name = "etatAdministratif", required = true)
  public EtatAdministratifCodeRoutage getEtatAdministratif() {
    return etatAdministratif;
  }

  public void setEtatAdministratif(EtatAdministratifCodeRoutage etatAdministratif) {
    this.etatAdministratif = etatAdministratif;
  }

  public UpdatePutCodeRoutageBody adresse(AdresseWrite adresse) {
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
    UpdatePutCodeRoutageBody updatePutCodeRoutageBody = (UpdatePutCodeRoutageBody) o;
    return Objects.equals(this.typeIdentifiantRoutage, updatePutCodeRoutageBody.typeIdentifiantRoutage) &&
        Objects.equals(this.libelleCodeRoutage, updatePutCodeRoutageBody.libelleCodeRoutage) &&
        Objects.equals(this.etatAdministratif, updatePutCodeRoutageBody.etatAdministratif) &&
        Objects.equals(this.adresse, updatePutCodeRoutageBody.adresse);
  }

  @Override
  public int hashCode() {
    return Objects.hash(typeIdentifiantRoutage, libelleCodeRoutage, etatAdministratif, adresse);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UpdatePutCodeRoutageBody {\n");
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

