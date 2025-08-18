package com.generix.legalreferential.dtov2.response;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.annuaire.CodeRoutagePayloadHistoUleEta;
import com.generix.legalreferential.dtov2.search.SearchCodeRoutage;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import java.util.*;

/**
 * CodeRoutageRecherchePost200Response
 */
@Schema(name = "_code_routage_recherche_post_200_response")
@JsonTypeName("_code_routage_recherche_post_200_response")
public class CodeRoutageRecherchePost200Response {

  @JsonProperty("recherche")
  private SearchCodeRoutage recherche;

  @JsonProperty("nombre_total_resultats")
  private Integer nombreTotalResultats;

  @JsonProperty("resultats")
  @Valid
  private List<CodeRoutagePayloadHistoUleEta> resultats = null;

  public CodeRoutageRecherchePost200Response recherche(SearchCodeRoutage recherche) {
    this.recherche = recherche;
    return this;
  }

  /**
   * Get recherche
   * @return recherche
   */
  @Valid
  @Schema(name = "recherche", required = false)
  public SearchCodeRoutage getRecherche() {
    return recherche;
  }

  public void setRecherche(SearchCodeRoutage recherche) {
    this.recherche = recherche;
  }

  public CodeRoutageRecherchePost200Response nombreTotalResultats(Integer nombreTotalResultats) {
    this.nombreTotalResultats = nombreTotalResultats;
    return this;
  }

  /**
   * Le nombre total de résultats
   * @return nombreTotalResultats
   */

  @Schema(name = "nombre_total_resultats", example = "1500", description = "Le nombre total de résultats", required = false)
  public Integer getNombreTotalResultats() {
    return nombreTotalResultats;
  }

  public void setNombreTotalResultats(Integer nombreTotalResultats) {
    this.nombreTotalResultats = nombreTotalResultats;
  }

  public CodeRoutageRecherchePost200Response resultats(List<CodeRoutagePayloadHistoUleEta> resultats) {
    this.resultats = resultats;
    return this;
  }

  public CodeRoutageRecherchePost200Response addResultatsItem(CodeRoutagePayloadHistoUleEta resultatsItem) {
    if (this.resultats == null) {
      this.resultats = new ArrayList<>();
    }
    this.resultats.add(resultatsItem);
    return this;
  }

  /**
   * # Valorisation future de l'uniteLegale et de l'etablissement
   * @return resultats
   */
  @Valid
  @Schema(name = "resultats", description = "# Valorisation future de l'uniteLegale et de l'etablissement ", required = false)
  public List<CodeRoutagePayloadHistoUleEta> getResultats() {
    return resultats;
  }

  public void setResultats(List<CodeRoutagePayloadHistoUleEta> resultats) {
    this.resultats = resultats;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CodeRoutageRecherchePost200Response codeRoutageRecherchePost200Response = (CodeRoutageRecherchePost200Response) o;
    return Objects.equals(this.recherche, codeRoutageRecherchePost200Response.recherche) &&
        Objects.equals(this.nombreTotalResultats, codeRoutageRecherchePost200Response.nombreTotalResultats) &&
        Objects.equals(this.resultats, codeRoutageRecherchePost200Response.resultats);
  }

  @Override
  public int hashCode() {
    return Objects.hash(recherche, nombreTotalResultats, resultats);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CodeRoutageRecherchePost200Response {\n");
    sb.append("    recherche: ").append(toIndentedString(recherche)).append("\n");
    sb.append("    nombreTotalResultats: ").append(toIndentedString(nombreTotalResultats)).append("\n");
    sb.append("    resultats: ").append(toIndentedString(resultats)).append("\n");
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

