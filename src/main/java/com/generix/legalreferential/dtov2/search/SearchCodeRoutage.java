package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.ChampCodeRoutage;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import java.util.*;

/**
 * SearchCodeRoutage
 */

@JsonTypeName("searchCodeRoutage")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SearchCodeRoutage {

  @JsonProperty("filtres")
  private SearchCodeRoutageFiltres filtres;

  @JsonProperty("tris")
  @Valid
  private List<SearchCodeRoutageTrisInner> tris = null;

  @JsonProperty("champs")
  @Valid
  private List<ChampCodeRoutage> champs = null;

  /**
   * Gets or Sets inclure
   */
  public enum InclureEnum {
    SIREN("siren"),

    SIRET("siret");

    private String value;

    InclureEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static InclureEnum fromValue(String value) {
      for (InclureEnum b : InclureEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  @JsonProperty("inclure")
  @Valid
  private List<InclureEnum> inclure = null;

  @JsonProperty("limite")
  private Integer limite;

  @JsonProperty("ignorer")
  private Integer ignorer;

  public SearchCodeRoutage filtres(SearchCodeRoutageFiltres filtres) {
    this.filtres = filtres;
    return this;
  }

  /**
   * Get filtres
   * @return filtres
   */
  @Valid
  @Schema(name = "filtres", required = false)
  public SearchCodeRoutageFiltres getFiltres() {
    return filtres;
  }

  public void setFiltres(SearchCodeRoutageFiltres filtres) {
    this.filtres = filtres;
  }

  public SearchCodeRoutage tris(List<SearchCodeRoutageTrisInner> tris) {
    this.tris = tris;
    return this;
  }

  public SearchCodeRoutage addTrisItem(SearchCodeRoutageTrisInner trisItem) {
    if (this.tris == null) {
      this.tris = new ArrayList<>();
    }
    this.tris.add(trisItem);
    return this;
  }

  /**
   * Critères de tri sur un champ et un ordre (ascendant ou descendant).
   * @return tris
   */
  @Valid
  @Schema(name = "tris", example = "[{\"champ\":\"siret\",\"ordre\":\"ascendant\"},{\"champ\":\"identifiantRoutage\",\"ordre\":\"ascendant\"}]", description = "Critères de tri sur un champ et un ordre (ascendant ou descendant).", required = false)
  public List<SearchCodeRoutageTrisInner> getTris() {
    return tris;
  }

  public void setTris(List<SearchCodeRoutageTrisInner> tris) {
    this.tris = tris;
  }

  public SearchCodeRoutage champs(List<ChampCodeRoutage> champs) {
    this.champs = champs;
    return this;
  }

  public SearchCodeRoutage addChampsItem(ChampCodeRoutage champsItem) {
    if (this.champs == null) {
      this.champs = new ArrayList<>();
    }
    this.champs.add(champsItem);
    return this;
  }

  /**
   * Permet de filtrer les champs voulus dans la réponse.
   * @return champs
   */
  @Valid
  @Schema(name = "champs", example = "[\"siret\",\"typeIdentifiantRoutage\",\"libelleCodeRoutage\",\"identifiantRoutage\",\"gestionEngagementJuridique\",\"etatAdministratif\",\"adresse\",\"creePar\",\"masque\",\"idInstance\"]", description = "Permet de filtrer les champs voulus dans la réponse.", required = false)
  public List<ChampCodeRoutage> getChamps() {
    return champs;
  }

  public void setChamps(List<ChampCodeRoutage> champs) {
    this.champs = champs;
  }

  public SearchCodeRoutage inclure(List<InclureEnum> inclure) {
    this.inclure = inclure;
    return this;
  }

  public SearchCodeRoutage addInclureItem(InclureEnum inclureItem) {
    if (this.inclure == null) {
      this.inclure = new ArrayList<>();
    }
    this.inclure.add(inclureItem);
    return this;
  }

  /**
   * # Implémentation future
   * @return inclure
   */

  @Schema(name = "inclure", example = "[\"siren\",\"siret\"]", description = "# Implémentation future ", required = false)
  public List<InclureEnum> getInclure() {
    return inclure;
  }

  public void setInclure(List<InclureEnum> inclure) {
    this.inclure = inclure;
  }

  public SearchCodeRoutage limite(Integer limite) {
    this.limite = limite;
    return this;
  }

  /**
   * Limite le nombre de résultats
   * @return limite
   */

  @Schema(name = "limite", example = "50", description = "Limite le nombre de résultats", required = false)
  public Integer getLimite() {
    return limite;
  }

  public void setLimite(Integer limite) {
    this.limite = limite;
  }

  public SearchCodeRoutage ignorer(Integer ignorer) {
    this.ignorer = ignorer;
    return this;
  }

  /**
   * Nombre de résultat à ignorer
   * @return ignorer
   */

  @Schema(name = "ignorer", example = "20", description = "Nombre de résultat à ignorer", required = false)
  public Integer getIgnorer() {
    return ignorer;
  }

  public void setIgnorer(Integer ignorer) {
    this.ignorer = ignorer;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SearchCodeRoutage searchCodeRoutage = (SearchCodeRoutage) o;
    return Objects.equals(this.filtres, searchCodeRoutage.filtres) &&
        Objects.equals(this.tris, searchCodeRoutage.tris) &&
        Objects.equals(this.champs, searchCodeRoutage.champs) &&
        Objects.equals(this.inclure, searchCodeRoutage.inclure) &&
        Objects.equals(this.limite, searchCodeRoutage.limite) &&
        Objects.equals(this.ignorer, searchCodeRoutage.ignorer);
  }

  @Override
  public int hashCode() {
    return Objects.hash(filtres, tris, champs, inclure, limite, ignorer);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SearchCodeRoutage {\n");
    sb.append("    filtres: ").append(toIndentedString(filtres)).append("\n");
    sb.append("    tris: ").append(toIndentedString(tris)).append("\n");
    sb.append("    champs: ").append(toIndentedString(champs)).append("\n");
    sb.append("    inclure: ").append(toIndentedString(inclure)).append("\n");
    sb.append("    limite: ").append(toIndentedString(limite)).append("\n");
    sb.append("    ignorer: ").append(toIndentedString(ignorer)).append("\n");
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

