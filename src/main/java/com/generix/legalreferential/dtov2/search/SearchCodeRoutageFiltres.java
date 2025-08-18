package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import java.util.Objects;

/**
 * SearchCodeRoutageFiltres
 */

@JsonTypeName("searchCodeRoutage_filtres")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SearchCodeRoutageFiltres {

  @JsonProperty("identifiantRoutage")
  private SearchCodeRoutageFiltresIdentifiantRoutage identifiantRoutage;

  @JsonProperty("siret")
  private SearchSiretFiltresSiret siret;

  @JsonProperty("libelleCodeRoutage")
  private SearchCodeRoutageFiltresLibelleCodeRoutage libelleCodeRoutage;

  @JsonProperty("etatAdministratif")
  private SearchCodeRoutageFiltresEtatAdministratif etatAdministratif;

  @JsonProperty("lignesAdresse")
  private SearchSiretFiltresLignesAdresse lignesAdresse;

  @JsonProperty("codePostal")
  private SearchSiretFiltresCodePostal codePostal;

  @JsonProperty("localite")
  private SearchSiretFiltresLocalite localite;

  @JsonProperty("historisation")
  private SearchSirenFiltresHistorisation historisation;

  public SearchCodeRoutageFiltres identifiantRoutage(SearchCodeRoutageFiltresIdentifiantRoutage identifiantRoutage) {
    this.identifiantRoutage = identifiantRoutage;
    return this;
  }

  /**
   * Get identifiantRoutage
   * @return identifiantRoutage
   */
  @Valid
  @Schema(name = "identifiantRoutage", required = false)
  public SearchCodeRoutageFiltresIdentifiantRoutage getIdentifiantRoutage() {
    return identifiantRoutage;
  }

  public void setIdentifiantRoutage(SearchCodeRoutageFiltresIdentifiantRoutage identifiantRoutage) {
    this.identifiantRoutage = identifiantRoutage;
  }

  public SearchCodeRoutageFiltres siret(SearchSiretFiltresSiret siret) {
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

  public SearchCodeRoutageFiltres libelleCodeRoutage(SearchCodeRoutageFiltresLibelleCodeRoutage libelleCodeRoutage) {
    this.libelleCodeRoutage = libelleCodeRoutage;
    return this;
  }

  /**
   * Get libelleCodeRoutage
   * @return libelleCodeRoutage
   */
  @Valid
  @Schema(name = "libelleCodeRoutage", required = false)
  public SearchCodeRoutageFiltresLibelleCodeRoutage getLibelleCodeRoutage() {
    return libelleCodeRoutage;
  }

  public void setLibelleCodeRoutage(SearchCodeRoutageFiltresLibelleCodeRoutage libelleCodeRoutage) {
    this.libelleCodeRoutage = libelleCodeRoutage;
  }

  public SearchCodeRoutageFiltres etatAdministratif(SearchCodeRoutageFiltresEtatAdministratif etatAdministratif) {
    this.etatAdministratif = etatAdministratif;
    return this;
  }

  /**
   * Get etatAdministratif
   * @return etatAdministratif
   */
  @Valid
  @Schema(name = "etatAdministratif", required = false)
  public SearchCodeRoutageFiltresEtatAdministratif getEtatAdministratif() {
    return etatAdministratif;
  }

  public void setEtatAdministratif(SearchCodeRoutageFiltresEtatAdministratif etatAdministratif) {
    this.etatAdministratif = etatAdministratif;
  }

  public SearchCodeRoutageFiltres lignesAdresse(SearchSiretFiltresLignesAdresse lignesAdresse) {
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

  public SearchCodeRoutageFiltres codePostal(SearchSiretFiltresCodePostal codePostal) {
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

  public SearchCodeRoutageFiltres localite(SearchSiretFiltresLocalite localite) {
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

  public SearchCodeRoutageFiltres historisation(SearchSirenFiltresHistorisation historisation) {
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
    SearchCodeRoutageFiltres searchCodeRoutageFiltres = (SearchCodeRoutageFiltres) o;
    return Objects.equals(this.identifiantRoutage, searchCodeRoutageFiltres.identifiantRoutage) &&
        Objects.equals(this.siret, searchCodeRoutageFiltres.siret) &&
        Objects.equals(this.libelleCodeRoutage, searchCodeRoutageFiltres.libelleCodeRoutage) &&
        Objects.equals(this.etatAdministratif, searchCodeRoutageFiltres.etatAdministratif) &&
        Objects.equals(this.lignesAdresse, searchCodeRoutageFiltres.lignesAdresse) &&
        Objects.equals(this.codePostal, searchCodeRoutageFiltres.codePostal) &&
        Objects.equals(this.localite, searchCodeRoutageFiltres.localite) &&
        Objects.equals(this.historisation, searchCodeRoutageFiltres.historisation);
  }

  @Override
  public int hashCode() {
    return Objects.hash(identifiantRoutage, siret, libelleCodeRoutage, etatAdministratif, lignesAdresse, codePostal, localite, historisation);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SearchCodeRoutageFiltres {\n");
    sb.append("    identifiantRoutage: ").append(toIndentedString(identifiantRoutage)).append("\n");
    sb.append("    siret: ").append(toIndentedString(siret)).append("\n");
    sb.append("    libelleCodeRoutage: ").append(toIndentedString(libelleCodeRoutage)).append("\n");
    sb.append("    etatAdministratif: ").append(toIndentedString(etatAdministratif)).append("\n");
    sb.append("    lignesAdresse: ").append(toIndentedString(lignesAdresse)).append("\n");
    sb.append("    codePostal: ").append(toIndentedString(codePostal)).append("\n");
    sb.append("    localite: ").append(toIndentedString(localite)).append("\n");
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

