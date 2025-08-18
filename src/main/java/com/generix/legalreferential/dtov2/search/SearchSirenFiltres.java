package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import java.util.Objects;

/**
 * SearchSirenFiltres
 */

@JsonTypeName("searchSiren_filtres")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class SearchSirenFiltres {

  @JsonProperty("siren")
  private SearchSirenFiltresSiren siren;

  @JsonProperty("raisonSociale")
  private SearchSirenFiltresRaisonSociale raisonSociale;

  @JsonProperty("typeEntite")
  private SearchSirenFiltresTypeEntite typeEntite;

  @JsonProperty("etatAdministratif")
  private SearchSirenFiltresEtatAdministratif etatAdministratif;

  @JsonProperty("historisation")
  private SearchSirenFiltresHistorisation historisation;

  public SearchSirenFiltres siren(SearchSirenFiltresSiren siren) {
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

  public SearchSirenFiltres raisonSociale(SearchSirenFiltresRaisonSociale raisonSociale) {
    this.raisonSociale = raisonSociale;
    return this;
  }

  /**
   * Get raisonSociale
   * @return raisonSociale
   */
  @Valid
  @Schema(name = "raisonSociale", required = false)
  public SearchSirenFiltresRaisonSociale getRaisonSociale() {
    return raisonSociale;
  }

  public void setRaisonSociale(SearchSirenFiltresRaisonSociale raisonSociale) {
    this.raisonSociale = raisonSociale;
  }

  public SearchSirenFiltres typeEntite(SearchSirenFiltresTypeEntite typeEntite) {
    this.typeEntite = typeEntite;
    return this;
  }

  /**
   * Get typeEntite
   * @return typeEntite
   */
  @Valid
  @Schema(name = "typeEntite", required = false)
  public SearchSirenFiltresTypeEntite getTypeEntite() {
    return typeEntite;
  }

  public void setTypeEntite(SearchSirenFiltresTypeEntite typeEntite) {
    this.typeEntite = typeEntite;
  }

  public SearchSirenFiltres etatAdministratif(SearchSirenFiltresEtatAdministratif etatAdministratif) {
    this.etatAdministratif = etatAdministratif;
    return this;
  }

  /**
   * Get etatAdministratif
   * @return etatAdministratif
   */
  @Valid
  @Schema(name = "etatAdministratif", required = false)
  public SearchSirenFiltresEtatAdministratif getEtatAdministratif() {
    return etatAdministratif;
  }

  public void setEtatAdministratif(SearchSirenFiltresEtatAdministratif etatAdministratif) {
    this.etatAdministratif = etatAdministratif;
  }

  public SearchSirenFiltres historisation(SearchSirenFiltresHistorisation historisation) {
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
    SearchSirenFiltres searchSirenFiltres = (SearchSirenFiltres) o;
    return Objects.equals(this.siren, searchSirenFiltres.siren) &&
        Objects.equals(this.raisonSociale, searchSirenFiltres.raisonSociale) &&
        Objects.equals(this.typeEntite, searchSirenFiltres.typeEntite) &&
        Objects.equals(this.etatAdministratif, searchSirenFiltres.etatAdministratif) &&
        Objects.equals(this.historisation, searchSirenFiltres.historisation);
  }

  @Override
  public int hashCode() {
    return Objects.hash(siren, raisonSociale, typeEntite, etatAdministratif, historisation);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SearchSirenFiltres {\n");
    sb.append("    siren: ").append(toIndentedString(siren)).append("\n");
    sb.append("    raisonSociale: ").append(toIndentedString(raisonSociale)).append("\n");
    sb.append("    typeEntite: ").append(toIndentedString(typeEntite)).append("\n");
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

