package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.annuaire.GenericFilter;
import com.generix.legalreferential.dtov2.enumeration.OperateurContient;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;
import java.util.Objects;

/**
 * SearchCodeRoutageFiltresLibelleCodeRoutage
 */

@JsonTypeName("searchCodeRoutage_filtres_libelleCodeRoutage")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class SearchCodeRoutageFiltresLibelleCodeRoutage implements GenericFilter<String> {

  @JsonProperty("op")
  private OperateurContient op;

  @JsonProperty("valeur")
  private String valeur;

  public SearchCodeRoutageFiltresLibelleCodeRoutage op(OperateurContient op) {
    this.op = op;
    return this;
  }

  /**
   * Get op
   * @return op
   */
  @Valid
  @Schema(name = "op", required = false)
  public OperateurContient getOp() {
    return op;
  }

  public void setOp(OperateurContient op) {
    this.op = op;
  }

  public SearchCodeRoutageFiltresLibelleCodeRoutage valeur(String valeur) {
    this.valeur = valeur;
    return this;
  }

  /**
   * Correspond au libellé du code routage.
   * @return valeur
   */
  @Size(max = 100)
  @Schema(name = "valeur", example = "Libelle Code routage", description = "Correspond au libellé du code routage.", required = false)
  public String getValeur() {
    return valeur;
  }

  public void setValeur(String valeur) {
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
    SearchCodeRoutageFiltresLibelleCodeRoutage searchCodeRoutageFiltresLibelleCodeRoutage = (SearchCodeRoutageFiltresLibelleCodeRoutage) o;
    return Objects.equals(this.op, searchCodeRoutageFiltresLibelleCodeRoutage.op) &&
        Objects.equals(this.valeur, searchCodeRoutageFiltresLibelleCodeRoutage.valeur);
  }

  @Override
  public int hashCode() {
    return Objects.hash(op, valeur);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SearchCodeRoutageFiltresLibelleCodeRoutage {\n");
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

