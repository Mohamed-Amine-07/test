package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import java.util.Objects;

/**
 * Un critère de tri composé d’un champ et d’un ordre (ascendant ou descendant).
 */

@Schema(name = "searchCodeRoutage_tris_inner", description = "Un critère de tri composé d’un champ et d’un ordre (ascendant ou descendant).")
@JsonTypeName("searchCodeRoutage_tris_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class SearchCodeRoutageTrisInner {

  @JsonProperty("champ")
  private ChampCodeRoutage champ;

  @JsonProperty("ordre")
  private Ordre ordre;

  public SearchCodeRoutageTrisInner() {
  }

  public SearchCodeRoutageTrisInner(ChampCodeRoutage champ, Ordre ordre) {
    this.champ = champ;
    this.ordre = ordre;
  }

  public SearchCodeRoutageTrisInner champ(ChampCodeRoutage champ) {
    this.champ = champ;
    return this;
  }

  /**
   * Get champ
   * @return champ
   */
  @Valid
  @Schema(name = "champ", required = false)
  public ChampCodeRoutage getChamp() {
    return champ;
  }

  public void setChamp(ChampCodeRoutage champ) {
    this.champ = champ;
  }

  public SearchCodeRoutageTrisInner ordre(Ordre ordre) {
    this.ordre = ordre;
    return this;
  }

  /**
   * Get ordre
   * @return ordre
   */
  @Valid
  @Schema(name = "ordre", required = false)
  public Ordre getOrdre() {
    return ordre;
  }

  public void setOrdre(Ordre ordre) {
    this.ordre = ordre;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SearchCodeRoutageTrisInner searchCodeRoutageTrisInner = (SearchCodeRoutageTrisInner) o;
    return Objects.equals(this.champ, searchCodeRoutageTrisInner.champ) &&
        Objects.equals(this.ordre, searchCodeRoutageTrisInner.ordre);
  }

  @Override
  public int hashCode() {
    return Objects.hash(champ, ordre);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SearchCodeRoutageTrisInner {\n");
    sb.append("    champ: ").append(toIndentedString(champ)).append("\n");
    sb.append("    ordre: ").append(toIndentedString(ordre)).append("\n");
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

