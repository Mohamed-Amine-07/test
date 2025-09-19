package com.generix.legalreferential.dtov2.response;

import com.fasterxml.jackson.annotation.*;
import com.generix.legalreferential.dtov2.annuaire.EtablissementPayloadHistoUle;
import com.generix.legalreferential.dtov2.search.SearchSiret;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import java.util.*;

/**
 * SiretRecherchePost200Response
 */
@Schema(name = "_siret_recherche_post_200_response")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeName("_siret_recherche_post_200_response")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-07-17T19:40:19.504025400+02:00[Europe/Paris]")
public class SiretRecherchePost200Response {

    @JsonProperty("recherche")
    private SearchSiret recherche;

    @JsonProperty("nombre_total_resultats")
    private Integer nombreTotalResultats;

    @JsonProperty("resultats")
    @Valid
    private List<EtablissementPayloadHistoUle> resultats = null;

    public SiretRecherchePost200Response recherche(SearchSiret recherche) {
        this.recherche = recherche;
        return this;
    }

    /**
     * Get recherche
     * @return recherche
     */
    @Valid
    @Schema(name = "recherche", required = false)
    public SearchSiret getRecherche() {
        return recherche;
    }

    public void setRecherche(SearchSiret recherche) {
        this.recherche = recherche;
    }

    public SiretRecherchePost200Response nombreTotalResultats(Integer nombreTotalResultats) {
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

    public SiretRecherchePost200Response resultats(List<EtablissementPayloadHistoUle> resultats) {
        this.resultats = resultats;
        return this;
    }

    public SiretRecherchePost200Response addResultatsItem(EtablissementPayloadHistoUle resultatsItem) {
        if (this.resultats == null) {
            this.resultats = new ArrayList<>();
        }
        this.resultats.add(resultatsItem);
        return this;
    }

    /**
     * # Valorisation future de l'uniteLegale
     * @return resultats
     */
    @Valid
    @Schema(name = "resultats", description = "# Valorisation future de l'uniteLegale ", required = false)
    public List<EtablissementPayloadHistoUle> getResultats() {
        return resultats;
    }

    public void setResultats(List<EtablissementPayloadHistoUle> resultats) {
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
        SiretRecherchePost200Response siretRecherchePost200Response = (SiretRecherchePost200Response) o;
        return (
            Objects.equals(this.recherche, siretRecherchePost200Response.recherche) &&
            Objects.equals(this.nombreTotalResultats, siretRecherchePost200Response.nombreTotalResultats) &&
            Objects.equals(this.resultats, siretRecherchePost200Response.resultats)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(recherche, nombreTotalResultats, resultats);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SiretRecherchePost200Response {\n");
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
