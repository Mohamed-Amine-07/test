package com.generix.legalreferential.dtov2.response;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.annuaire.LigneAnnuairePayloadHistoUleEtaRou;
import com.generix.legalreferential.dtov2.search.SearchLigneAnnuaire;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import java.util.*;

/**
 * LigneAnnuaireRecherchePost200Response
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeName("_ligne_annuaire_recherche_post_200_response")
public class LigneAnnuaireRecherchePost200Response {

    @JsonProperty("recherche")
    private SearchLigneAnnuaire recherche;

    @JsonProperty("nombre_total_resultats")
    private Integer nombreTotalResultats;

    @JsonProperty("resultats")
    @Valid
    private List<LigneAnnuairePayloadHistoUleEtaRou> resultats = null;

    public LigneAnnuaireRecherchePost200Response recherche(SearchLigneAnnuaire recherche) {
        this.recherche = recherche;
        return this;
    }

    public LigneAnnuaireRecherchePost200Response(
        SearchLigneAnnuaire recherche,
        Integer nombreTotalResultats,
        List<LigneAnnuairePayloadHistoUleEtaRou> resultats
    ) {
        this.recherche = recherche;
        this.nombreTotalResultats = nombreTotalResultats;
        this.resultats = resultats;
    }

    /**
     * Get recherche
     * @return recherche
     */
    @Valid
    @Schema(name = "recherche", required = false)
    public SearchLigneAnnuaire getRecherche() {
        return recherche;
    }

    public void setRecherche(SearchLigneAnnuaire recherche) {
        this.recherche = recherche;
    }

    public LigneAnnuaireRecherchePost200Response nombreTotalResultats(Integer nombreTotalResultats) {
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

    public LigneAnnuaireRecherchePost200Response resultats(List<LigneAnnuairePayloadHistoUleEtaRou> resultats) {
        this.resultats = resultats;
        return this;
    }

    public LigneAnnuaireRecherchePost200Response addResultatsItem(LigneAnnuairePayloadHistoUleEtaRou resultatsItem) {
        if (this.resultats == null) {
            this.resultats = new ArrayList<>();
        }
        this.resultats.add(resultatsItem);
        return this;
    }

    /**
     * # Valorisation future de l'uniteLegale, l'etablissement, du codeRoutage et de la plateforme
     * @return resultats
     */
    @Valid
    @Schema(
        name = "resultats",
        description = "# Valorisation future de l'uniteLegale, l'etablissement, du codeRoutage et de la plateforme ",
        required = false
    )
    public List<LigneAnnuairePayloadHistoUleEtaRou> getResultats() {
        return resultats;
    }

    public void setResultats(List<LigneAnnuairePayloadHistoUleEtaRou> resultats) {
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
        LigneAnnuaireRecherchePost200Response ligneAnnuaireRecherchePost200Response = (LigneAnnuaireRecherchePost200Response) o;
        return (
            Objects.equals(this.recherche, ligneAnnuaireRecherchePost200Response.recherche) &&
            Objects.equals(this.nombreTotalResultats, ligneAnnuaireRecherchePost200Response.nombreTotalResultats) &&
            Objects.equals(this.resultats, ligneAnnuaireRecherchePost200Response.resultats)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(recherche, nombreTotalResultats, resultats);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class LigneAnnuaireRecherchePost200Response {\n");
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
