package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.ChampSiren;
import com.generix.legalreferential.shared.Constants;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import java.util.*;

/**
 * SearchSiren
 */

@JsonTypeName("searchSiren")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class SearchSiren {

    @JsonProperty("filtres")
    private SearchSirenFiltres filtres;

    @JsonProperty("tris")
    @Valid
    private List<SearchSirenTrisInner> tris = null;

    @JsonProperty("champs")
    @Valid
    private List<ChampSiren> champs = null;

    @JsonProperty("limite")
    @Min(0)
    private Integer limite = Constants.DEFAULT_LIMITE;

    @Min(0)
    @JsonProperty("ignorer")
    private Integer ignorer = Constants.DEFAULT_IGNORER;

    public SearchSiren filtres(SearchSirenFiltres filtres) {
        this.filtres = filtres;
        return this;
    }

    /**
     * Get filtres
     * @return filtres
     */
    @Valid
    @Schema(name = "filtres", required = false)
    public SearchSirenFiltres getFiltres() {
        return filtres;
    }

    public void setFiltres(SearchSirenFiltres filtres) {
        this.filtres = filtres;
    }

    public SearchSiren tris(List<SearchSirenTrisInner> tris) {
        this.tris = tris;
        return this;
    }

    public SearchSiren addTrisItem(SearchSirenTrisInner trisItem) {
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
    @Schema(
        name = "tris",
        example = "[{\"champ\":\"siren\",\"ordre\":\"ascendant\"},{\"champ\":\"etatAdministratif\",\"ordre\":\"descendant\"}]",
        description = "Critères de tri sur un champ et un ordre (ascendant ou descendant).",
        required = false
    )
    public List<SearchSirenTrisInner> getTris() {
        return tris;
    }

    public void setTris(List<SearchSirenTrisInner> tris) {
        this.tris = tris;
    }

    public SearchSiren champs(List<ChampSiren> champs) {
        this.champs = champs;
        return this;
    }

    public SearchSiren addChampsItem(ChampSiren champsItem) {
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
    @Schema(
        name = "champs",
        example = "[\"siren\",\"raisonSociale\",\"typeEntite\",\"etatAdministratif\",\"creePar\",\"masque\",\"idInstance\"]",
        description = "Permet de filtrer les champs voulus dans la réponse.",
        required = false
    )
    public List<ChampSiren> getChamps() {
        return champs;
    }

    public void setChamps(List<ChampSiren> champs) {
        this.champs = champs;
    }

    public SearchSiren limite(Integer limite) {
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

    public SearchSiren ignorer(Integer ignorer) {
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
        SearchSiren searchSiren = (SearchSiren) o;
        return (
            Objects.equals(this.filtres, searchSiren.filtres) &&
            Objects.equals(this.tris, searchSiren.tris) &&
            Objects.equals(this.champs, searchSiren.champs) &&
            Objects.equals(this.limite, searchSiren.limite) &&
            Objects.equals(this.ignorer, searchSiren.ignorer)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(filtres, tris, champs, limite, ignorer);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SearchSiren {\n");
        sb.append("    filtres: ").append(toIndentedString(filtres)).append("\n");
        sb.append("    tris: ").append(toIndentedString(tris)).append("\n");
        sb.append("    champs: ").append(toIndentedString(champs)).append("\n");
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
