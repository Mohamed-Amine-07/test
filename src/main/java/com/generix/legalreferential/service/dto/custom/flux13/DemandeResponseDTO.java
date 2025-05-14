package com.generix.legalreferential.service.dto.custom.flux13;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.generix.legalreferential.domain.enumeration.Flux13RequestStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DemandeResponseDTO implements Serializable {

    private static final long serialVersionUID = 7066532407392484555L;

    @NotNull
    private UUID idRequete;

    @NotNull
    private LocalDateTime dateDepot;

    @NotNull
    private AnnuaireActualisationRequestDTO contenu;

    @NotNull
    private Flux13RequestStatus etatDemande;

    private LocalDateTime dateMajEtat;

    @Size(max = 255)
    private String commentaire;

    public UUID getIdRequete() {
        return idRequete;
    }

    public void setIdRequete(UUID idRequete) {
        this.idRequete = idRequete;
    }

    public LocalDateTime getDateDepot() {
        return dateDepot;
    }

    public void setDateDepot(LocalDateTime dateDepot) {
        this.dateDepot = dateDepot;
    }

    public AnnuaireActualisationRequestDTO getContenu() {
        return contenu;
    }

    public void setContenu(AnnuaireActualisationRequestDTO contenu) {
        this.contenu = contenu;
    }

    public Flux13RequestStatus getEtatDemande() {
        return etatDemande;
    }

    public void setEtatDemande(Flux13RequestStatus etatDemande) {
        this.etatDemande = etatDemande;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public LocalDateTime getDateMajEtat() {
        return dateMajEtat;
    }

    public void setDateMajEtat(LocalDateTime dateMajEtat) {
        this.dateMajEtat = dateMajEtat;
    }
}
