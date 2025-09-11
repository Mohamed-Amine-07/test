package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.annuaire.UniteLegalePayloadHisto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import java.util.*;

/**
 * SirenRecherchePost200Response
 */

@Schema(name = "_siren_recherche_post_200_response")
@JsonTypeName("_siren_recherche_post_200_response")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class SirenRecherchePost200Response {

    @JsonProperty("recherche")
    private SearchSiren recherche;

    @JsonProperty("nombre_total_resultats")
    private Integer nombreTotalResultats;

    @JsonProperty("resultats")
    @Valid
    private List<UniteLegalePayloadHisto> resultats = null;

    public SirenRecherchePost200Response recherche(SearchSiren recherche) {
        this.recherche = recherche;
        return this;
    }

    /**
     * Get recherche
     * @return recherche
     */
    @Valid
    @Schema(name = "recherche", required = false)
    public SearchSiren getRecherche() {
        return recherche;
    }

    public void setRecherche(SearchSiren recherche) {
        this.recherche = recherche;
    }

    public SirenRecherchePost200Response nombreTotalResultats(Integer nombreTotalResultats) {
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

    public SirenRecherchePost200Response resultats(List<UniteLegalePayloadHisto> resultats) {
        this.resultats = resultats;
        return this;
    }

    public SirenRecherchePost200Response addResultatsItem(UniteLegalePayloadHisto resultatsItem) {
        if (this.resultats == null) {
            this.resultats = new ArrayList<>();
        }
        this.resultats.add(resultatsItem);
        return this;
    }

    /**
     * Get resultats
     * @return resultats
     */
    @Valid
    @Schema(name = "resultats", required = false)
    public List<UniteLegalePayloadHisto> getResultats() {
        return resultats;
    }

    public void setResultats(List<UniteLegalePayloadHisto> resultats) {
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
        SirenRecherchePost200Response sirenRecherchePost200Response = (SirenRecherchePost200Response) o;
        return (
            Objects.equals(this.recherche, sirenRecherchePost200Response.recherche) &&
            Objects.equals(this.nombreTotalResultats, sirenRecherchePost200Response.nombreTotalResultats) &&
            Objects.equals(this.resultats, sirenRecherchePost200Response.resultats)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(recherche, nombreTotalResultats, resultats);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SirenRecherchePost200Response {\n");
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
