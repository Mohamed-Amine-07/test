package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.annuaire.GenericFilter;
import com.generix.legalreferential.dtov2.enumeration.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import java.util.Objects;

/**
 * SearchSiretFiltresTypeEtablissement
 */

@JsonTypeName("searchSiret_filtres_typeEtablissement")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class SearchSiretFiltresTypeEtablissement implements GenericFilter<TypeEtablissement> {

  @JsonProperty("op")
  private OperateurStrict op;

  @JsonProperty("valeur")
  private TypeEtablissement valeur;

  public SearchSiretFiltresTypeEtablissement op(OperateurStrict op) {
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

  public SearchSiretFiltresTypeEtablissement valeur(TypeEtablissement valeur) {
    this.valeur = valeur;
    return this;
  }

  /**
   * Get valeur
   * @return valeur
   */
  @Valid
  @Schema(name = "valeur", required = false)
  public TypeEtablissement getValeur() {
    return valeur;
  }

  public void setValeur(TypeEtablissement valeur) {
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
    SearchSiretFiltresTypeEtablissement searchSiretFiltresTypeEtablissement = (SearchSiretFiltresTypeEtablissement) o;
    return Objects.equals(this.op, searchSiretFiltresTypeEtablissement.op) &&
        Objects.equals(this.valeur, searchSiretFiltresTypeEtablissement.valeur);
  }

  @Override
  public int hashCode() {
    return Objects.hash(op, valeur);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SearchSiretFiltresTypeEtablissement {\n");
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

