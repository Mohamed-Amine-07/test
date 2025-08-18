package com.generix.legalreferential.dtov2.search;

import com.fasterxml.jackson.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import java.util.Objects;

/**
 * SearchSirenFiltresHistorisation
 */

@JsonTypeName("searchSiren_filtres_historisation")
public class SearchSirenFiltresHistorisation {

    @JsonProperty("dateObservation")
    private SearchSirenFiltresHistorisationDateObservation dateObservation;

    @JsonProperty("dateDebutRecherche")
    private SearchSirenFiltresHistorisationDateDebutRecherche dateDebutRecherche;

    @JsonProperty("dateFinRecherche")
    private SearchSirenFiltresHistorisationDateFinRecherche dateFinRecherche;

    @JsonProperty("creePar")
    private SearchSirenFiltresHistorisationCreePar creePar;

    @JsonProperty("modeAudit")
    private SearchSirenFiltresHistorisationModeAudit modeAudit;

    public SearchSirenFiltresHistorisation dateObservation(SearchSirenFiltresHistorisationDateObservation dateObservation) {
        this.dateObservation = dateObservation;
        return this;
    }

    /**
     * Get dateObservation
     * @return dateObservation
     */
    @Valid
    @Schema(name = "dateObservation", required = false)
    public SearchSirenFiltresHistorisationDateObservation getDateObservation() {
        return dateObservation;
    }

    public void setDateObservation(SearchSirenFiltresHistorisationDateObservation dateObservation) {
        this.dateObservation = dateObservation;
    }

    public SearchSirenFiltresHistorisation dateDebutRecherche(SearchSirenFiltresHistorisationDateDebutRecherche dateDebutRecherche) {
        this.dateDebutRecherche = dateDebutRecherche;
        return this;
    }

    /**
     * Get dateDebutRecherche
     * @return dateDebutRecherche
     */
    @Valid
    @Schema(name = "dateDebutRecherche", required = false)
    public SearchSirenFiltresHistorisationDateDebutRecherche getDateDebutRecherche() {
        return dateDebutRecherche;
    }

    public void setDateDebutRecherche(SearchSirenFiltresHistorisationDateDebutRecherche dateDebutRecherche) {
        this.dateDebutRecherche = dateDebutRecherche;
    }

    public SearchSirenFiltresHistorisation dateFinRecherche(SearchSirenFiltresHistorisationDateFinRecherche dateFinRecherche) {
        this.dateFinRecherche = dateFinRecherche;
        return this;
    }

    /**
     * Get dateFinRecherche
     * @return dateFinRecherche
     */
    @Valid
    @Schema(name = "dateFinRecherche", required = false)
    public SearchSirenFiltresHistorisationDateFinRecherche getDateFinRecherche() {
        return dateFinRecherche;
    }

    public void setDateFinRecherche(SearchSirenFiltresHistorisationDateFinRecherche dateFinRecherche) {
        this.dateFinRecherche = dateFinRecherche;
    }

    public SearchSirenFiltresHistorisation creePar(SearchSirenFiltresHistorisationCreePar creePar) {
        this.creePar = creePar;
        return this;
    }

    /**
     * Get creePar
     * @return creePar
     */
    @Valid
    @Schema(name = "creePar", required = false)
    public SearchSirenFiltresHistorisationCreePar getCreePar() {
        return creePar;
    }

    public void setCreePar(SearchSirenFiltresHistorisationCreePar creePar) {
        this.creePar = creePar;
    }

    public SearchSirenFiltresHistorisation modeAudit(SearchSirenFiltresHistorisationModeAudit modeAudit) {
        this.modeAudit = modeAudit;
        return this;
    }

    /**
     * Get modeAudit
     * @return modeAudit
     */
    @Valid
    @Schema(name = "modeAudit", required = false)
    public SearchSirenFiltresHistorisationModeAudit getModeAudit() {
        return modeAudit;
    }

    public void setModeAudit(SearchSirenFiltresHistorisationModeAudit modeAudit) {
        this.modeAudit = modeAudit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SearchSirenFiltresHistorisation searchSirenFiltresHistorisation = (SearchSirenFiltresHistorisation) o;
        return (
            Objects.equals(this.dateObservation, searchSirenFiltresHistorisation.dateObservation) &&
            Objects.equals(this.dateDebutRecherche, searchSirenFiltresHistorisation.dateDebutRecherche) &&
            Objects.equals(this.dateFinRecherche, searchSirenFiltresHistorisation.dateFinRecherche) &&
            Objects.equals(this.creePar, searchSirenFiltresHistorisation.creePar) &&
            Objects.equals(this.modeAudit, searchSirenFiltresHistorisation.modeAudit)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(dateObservation, dateDebutRecherche, dateFinRecherche, creePar, modeAudit);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SearchSirenFiltresHistorisation {\n");
        sb.append("    dateObservation: ").append(toIndentedString(dateObservation)).append("\n");
        sb.append("    dateDebutRecherche: ").append(toIndentedString(dateDebutRecherche)).append("\n");
        sb.append("    dateFinRecherche: ").append(toIndentedString(dateFinRecherche)).append("\n");
        sb.append("    creePar: ").append(toIndentedString(creePar)).append("\n");
        sb.append("    modeAudit: ").append(toIndentedString(modeAudit)).append("\n");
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
