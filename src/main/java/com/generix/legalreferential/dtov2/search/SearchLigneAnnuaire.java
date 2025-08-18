package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.enumeration.ChampLigneAnnuaire;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import java.util.*;

/**
 * SearchLigneAnnuaire
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeName("searchLigneAnnuaire")
public class SearchLigneAnnuaire {

    @JsonProperty("filtres")
    private SearchLigneAnnuaireFiltres filtres;

    @JsonProperty("tris")
    @Valid
    private List<SearchLigneAnnuaireTrisInner> tris = null;

    @JsonProperty("champs")
    @Valid
    private List<ChampLigneAnnuaire> champs = null;

    @JsonProperty("limite")
    private Integer limite;

    @JsonProperty("ignorer")
    private Integer ignorer;

    public SearchLigneAnnuaire filtres(SearchLigneAnnuaireFiltres filtres) {
        this.filtres = filtres;
        return this;
    }

    /**
     * Get filtres
     * @return filtres
     */
    @Valid
    @Schema(name = "filtres", required = false)
    public SearchLigneAnnuaireFiltres getFiltres() {
        return filtres;
    }

    public void setFiltres(SearchLigneAnnuaireFiltres filtres) {
        this.filtres = filtres;
    }

    public SearchLigneAnnuaire tris(List<SearchLigneAnnuaireTrisInner> tris) {
        this.tris = tris;
        return this;
    }

    public SearchLigneAnnuaire addTrisItem(SearchLigneAnnuaireTrisInner trisItem) {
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
        example = "[{\"champ\":\"identifiantAdressage\",\"ordre\":\"ascendant\"}]",
        description = "Critères de tri sur un champ et un ordre (ascendant ou descendant).",
        required = false
    )
    public List<SearchLigneAnnuaireTrisInner> getTris() {
        return tris;
    }

    public void setTris(List<SearchLigneAnnuaireTrisInner> tris) {
        this.tris = tris;
    }

    public SearchLigneAnnuaire champs(List<ChampLigneAnnuaire> champs) {
        this.champs = champs;
        return this;
    }

    public SearchLigneAnnuaire addChampsItem(ChampLigneAnnuaire champsItem) {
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
        example = "[\"identifiantAdressage\",\"siren\",\"siret\",\"suffixeAdressage\",\"matriculePlateforme\",\"dateFinEffet\",\"dateFinEffective\",\"dateDebutEffet\",\"creePar\",\"masque\",\"idInstance\"]",
        description = "Permet de filtrer les champs voulus dans la réponse.",
        required = false
    )
    public List<ChampLigneAnnuaire> getChamps() {
        return champs;
    }

    public void setChamps(List<ChampLigneAnnuaire> champs) {
        this.champs = champs;
    }

    public SearchLigneAnnuaire limite(Integer limite) {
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

    public SearchLigneAnnuaire ignorer(Integer ignorer) {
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
        SearchLigneAnnuaire searchLigneAnnuaire = (SearchLigneAnnuaire) o;
        return (
            Objects.equals(this.filtres, searchLigneAnnuaire.filtres) &&
            Objects.equals(this.tris, searchLigneAnnuaire.tris) &&
            Objects.equals(this.champs, searchLigneAnnuaire.champs) &&
            Objects.equals(this.limite, searchLigneAnnuaire.limite) &&
            Objects.equals(this.ignorer, searchLigneAnnuaire.ignorer)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(filtres, tris, champs, limite, ignorer);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SearchLigneAnnuaire {\n");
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
