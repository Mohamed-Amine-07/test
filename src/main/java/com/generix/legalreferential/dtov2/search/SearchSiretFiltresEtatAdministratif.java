package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.annuaire.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import java.util.Objects;

/**
 * SearchSiretFiltresEtatAdministratif
 */

@JsonTypeName("searchSiret_filtres_etatAdministratif")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class SearchSiretFiltresEtatAdministratif implements GenericFilter<EtatAdministratifEtablissement> {

  @JsonProperty("op")
  private OperateurStrict op;

  @JsonProperty("valeur")
  private EtatAdministratifEtablissement valeur;

  public SearchSiretFiltresEtatAdministratif op(OperateurStrict op) {
    this.op = op;
    return this;
  }

  /**
   * Get op
   * @return op
   */
  @Valid
  @Schema(name = "op", required = false)
  public OperateurStrict getOp() {
    return op;
  }

  public void setOp(OperateurStrict op) {
    this.op = op;
  }

  public SearchSiretFiltresEtatAdministratif valeur(EtatAdministratifEtablissement valeur) {
    this.valeur = valeur;
    return this;
  }

  /**
   * Get valeur
   * @return valeur
   */
  @Valid
  @Schema(name = "valeur", required = false)
  public EtatAdministratifEtablissement getValeur() {
    return valeur;
  }

  public void setValeur(EtatAdministratifEtablissement valeur) {
    this.valeur = valeur;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SearchSiretFiltresEtatAdministratif searchSiretFiltresEtatAdministratif = (SearchSiretFiltresEtatAdministratif) o;
    return Objects.equals(this.op, searchSiretFiltresEtatAdministratif.op) &&
        Objects.equals(this.valeur, searchSiretFiltresEtatAdministratif.valeur);
  }

  @Override
  public int hashCode() {
    return Objects.hash(op, valeur);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SearchSiretFiltresEtatAdministratif {\n");
    sb.append("    op: ").append(toIndentedString(op)).append("\n");
    sb.append("    valeur: ").append(toIndentedString(valeur)).append("\n");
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

