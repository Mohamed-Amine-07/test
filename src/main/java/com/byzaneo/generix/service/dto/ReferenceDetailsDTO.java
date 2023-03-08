package com.byzaneo.generix.service.dto;

import com.byzaneo.generix.domain.enumeration.FlagDestinationPdp;
import com.byzaneo.generix.domain.enumeration.Statut;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.byzaneo.generix.domain.ReferenceDetails} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ReferenceDetailsDTO implements Serializable {

    private Long id;

    @Size(max = 7)
    private String statutLigneFacturation;

    private FlagDestinationPdp flagDestinationPdp;

    @Size(max = 30)
    private String identifiantDestinatairePdp;

    @Size(max = 100)
    private String designationLibellePdp;

    @Size(max = 100)
    private String contactDestinatairePdp;

    private Instant dateDebutUtilisation;

    private Instant dateFinUtilisation;

    private Statut statutPdp;

    private Boolean statutEngagement;

    private Boolean statutService;

    private Boolean gestionEngagementService;

    private Boolean statutMoa;

    private Boolean statutMoaUnique;

    private Boolean getsionStatutMisePaiement;

    private RecipientSirenDTO recipientSiren;

    private RecipientSiretDTO recipientSiret;

    private RecipientRoutingCodeDTO recipientRoutingCode;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStatutLigneFacturation() {
        return statutLigneFacturation;
    }

    public void setStatutLigneFacturation(String statutLigneFacturation) {
        this.statutLigneFacturation = statutLigneFacturation;
    }

    public FlagDestinationPdp getFlagDestinationPdp() {
        return flagDestinationPdp;
    }

    public void setFlagDestinationPdp(FlagDestinationPdp flagDestinationPdp) {
        this.flagDestinationPdp = flagDestinationPdp;
    }

    public String getIdentifiantDestinatairePdp() {
        return identifiantDestinatairePdp;
    }

    public void setIdentifiantDestinatairePdp(String identifiantDestinatairePdp) {
        this.identifiantDestinatairePdp = identifiantDestinatairePdp;
    }

    public String getDesignationLibellePdp() {
        return designationLibellePdp;
    }

    public void setDesignationLibellePdp(String designationLibellePdp) {
        this.designationLibellePdp = designationLibellePdp;
    }

    public String getContactDestinatairePdp() {
        return contactDestinatairePdp;
    }

    public void setContactDestinatairePdp(String contactDestinatairePdp) {
        this.contactDestinatairePdp = contactDestinatairePdp;
    }

    public Instant getDateDebutUtilisation() {
        return dateDebutUtilisation;
    }

    public void setDateDebutUtilisation(Instant dateDebutUtilisation) {
        this.dateDebutUtilisation = dateDebutUtilisation;
    }

    public Instant getDateFinUtilisation() {
        return dateFinUtilisation;
    }

    public void setDateFinUtilisation(Instant dateFinUtilisation) {
        this.dateFinUtilisation = dateFinUtilisation;
    }

    public Statut getStatutPdp() {
        return statutPdp;
    }

    public void setStatutPdp(Statut statutPdp) {
        this.statutPdp = statutPdp;
    }

    public Boolean getStatutEngagement() {
        return statutEngagement;
    }

    public void setStatutEngagement(Boolean statutEngagement) {
        this.statutEngagement = statutEngagement;
    }

    public Boolean getStatutService() {
        return statutService;
    }

    public void setStatutService(Boolean statutService) {
        this.statutService = statutService;
    }

    public Boolean getGestionEngagementService() {
        return gestionEngagementService;
    }

    public void setGestionEngagementService(Boolean gestionEngagementService) {
        this.gestionEngagementService = gestionEngagementService;
    }

    public Boolean getStatutMoa() {
        return statutMoa;
    }

    public void setStatutMoa(Boolean statutMoa) {
        this.statutMoa = statutMoa;
    }

    public Boolean getStatutMoaUnique() {
        return statutMoaUnique;
    }

    public void setStatutMoaUnique(Boolean statutMoaUnique) {
        this.statutMoaUnique = statutMoaUnique;
    }

    public Boolean getGetsionStatutMisePaiement() {
        return getsionStatutMisePaiement;
    }

    public void setGetsionStatutMisePaiement(Boolean getsionStatutMisePaiement) {
        this.getsionStatutMisePaiement = getsionStatutMisePaiement;
    }

    public RecipientSirenDTO getRecipientSiren() {
        return recipientSiren;
    }

    public void setRecipientSiren(RecipientSirenDTO recipientSiren) {
        this.recipientSiren = recipientSiren;
    }

    public RecipientSiretDTO getRecipientSiret() {
        return recipientSiret;
    }

    public void setRecipientSiret(RecipientSiretDTO recipientSiret) {
        this.recipientSiret = recipientSiret;
    }

    public RecipientRoutingCodeDTO getRecipientRoutingCode() {
        return recipientRoutingCode;
    }

    public void setRecipientRoutingCode(RecipientRoutingCodeDTO recipientRoutingCode) {
        this.recipientRoutingCode = recipientRoutingCode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ReferenceDetailsDTO)) {
            return false;
        }

        ReferenceDetailsDTO referenceDetailsDTO = (ReferenceDetailsDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, referenceDetailsDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ReferenceDetailsDTO{" +
            "id=" + getId() +
            ", statutLigneFacturation='" + getStatutLigneFacturation() + "'" +
            ", flagDestinationPdp='" + getFlagDestinationPdp() + "'" +
            ", identifiantDestinatairePdp='" + getIdentifiantDestinatairePdp() + "'" +
            ", designationLibellePdp='" + getDesignationLibellePdp() + "'" +
            ", contactDestinatairePdp='" + getContactDestinatairePdp() + "'" +
            ", dateDebutUtilisation='" + getDateDebutUtilisation() + "'" +
            ", dateFinUtilisation='" + getDateFinUtilisation() + "'" +
            ", statutPdp='" + getStatutPdp() + "'" +
            ", statutEngagement='" + getStatutEngagement() + "'" +
            ", statutService='" + getStatutService() + "'" +
            ", gestionEngagementService='" + getGestionEngagementService() + "'" +
            ", statutMoa='" + getStatutMoa() + "'" +
            ", statutMoaUnique='" + getStatutMoaUnique() + "'" +
            ", getsionStatutMisePaiement='" + getGetsionStatutMisePaiement() + "'" +
            ", recipientSiren=" + getRecipientSiren() +
            ", recipientSiret=" + getRecipientSiret() +
            ", recipientRoutingCode=" + getRecipientRoutingCode() +
            "}";
    }
}
