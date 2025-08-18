package com.generix.legalreferential.dtov2.annuaire;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.generix.legalreferential.config.Patterns;
import com.generix.legalreferential.dtov2.enumeration.StatutFlux13;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import java.util.Date;
import java.util.Objects;
import java.util.UUID;

/**
 * BatchImport
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BatchImport {

    @JsonProperty("idRequete")
    private UUID idRequete;

    @JsonProperty("dateDepot")
    @JsonFormat(pattern = Patterns.DEFAULT_DATE_FORMAT)
    private Date dateDepot;

    @JsonProperty("contenu")
    private BatchImportContent contenu;

    @JsonProperty("etatDemande")
    private StatutFlux13 etatDemande;

    @JsonProperty("dateMajEtat")
    @JsonFormat(pattern = Patterns.DEFAULT_DATE_FORMAT)
    private Date dateMajEtat;

    @JsonProperty("commentaire")
    private String commentaire;

    public BatchImport() {}

    public BatchImport(
        UUID idRequete,
        Date dateDepot,
        BatchImportContent contenu,
        StatutFlux13 etatDemande,
        Date dateMajEtat,
        String commentaire
    ) {
        this.idRequete = idRequete;
        this.dateDepot = dateDepot;
        this.contenu = contenu;
        this.etatDemande = etatDemande;
        this.dateMajEtat = dateMajEtat;
        this.commentaire = commentaire;
    }

    public BatchImport idRequete(UUID idRequete) {
        this.idRequete = idRequete;
        return this;
    }

    /**
     * Get idRequete
     * @return idRequete
     */
    @Valid
    @Schema(name = "idRequete", required = false)
    public UUID getIdRequete() {
        return idRequete;
    }

    public void setIdRequete(UUID idRequete) {
        this.idRequete = idRequete;
    }

    public BatchImport dateDepot(Date dateDepot) {
        this.dateDepot = dateDepot;
        return this;
    }

    /**
     * Get dateDepot
     * @return dateDepot
     */
    @Valid
    @Schema(name = "dateDepot", required = false)
    public Date getDateDepot() {
        return dateDepot;
    }

    public void setDateDepot(Date dateDepot) {
        this.dateDepot = dateDepot;
    }

    public BatchImport contenu(BatchImportContent contenu) {
        this.contenu = contenu;
        return this;
    }

    /**
     * Get contenu
     * @return contenu
     */
    @Valid
    @Schema(name = "contenu", required = false)
    public BatchImportContent getContenu() {
        return contenu;
    }

    public void setContenu(BatchImportContent contenu) {
        this.contenu = contenu;
    }

    public BatchImport etatDemande(StatutFlux13 etatDemande) {
        this.etatDemande = etatDemande;
        return this;
    }

    /**
     * Get etatDemande
     * @return etatDemande
     */
    @Valid
    @Schema(name = "etatDemande", required = false)
    public StatutFlux13 getEtatDemande() {
        return etatDemande;
    }

    public void setEtatDemande(StatutFlux13 etatDemande) {
        this.etatDemande = etatDemande;
    }

    public BatchImport dateMajEtat(Date dateMajEtat) {
        this.dateMajEtat = dateMajEtat;
        return this;
    }

    /**
     * Get dateMajEtat
     * @return dateMajEtat
     */
    @Valid
    @Schema(name = "dateMajEtat", required = false)
    public Date getDateMajEtat() {
        return dateMajEtat;
    }

    public void setDateMajEtat(Date dateMajEtat) {
        this.dateMajEtat = dateMajEtat;
    }

    public BatchImport commentaire(String commentaire) {
        this.commentaire = commentaire;
        return this;
    }

    /**
     * Get commentaire
     * @return commentaire
     */
    @Schema(name = "commentaire", required = false)
    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BatchImport batchImport = (BatchImport) o;
        return (
            Objects.equals(this.idRequete, batchImport.idRequete) &&
            Objects.equals(this.dateDepot, batchImport.dateDepot) &&
            Objects.equals(this.contenu, batchImport.contenu) &&
            Objects.equals(this.etatDemande, batchImport.etatDemande) &&
            Objects.equals(this.commentaire, batchImport.commentaire)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(idRequete, dateDepot, contenu, etatDemande, commentaire);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class BatchImport {\n");
        sb.append("    idRequete: ").append(toIndentedString(idRequete)).append("\n");
        sb.append("    dateDepot: ").append(toIndentedString(dateDepot)).append("\n");
        sb.append("    contenu: ").append(toIndentedString(contenu)).append("\n");
        sb.append("    etatDemande: ").append(toIndentedString(etatDemande)).append("\n");
        sb.append("    dateMajEtat: ").append(toIndentedString(dateMajEtat)).append("\n");
        sb.append("    commentaire: ").append(toIndentedString(commentaire)).append("\n");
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
