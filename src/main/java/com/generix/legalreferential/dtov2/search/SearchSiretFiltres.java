package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import java.util.Objects;

/**
 * SearchSiretFiltres
 */

@JsonTypeName("searchSiret_filtres")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class SearchSiretFiltres {

  @JsonProperty("siret")
  private SearchSiretFiltresSiret siret;

  @JsonProperty("siren")
  private SearchSirenFiltresSiren siren;

  @JsonProperty("typeEtablissement")
  private SearchSiretFiltresTypeEtablissement typeEtablissement;

  @JsonProperty("denomination")
  private SearchSiretFiltresDenomination denomination;

  @JsonProperty("lignesAdresse")
  private SearchSiretFiltresLignesAdresse lignesAdresse;

  @JsonProperty("codePostal")
  private SearchSiretFiltresCodePostal codePostal;

  @JsonProperty("subDivisionPays")
  private SearchSiretFiltresSubDivisionPays subDivisionPays;

  @JsonProperty("localite")
  private SearchSiretFiltresLocalite localite;

  @JsonProperty("etatAdministratif")
  private SearchSiretFiltresEtatAdministratif etatAdministratif;

  @JsonProperty("historisation")
  private SearchSirenFiltresHistorisation historisation;

  public SearchSiretFiltres siret(SearchSiretFiltresSiret siret) {
    this.siret = siret;
    return this;
  }

  /**
   * Get siret
   * @return siret
   */
  @Valid
  @Schema(name = "siret", required = false)
  public SearchSiretFiltresSiret getSiret() {
    return siret;
  }

  public void setSiret(SearchSiretFiltresSiret siret) {
    this.siret = siret;
  }

  public SearchSiretFiltres siren(SearchSirenFiltresSiren siren) {
    this.siren = siren;
    return this;
  }

  /**
   * Get siren
   * @return siren
   */
  @Valid
  @Schema(name = "siren", required = false)
  public SearchSirenFiltresSiren getSiren() {
    return siren;
  }

  public void setSiren(SearchSirenFiltresSiren siren) {
    this.siren = siren;
  }

  public SearchSiretFiltres typeEtablissement(SearchSiretFiltresTypeEtablissement typeEtablissement) {
    this.typeEtablissement = typeEtablissement;
    return this;
  }

  /**
   * Get typeEtablissement
   * @return typeEtablissement
   */
  @Valid
  @Schema(name = "typeEtablissement", required = false)
  public SearchSiretFiltresTypeEtablissement getTypeEtablissement() {
    return typeEtablissement;
  }

  public void setTypeEtablissement(SearchSiretFiltresTypeEtablissement typeEtablissement) {
    this.typeEtablissement = typeEtablissement;
  }

  public SearchSiretFiltres denomination(SearchSiretFiltresDenomination denomination) {
    this.denomination = denomination;
    return this;
  }

  /**
   * Get denomination
   * @return denomination
   */
  @Valid
  @Schema(name = "denomination", required = false)
  public SearchSiretFiltresDenomination getDenomination() {
    return denomination;
  }

  public void setDenomination(SearchSiretFiltresDenomination denomination) {
    this.denomination = denomination;
  }

  public SearchSiretFiltres lignesAdresse(SearchSiretFiltresLignesAdresse lignesAdresse) {
    this.lignesAdresse = lignesAdresse;
    return this;
  }

  /**
   * Get lignesAdresse
   * @return lignesAdresse
   */
  @Valid
  @Schema(name = "lignesAdresse", required = false)
  public SearchSiretFiltresLignesAdresse getLignesAdresse() {
    return lignesAdresse;
  }

  public void setLignesAdresse(SearchSiretFiltresLignesAdresse lignesAdresse) {
    this.lignesAdresse = lignesAdresse;
  }

  public SearchSiretFiltres codePostal(SearchSiretFiltresCodePostal codePostal) {
    this.codePostal = codePostal;
    return this;
  }

  /**
   * Get codePostal
   * @return codePostal
   */
  @Valid
  @Schema(name = "codePostal", required = false)
  public SearchSiretFiltresCodePostal getCodePostal() {
    return codePostal;
  }

  public void setCodePostal(SearchSiretFiltresCodePostal codePostal) {
    this.codePostal = codePostal;
  }

  public SearchSiretFiltres subDivisionPays(SearchSiretFiltresSubDivisionPays subDivisionPays) {
    this.subDivisionPays = subDivisionPays;
    return this;
  }

  /**
   * Get subDivisionPays
   * @return subDivisionPays
   */
  @Valid
  @Schema(name = "subDivisionPays", required = false)
  public SearchSiretFiltresSubDivisionPays getSubDivisionPays() {
    return subDivisionPays;
  }

  public void setSubDivisionPays(SearchSiretFiltresSubDivisionPays subDivisionPays) {
    this.subDivisionPays = subDivisionPays;
  }

  public SearchSiretFiltres localite(SearchSiretFiltresLocalite localite) {
    this.localite = localite;
    return this;
  }

  /**
   * Get localite
   * @return localite
   */
  @Valid
  @Schema(name = "localite", required = false)
  public SearchSiretFiltresLocalite getLocalite() {
    return localite;
  }

  public void setLocalite(SearchSiretFiltresLocalite localite) {
    this.localite = localite;
  }

  public SearchSiretFiltres etatAdministratif(SearchSiretFiltresEtatAdministratif etatAdministratif) {
    this.etatAdministratif = etatAdministratif;
    return this;
  }

  /**
   * Get etatAdministratif
   * @return etatAdministratif
   */
  @Valid
  @Schema(name = "etatAdministratif", required = false)
  public SearchSiretFiltresEtatAdministratif getEtatAdministratif() {
    return etatAdministratif;
  }

  public void setEtatAdministratif(SearchSiretFiltresEtatAdministratif etatAdministratif) {
    this.etatAdministratif = etatAdministratif;
  }

  public SearchSiretFiltres historisation(SearchSirenFiltresHistorisation historisation) {
    this.historisation = historisation;
    return this;
  }

  /**
   * Get historisation
   * @return historisation
   */
  @Valid
  @Schema(name = "historisation", required = false)
  public SearchSirenFiltresHistorisation getHistorisation() {
    return historisation;
  }

  public void setHistorisation(SearchSirenFiltresHistorisation historisation) {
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
    SearchSiretFiltres searchSiretFiltres = (SearchSiretFiltres) o;
    return Objects.equals(this.siret, searchSiretFiltres.siret) &&
        Objects.equals(this.siren, searchSiretFiltres.siren) &&
        Objects.equals(this.typeEtablissement, searchSiretFiltres.typeEtablissement) &&
        Objects.equals(this.denomination, searchSiretFiltres.denomination) &&
        Objects.equals(this.lignesAdresse, searchSiretFiltres.lignesAdresse) &&
        Objects.equals(this.codePostal, searchSiretFiltres.codePostal) &&
        Objects.equals(this.subDivisionPays, searchSiretFiltres.subDivisionPays) &&
        Objects.equals(this.localite, searchSiretFiltres.localite) &&
        Objects.equals(this.etatAdministratif, searchSiretFiltres.etatAdministratif) &&
        Objects.equals(this.historisation, searchSiretFiltres.historisation);
  }

  @Override
  public int hashCode() {
    return Objects.hash(siret, siren, typeEtablissement, denomination, lignesAdresse, codePostal, subDivisionPays, localite, etatAdministratif, historisation);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SearchSiretFiltres {\n");
    sb.append("    siret: ").append(toIndentedString(siret)).append("\n");
    sb.append("    siren: ").append(toIndentedString(siren)).append("\n");
    sb.append("    typeEtablissement: ").append(toIndentedString(typeEtablissement)).append("\n");
    sb.append("    denomination: ").append(toIndentedString(denomination)).append("\n");
    sb.append("    lignesAdresse: ").append(toIndentedString(lignesAdresse)).append("\n");
    sb.append("    codePostal: ").append(toIndentedString(codePostal)).append("\n");
    sb.append("    subDivisionPays: ").append(toIndentedString(subDivisionPays)).append("\n");
    sb.append("    localite: ").append(toIndentedString(localite)).append("\n");
    sb.append("    etatAdministratif: ").append(toIndentedString(etatAdministratif)).append("\n");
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

