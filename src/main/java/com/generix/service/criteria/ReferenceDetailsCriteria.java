package com.generix.service.criteria;

import com.generix.domain.enumeration.FlagDestinationPdp;
import com.generix.domain.enumeration.Statut;
import java.io.Serializable;
import java.util.Objects;
import org.springdoc.api.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.generix.domain.ReferenceDetails} entity. This class is used
 * in {@link com.generix.web.rest.ReferenceDetailsResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /reference-details?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ReferenceDetailsCriteria implements Serializable, Criteria {

    /**
     * Class for filtering FlagDestinationPdp
     */
    public static class FlagDestinationPdpFilter extends Filter<FlagDestinationPdp> {

        public FlagDestinationPdpFilter() {}

        public FlagDestinationPdpFilter(FlagDestinationPdpFilter filter) {
            super(filter);
        }

        @Override
        public FlagDestinationPdpFilter copy() {
            return new FlagDestinationPdpFilter(this);
        }
    }

    /**
     * Class for filtering Statut
     */
    public static class StatutFilter extends Filter<Statut> {

        public StatutFilter() {}

        public StatutFilter(StatutFilter filter) {
            super(filter);
        }

        @Override
        public StatutFilter copy() {
            return new StatutFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter statutLigneFacturation;

    private FlagDestinationPdpFilter flagDestinationPdp;

    private StringFilter identifiantDestinatairePdp;

    private StringFilter designationLibellePdp;

    private StringFilter contactDestinatairePdp;

    private InstantFilter dateDebutUtilisation;

    private InstantFilter dateFinUtilisation;

    private StatutFilter statutPdp;

    private BooleanFilter statutEngagement;

    private BooleanFilter statutService;

    private BooleanFilter gestionEngagementService;

    private BooleanFilter statutMoa;

    private BooleanFilter statutMoaUnique;

    private BooleanFilter getsionStatutMisePaiement;

    private InstantFilter modificationDate;

    private LongFilter recipientRoutingCodeId;

    private LongFilter recipientSirenDetailsId;

    private LongFilter recipientSiretDetailsId;

    private Boolean distinct;

    public ReferenceDetailsCriteria() {}

    public ReferenceDetailsCriteria(ReferenceDetailsCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.statutLigneFacturation = other.statutLigneFacturation == null ? null : other.statutLigneFacturation.copy();
        this.flagDestinationPdp = other.flagDestinationPdp == null ? null : other.flagDestinationPdp.copy();
        this.identifiantDestinatairePdp = other.identifiantDestinatairePdp == null ? null : other.identifiantDestinatairePdp.copy();
        this.designationLibellePdp = other.designationLibellePdp == null ? null : other.designationLibellePdp.copy();
        this.contactDestinatairePdp = other.contactDestinatairePdp == null ? null : other.contactDestinatairePdp.copy();
        this.dateDebutUtilisation = other.dateDebutUtilisation == null ? null : other.dateDebutUtilisation.copy();
        this.dateFinUtilisation = other.dateFinUtilisation == null ? null : other.dateFinUtilisation.copy();
        this.statutPdp = other.statutPdp == null ? null : other.statutPdp.copy();
        this.statutEngagement = other.statutEngagement == null ? null : other.statutEngagement.copy();
        this.statutService = other.statutService == null ? null : other.statutService.copy();
        this.gestionEngagementService = other.gestionEngagementService == null ? null : other.gestionEngagementService.copy();
        this.statutMoa = other.statutMoa == null ? null : other.statutMoa.copy();
        this.statutMoaUnique = other.statutMoaUnique == null ? null : other.statutMoaUnique.copy();
        this.getsionStatutMisePaiement = other.getsionStatutMisePaiement == null ? null : other.getsionStatutMisePaiement.copy();
        this.modificationDate = other.modificationDate == null ? null : other.modificationDate.copy();
        this.recipientRoutingCodeId = other.recipientRoutingCodeId == null ? null : other.recipientRoutingCodeId.copy();
        this.recipientSirenDetailsId = other.recipientSirenDetailsId == null ? null : other.recipientSirenDetailsId.copy();
        this.recipientSiretDetailsId = other.recipientSiretDetailsId == null ? null : other.recipientSiretDetailsId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public ReferenceDetailsCriteria copy() {
        return new ReferenceDetailsCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public LongFilter id() {
        if (id == null) {
            id = new LongFilter();
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getStatutLigneFacturation() {
        return statutLigneFacturation;
    }

    public StringFilter statutLigneFacturation() {
        if (statutLigneFacturation == null) {
            statutLigneFacturation = new StringFilter();
        }
        return statutLigneFacturation;
    }

    public void setStatutLigneFacturation(StringFilter statutLigneFacturation) {
        this.statutLigneFacturation = statutLigneFacturation;
    }

    public FlagDestinationPdpFilter getFlagDestinationPdp() {
        return flagDestinationPdp;
    }

    public FlagDestinationPdpFilter flagDestinationPdp() {
        if (flagDestinationPdp == null) {
            flagDestinationPdp = new FlagDestinationPdpFilter();
        }
        return flagDestinationPdp;
    }

    public void setFlagDestinationPdp(FlagDestinationPdpFilter flagDestinationPdp) {
        this.flagDestinationPdp = flagDestinationPdp;
    }

    public StringFilter getIdentifiantDestinatairePdp() {
        return identifiantDestinatairePdp;
    }

    public StringFilter identifiantDestinatairePdp() {
        if (identifiantDestinatairePdp == null) {
            identifiantDestinatairePdp = new StringFilter();
        }
        return identifiantDestinatairePdp;
    }

    public void setIdentifiantDestinatairePdp(StringFilter identifiantDestinatairePdp) {
        this.identifiantDestinatairePdp = identifiantDestinatairePdp;
    }

    public StringFilter getDesignationLibellePdp() {
        return designationLibellePdp;
    }

    public StringFilter designationLibellePdp() {
        if (designationLibellePdp == null) {
            designationLibellePdp = new StringFilter();
        }
        return designationLibellePdp;
    }

    public void setDesignationLibellePdp(StringFilter designationLibellePdp) {
        this.designationLibellePdp = designationLibellePdp;
    }

    public StringFilter getContactDestinatairePdp() {
        return contactDestinatairePdp;
    }

    public StringFilter contactDestinatairePdp() {
        if (contactDestinatairePdp == null) {
            contactDestinatairePdp = new StringFilter();
        }
        return contactDestinatairePdp;
    }

    public void setContactDestinatairePdp(StringFilter contactDestinatairePdp) {
        this.contactDestinatairePdp = contactDestinatairePdp;
    }

    public InstantFilter getDateDebutUtilisation() {
        return dateDebutUtilisation;
    }

    public InstantFilter dateDebutUtilisation() {
        if (dateDebutUtilisation == null) {
            dateDebutUtilisation = new InstantFilter();
        }
        return dateDebutUtilisation;
    }

    public void setDateDebutUtilisation(InstantFilter dateDebutUtilisation) {
        this.dateDebutUtilisation = dateDebutUtilisation;
    }

    public InstantFilter getDateFinUtilisation() {
        return dateFinUtilisation;
    }

    public InstantFilter dateFinUtilisation() {
        if (dateFinUtilisation == null) {
            dateFinUtilisation = new InstantFilter();
        }
        return dateFinUtilisation;
    }

    public void setDateFinUtilisation(InstantFilter dateFinUtilisation) {
        this.dateFinUtilisation = dateFinUtilisation;
    }

    public StatutFilter getStatutPdp() {
        return statutPdp;
    }

    public StatutFilter statutPdp() {
        if (statutPdp == null) {
            statutPdp = new StatutFilter();
        }
        return statutPdp;
    }

    public void setStatutPdp(StatutFilter statutPdp) {
        this.statutPdp = statutPdp;
    }

    public BooleanFilter getStatutEngagement() {
        return statutEngagement;
    }

    public BooleanFilter statutEngagement() {
        if (statutEngagement == null) {
            statutEngagement = new BooleanFilter();
        }
        return statutEngagement;
    }

    public void setStatutEngagement(BooleanFilter statutEngagement) {
        this.statutEngagement = statutEngagement;
    }

    public BooleanFilter getStatutService() {
        return statutService;
    }

    public BooleanFilter statutService() {
        if (statutService == null) {
            statutService = new BooleanFilter();
        }
        return statutService;
    }

    public void setStatutService(BooleanFilter statutService) {
        this.statutService = statutService;
    }

    public BooleanFilter getGestionEngagementService() {
        return gestionEngagementService;
    }

    public BooleanFilter gestionEngagementService() {
        if (gestionEngagementService == null) {
            gestionEngagementService = new BooleanFilter();
        }
        return gestionEngagementService;
    }

    public void setGestionEngagementService(BooleanFilter gestionEngagementService) {
        this.gestionEngagementService = gestionEngagementService;
    }

    public BooleanFilter getStatutMoa() {
        return statutMoa;
    }

    public BooleanFilter statutMoa() {
        if (statutMoa == null) {
            statutMoa = new BooleanFilter();
        }
        return statutMoa;
    }

    public void setStatutMoa(BooleanFilter statutMoa) {
        this.statutMoa = statutMoa;
    }

    public BooleanFilter getStatutMoaUnique() {
        return statutMoaUnique;
    }

    public BooleanFilter statutMoaUnique() {
        if (statutMoaUnique == null) {
            statutMoaUnique = new BooleanFilter();
        }
        return statutMoaUnique;
    }

    public void setStatutMoaUnique(BooleanFilter statutMoaUnique) {
        this.statutMoaUnique = statutMoaUnique;
    }

    public BooleanFilter getGetsionStatutMisePaiement() {
        return getsionStatutMisePaiement;
    }

    public BooleanFilter getsionStatutMisePaiement() {
        if (getsionStatutMisePaiement == null) {
            getsionStatutMisePaiement = new BooleanFilter();
        }
        return getsionStatutMisePaiement;
    }

    public void setGetsionStatutMisePaiement(BooleanFilter getsionStatutMisePaiement) {
        this.getsionStatutMisePaiement = getsionStatutMisePaiement;
    }

    public InstantFilter getModificationDate() {
        return modificationDate;
    }

    public InstantFilter modificationDate() {
        if (modificationDate == null) {
            modificationDate = new InstantFilter();
        }
        return modificationDate;
    }

    public void setModificationDate(InstantFilter modificationDate) {
        this.modificationDate = modificationDate;
    }

    public LongFilter getRecipientRoutingCodeId() {
        return recipientRoutingCodeId;
    }

    public LongFilter recipientRoutingCodeId() {
        if (recipientRoutingCodeId == null) {
            recipientRoutingCodeId = new LongFilter();
        }
        return recipientRoutingCodeId;
    }

    public void setRecipientRoutingCodeId(LongFilter recipientRoutingCodeId) {
        this.recipientRoutingCodeId = recipientRoutingCodeId;
    }

    public LongFilter getRecipientSirenDetailsId() {
        return recipientSirenDetailsId;
    }

    public LongFilter recipientSirenDetailsId() {
        if (recipientSirenDetailsId == null) {
            recipientSirenDetailsId = new LongFilter();
        }
        return recipientSirenDetailsId;
    }

    public void setRecipientSirenDetailsId(LongFilter recipientSirenDetailsId) {
        this.recipientSirenDetailsId = recipientSirenDetailsId;
    }

    public LongFilter getRecipientSiretDetailsId() {
        return recipientSiretDetailsId;
    }

    public LongFilter recipientSiretDetailsId() {
        if (recipientSiretDetailsId == null) {
            recipientSiretDetailsId = new LongFilter();
        }
        return recipientSiretDetailsId;
    }

    public void setRecipientSiretDetailsId(LongFilter recipientSiretDetailsId) {
        this.recipientSiretDetailsId = recipientSiretDetailsId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final ReferenceDetailsCriteria that = (ReferenceDetailsCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(statutLigneFacturation, that.statutLigneFacturation) &&
            Objects.equals(flagDestinationPdp, that.flagDestinationPdp) &&
            Objects.equals(identifiantDestinatairePdp, that.identifiantDestinatairePdp) &&
            Objects.equals(designationLibellePdp, that.designationLibellePdp) &&
            Objects.equals(contactDestinatairePdp, that.contactDestinatairePdp) &&
            Objects.equals(dateDebutUtilisation, that.dateDebutUtilisation) &&
            Objects.equals(dateFinUtilisation, that.dateFinUtilisation) &&
            Objects.equals(statutPdp, that.statutPdp) &&
            Objects.equals(statutEngagement, that.statutEngagement) &&
            Objects.equals(statutService, that.statutService) &&
            Objects.equals(gestionEngagementService, that.gestionEngagementService) &&
            Objects.equals(statutMoa, that.statutMoa) &&
            Objects.equals(statutMoaUnique, that.statutMoaUnique) &&
            Objects.equals(getsionStatutMisePaiement, that.getsionStatutMisePaiement) &&
            Objects.equals(modificationDate, that.modificationDate) &&
            Objects.equals(recipientRoutingCodeId, that.recipientRoutingCodeId) &&
            Objects.equals(recipientSirenDetailsId, that.recipientSirenDetailsId) &&
            Objects.equals(recipientSiretDetailsId, that.recipientSiretDetailsId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            statutLigneFacturation,
            flagDestinationPdp,
            identifiantDestinatairePdp,
            designationLibellePdp,
            contactDestinatairePdp,
            dateDebutUtilisation,
            dateFinUtilisation,
            statutPdp,
            statutEngagement,
            statutService,
            gestionEngagementService,
            statutMoa,
            statutMoaUnique,
            getsionStatutMisePaiement,
            modificationDate,
            recipientRoutingCodeId,
            recipientSirenDetailsId,
            recipientSiretDetailsId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ReferenceDetailsCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (statutLigneFacturation != null ? "statutLigneFacturation=" + statutLigneFacturation + ", " : "") +
            (flagDestinationPdp != null ? "flagDestinationPdp=" + flagDestinationPdp + ", " : "") +
            (identifiantDestinatairePdp != null ? "identifiantDestinatairePdp=" + identifiantDestinatairePdp + ", " : "") +
            (designationLibellePdp != null ? "designationLibellePdp=" + designationLibellePdp + ", " : "") +
            (contactDestinatairePdp != null ? "contactDestinatairePdp=" + contactDestinatairePdp + ", " : "") +
            (dateDebutUtilisation != null ? "dateDebutUtilisation=" + dateDebutUtilisation + ", " : "") +
            (dateFinUtilisation != null ? "dateFinUtilisation=" + dateFinUtilisation + ", " : "") +
            (statutPdp != null ? "statutPdp=" + statutPdp + ", " : "") +
            (statutEngagement != null ? "statutEngagement=" + statutEngagement + ", " : "") +
            (statutService != null ? "statutService=" + statutService + ", " : "") +
            (gestionEngagementService != null ? "gestionEngagementService=" + gestionEngagementService + ", " : "") +
            (statutMoa != null ? "statutMoa=" + statutMoa + ", " : "") +
            (statutMoaUnique != null ? "statutMoaUnique=" + statutMoaUnique + ", " : "") +
            (getsionStatutMisePaiement != null ? "getsionStatutMisePaiement=" + getsionStatutMisePaiement + ", " : "") +
            (modificationDate != null ? "modificationDate=" + modificationDate + ", " : "") +
            (recipientRoutingCodeId != null ? "recipientRoutingCodeId=" + recipientRoutingCodeId + ", " : "") +
            (recipientSirenDetailsId != null ? "recipientSirenDetailsId=" + recipientSirenDetailsId + ", " : "") +
            (recipientSiretDetailsId != null ? "recipientSiretDetailsId=" + recipientSiretDetailsId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
